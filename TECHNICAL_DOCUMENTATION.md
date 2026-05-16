# Technical Documentation - Smart Parking System

## Table of Contents

1. [Architecture Overview](#architecture-overview)
2. [Class Hierarchy](#class-hierarchy)
3. [Package Descriptions](#package-descriptions)
4. [Class Details](#class-details)
5. [Design Patterns](#design-patterns)
6. [Data Flow](#data-flow)
7. [API Reference](#api-reference)

---

## Architecture Overview

### High-Level Architecture

```
┌─────────────────────────────────────────────────────────┐
│                    USER INTERFACE                        │
│  (HTML/CSS/JavaScript - Single Page Application)         │
│                                                          │
│  ┌──────────────────────────────────────────────────┐   │
│  │ Parking Grid | Booking Form | Statistics Panel  │   │
│  └──────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────┐
│                  FRONTEND LOGIC LAYER                    │
│  JavaScript Classes Mirror Java Structures              │
│                                                          │
│  ┌──────────────────────────────────────────────────┐   │
│  │ Vehicle | ParkingLot | ParkingManager           │   │
│  │ PricingStrategy | Event Handlers                │   │
│  └──────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
                            ↓
          (Pure Frontend - No Server Communication)
                            ↓
┌─────────────────────────────────────────────────────────┐
│              STANDALONE JAVA BACKEND                     │
│  (Can Run Independently - No Web Server Required)        │
│                                                          │
│  ┌──────────────────────────────────────────────────┐   │
│  │           BUSINESS LOGIC LAYER                   │   │
│  │  Service → ParkingManager                        │   │
│  │  Strategy → Pricing Algorithms                   │   │
│  │  Model → Core Data Structures                    │   │
│  └──────────────────────────────────────────────────┘   │
│                            ↓                             │
│  ┌──────────────────────────────────────────────────┐   │
│  │        CONCURRENCY LAYER                         │   │
│  │  SystemLogger Thread → File I/O                  │   │
│  └──────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────┘
```

---

## Class Hierarchy

### Vehicle Inheritance Hierarchy

```
              Vehicle (Abstract)
                │
        ┌───────┼───────┐
        │       │       │
       Car     Bike    Truck
      (₹50)   (₹20)   (₹100)
        │       │       │
    getHourlyRate() implementations
```

### Pricing Strategy Hierarchy

```
            PricingStrategy (Interface)
                    │
            ┌───────┴────────┐
            │                │
        HourlyPricing   NightPricing
            │                │
    calculateFee()    calculateFee()
     (flat rate)     (50% discount)
```

---

## Package Descriptions

### com.parking.model

**Purpose**: Core data models representing parking domain entities

**Classes**:

- `Vehicle` (Abstract) - Base class for all vehicles
- `Car` - Extends Vehicle (hourly rate: ₹50)
- `Bike` - Extends Vehicle (hourly rate: ₹20)
- `Truck` - Extends Vehicle (hourly rate: ₹100)
- `ParkingSlot` - Represents a single parking space
- `ParkingLot` - Manages all parking slots

**Responsibilities**:

- Encapsulate parking domain data
- Provide slot management
- Track vehicle information
- Calculate parking duration

### com.parking.strategy

**Purpose**: Implements different pricing algorithms

**Classes**:

- `PricingStrategy` (Interface) - Defines pricing contract
- `HourlyPricing` - Simple hourly rate calculation
- `NightPricing` - Discounted rates (22:00 - 06:00)

**Responsibilities**:

- Calculate parking fees
- Support strategy switching
- Implement pricing business rules

### com.parking.service

**Purpose**: Orchestrate business operations

**Classes**:

- `ParkingManager` - Main service class for parking operations

**Responsibilities**:

- Coordinate booking and exit operations
- Apply pricing strategies
- Log operations
- Manage parking lot state

---

## Class Details

### Vehicle (Abstract Class)

```java
public abstract class Vehicle {
    // Fields
    protected String vehicleNumber;        // Validated format
    protected LocalDateTime entryTime;     // When vehicle entered
    protected LocalDateTime exitTime;      // When vehicle exited

    // Constructors
    public Vehicle(String vehicleNumber)   // Validates number

    // Validation
    public static boolean isValidVehicleNumber(String number)
    // Pattern: ^[A-Z]{2}-\d{2}-[A-Z]{2}-\d{4}$
    // Example: AB-12-CD-1234

    // Abstract Methods (must implement)
    public abstract String getVehicleType()
    public abstract double getHourlyRate()

    // Concrete Methods
    public long getParkingDurationMinutes()
    public LocalDateTime getEntryTime()
    public LocalDateTime getExitTime()
    public void setExitTime(LocalDateTime exitTime)
}
```

**Usage Example**:

```java
// Cannot instantiate abstract class
// Vehicle v = new Vehicle("AB-12-CD-1234"); // COMPILE ERROR

// Must use concrete subclass
Vehicle car = new Car("AB-12-CD-1234");
car.getVehicleType();  // "CAR"
car.getHourlyRate();   // 50.0
```

### Car, Bike, Truck (Concrete Classes)

```java
public class Car extends Vehicle {
    private static final double HOURLY_RATE = 50.0;

    public Car(String vehicleNumber) {
        super(vehicleNumber);
    }

    @Override
    public String getVehicleType() { return "CAR"; }

    @Override
    public double getHourlyRate() { return HOURLY_RATE; }
}
```

**Key Points**:

- Each class reuses Vehicle's validation logic
- Different hourly rates without duplication
- Polymorphic behavior through interface contract

### ParkingSlot (Model Class)

```java
public class ParkingSlot {
    private int slotNumber;           // 1-10
    private Vehicle occupiedBy;       // Null if empty
    private boolean isOccupied;       // Status flag

    public void bookSlot(Vehicle vehicle)
    // Throws: IllegalStateException if already occupied

    public Vehicle vacateSlot()
    // Returns: The vehicle that was parked
    // Throws: IllegalStateException if not occupied

    public boolean isOccupied()
    public int getSlotNumber()
    public Vehicle getOccupiedBy()
}
```

**State Diagram**:

```
    ┌─────────────┐
    │  AVAILABLE  │
    │ isOccupied  │
    │   = false   │
    └──────┬──────┘
           │ bookSlot(vehicle)
           ↓
    ┌─────────────┐
    │  OCCUPIED   │
    │ isOccupied  │
    │   = true    │
    └──────┬──────┘
           │ vacateSlot()
           ↓
    ┌─────────────┐
    │  AVAILABLE  │
    └─────────────┘
```

### ParkingLot (Core Logic)

```java
public class ParkingLot {
    private ParkingSlot[] slots;  // Array of 10 slots

    // Automatic Allocation
    public int findAvailableSlot()
    // Returns: Index of first available slot, or -1 if full
    // Complexity: O(n) where n = number of slots

    public int bookVehicle(Vehicle vehicle)
    // Returns: Slot index where vehicle was booked
    // Throws: IllegalStateException if lot is full

    public Vehicle exitVehicle(int slotIndex)
    // Returns: Vehicle that exited
    // Throws: IllegalArgumentException for invalid index

    // Status Methods
    public int getOccupiedCount()
    public int getAvailableCount()
    public ParkingSlot getSlot(int slotIndex)
    public ParkingSlot[] getAllSlots()
}
```

**Key Features**:

- Array-based implementation (index 0-9)
- Linear search for available slot
- O(1) exit operation (direct array access)

### PricingStrategy (Interface)

```java
public interface PricingStrategy {
    double calculateFee(Vehicle vehicle);
}
```

**Contract**:

- Implementers must calculate parking fee
- Vehicle must have exitTime set
- Returns amount in currency units

### HourlyPricing (Implementation)

```java
public class HourlyPricing implements PricingStrategy {
    @Override
    public double calculateFee(Vehicle vehicle) {
        long durationHours = // Round up minutes to hours
        return durationHours * vehicle.getHourlyRate();
    }
}
```

**Formula**: `Fee = ⌈Duration (minutes) / 60⌉ × Hourly Rate`

**Examples**:

- Car parked 65 minutes: 2 hours × ₹50 = ₹100
- Bike parked 30 minutes: 1 hour × ₹20 = ₹20

### NightPricing (Implementation)

```java
public class NightPricing implements PricingStrategy {
    private static final int NIGHT_START = 22;   // 10 PM
    private static final int NIGHT_END = 6;      // 6 AM
    private static final double DISCOUNT = 0.5;  // 50%

    @Override
    public double calculateFee(Vehicle vehicle) {
        // Check if exit time is during night hours
        if (isNightTime(exitHour)) {
            baseRate = baseRate * 0.5;  // Apply discount
        }
        return durationHours * baseRate;
    }
}
```

**Night Hours Logic**:

- Exit between 22:00-23:59: Night rate (50% discount)
- Exit between 00:00-05:59: Night rate (50% discount)
- Exit between 06:00-21:59: Regular rate

**Example**: Car exits at 23:00

- Regular: 1 hour × ₹50 = ₹50
- Night: 1 hour × ₹25 (50% of ₹50) = ₹25

### ParkingManager (Service)

```java
public class ParkingManager {
    private ParkingLot parkingLot;
    private PricingStrategy pricingStrategy;

    public int bookVehicle(Vehicle vehicle)
    // Coordinates with ParkingLot to allocate slot
    // Returns: Slot index

    public double exitVehicle(int slotIndex)
    // 1. Retrieves vehicle from slot
    // 2. Sets exit time
    // 3. Calculates fee using strategy
    // 4. Logs operation
    // Returns: Calculated fee

    public void setPricingStrategy(PricingStrategy newStrategy)
    // Switches pricing algorithm at runtime
}
```

**Orchestration Flow**:

```
1. bookVehicle(vehicle)
   ↓
2. parkingLot.bookVehicle(vehicle)
   ↓
3. parkingLot.findAvailableSlot()
   ↓
4. slot.bookSlot(vehicle)
   ↓
5. Return slot index
```

### SystemLogger (Thread)

```java
public class SystemLogger extends Thread {
    private String vehicleNumber;
    private String vehicleType;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;

    public SystemLogger(String vehicleNumber, String vehicleType,
                       LocalDateTime entryTime,
                       LocalDateTime exitTime, double fee)

    @Override
    public void run() {
        // 1. Sleep 500ms (simulate I/O)
        // 2. Format ticket
        // 3. Append to parking_tickets.log
        // 4. Print confirmation
    }
}
```

**Lifecycle**:

```
┌─────────────────┐
│  Create Logger  │
│ new SystemLogger│
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│  Start Thread   │
│  logger.start() │
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│   Run Thread    │
│   run() method  │
│  Write to file  │
└────────┬────────┘
         │
         ↓
┌─────────────────┐
│  Thread Exits   │
│  Completes task │
└─────────────────┘
```

---

## Design Patterns

### 1. Strategy Pattern

**Problem**: Different pricing algorithms needed at runtime

**Solution**:

```java
interface PricingStrategy {
    double calculateFee(Vehicle vehicle);
}

// Switch strategies
manager.setPricingStrategy(new HourlyPricing());
manager.setPricingStrategy(new NightPricing());
```

**Benefits**:

- Add new pricing without modifying existing code
- Runtime algorithm switching
- Easy testing with mock strategies

### 2. Template Method Pattern

**Problem**: Common vehicle structure, different rates

**Solution**:

```java
abstract class Vehicle {
    // Template: vehicles have number and time tracking
    protected String vehicleNumber;
    protected LocalDateTime entryTime;

    // Template methods: subclasses must implement
    abstract String getVehicleType();
    abstract double getHourlyRate();
}
```

### 3. Factory Pattern (Implicit)

**Problem**: Creating vehicles of different types

**Solution**:

```java
// Could extract to VehicleFactory class
public class VehicleFactory {
    public static Vehicle createVehicle(String type, String number) {
        switch(type) {
            case "CAR": return new Car(number);
            case "BIKE": return new Bike(number);
            case "TRUCK": return new Truck(number);
            default: throw new IllegalArgumentException();
        }
    }
}
```

### 4. Observer Pattern (Frontend)

**Problem**: UI needs to update when parking state changes

**Solution** (JavaScript):

```javascript
// Update UI when vehicle is booked
renderParkingGrid();
updateStats();

// Reactive updates
bookVehicle(vehicle); // State change
renderParkingGrid(); // UI updates
```

---

## Data Flow

### Booking Flow

```
User Input (Browser)
    ↓
JavaScript Form Handler
    ↓
Validate Vehicle Number (Regex)
    ↓
Create JavaScript Vehicle Object
    ↓
parkingManager.bookVehicle(vehicle)
    ↓
parkingLot.bookVehicle(vehicle)
    ↓
findAvailableSlot() → Linear Search
    ↓
slot.bookSlot(vehicle)
    ↓
Update slot state: isOccupied = true
    ↓
Return slot index
    ↓
renderParkingGrid() - Update UI
    ↓
updateStats() - Refresh counters
    ↓
Show Notification: "✓ Booked in Slot 3"
```

### Exit Flow

```
User Clicks Occupied Slot
    ↓
displayExitModal() - Show details
    ↓
User Confirms Exit
    ↓
confirmExitBtn Click Handler
    ↓
parkingManager.exitVehicle(slotIndex)
    ↓
parkingLot.exitVehicle(slotIndex)
    ↓
slot.vacateSlot() - Free slot
    ↓
vehicle.setExitTime(now)
    ↓
pricingStrategy.calculateFee(vehicle)
    ↓
Display Receipt Modal
    ↓
renderParkingGrid() - Update UI
    ↓
Show Notification: "✓ Fee: ₹50.00"
```

### Java Backend Flow

```
Main.java Starts
    ↓
Create ParkingLot (10 empty slots)
    ↓
Create ParkingManager with HourlyPricing
    ↓
Book Car: AB-12-CD-1234
    ↓
Manager calls: parkingLot.bookVehicle(car)
    ↓
findAvailableSlot() returns 0
    ↓
slots[0].bookSlot(car)
    ↓
Display Status
    ↓
Exit Car from Slot 1
    ↓
Manager calls: parkingLot.exitVehicle(0)
    ↓
slots[0].vacateSlot() returns car
    ↓
car.setExitTime(now)
    ↓
pricingStrategy.calculateFee(car)
    ↓
Create SystemLogger Thread
    ↓
logger.start() - Non-blocking
    ↓
logger.run() - Saves ticket to file
    ↓
logger.join() - Wait for completion
    ↓
Display Receipt with Fee
```

---

## API Reference

### Vehicle Class API

```java
// Constructor
Vehicle(String vehicleNumber)
  // Throws: IllegalArgumentException if invalid format

// Abstract Methods
abstract String getVehicleType()
abstract double getHourlyRate()

// Public Methods
boolean isValidVehicleNumber(String number)
  // Returns: true if format AA-00-AA-0000

long getParkingDurationMinutes()
  // Returns: minutes between entry and exit
  // Returns: 0 if not exited yet

LocalDateTime getEntryTime()
LocalDateTime getExitTime()
void setExitTime(LocalDateTime exitTime)
String getVehicleNumber()
String toString()
```

### ParkingLot Class API

```java
// Constructor
ParkingLot()
  // Creates 10 empty slots

// Core Operations
int findAvailableSlot()
  // Returns: Index 0-9, or -1 if full
  // Complexity: O(n)

int bookVehicle(Vehicle vehicle)
  // Returns: Slot index
  // Throws: IllegalStateException if full

Vehicle exitVehicle(int slotIndex)
  // Returns: Vehicle that exited
  // Throws: IllegalArgumentException if invalid index
  // Throws: IllegalStateException if not occupied

// Status Methods
int getOccupiedCount()
int getAvailableCount()
int getTotalSlots()
ParkingSlot getSlot(int slotIndex)
ParkingSlot[] getAllSlots()
void displayStatus()
```

### PricingStrategy Interface API

```java
interface PricingStrategy {
    double calculateFee(Vehicle vehicle)
    // Precondition: vehicle.getExitTime() != null
    // Returns: Amount in currency units
    // Throws: IllegalStateException if not exited
}
```

### SystemLogger Thread API

```java
SystemLogger(String vehicleNumber, String vehicleType,
            LocalDateTime entryTime, LocalDateTime exitTime,
            double fee)

void run()
  // Executes in separate thread
  // Saves ticket to parking_tickets.log
  // Creates formatted receipt

void start()
  // Launches the thread (inherited from Thread)

void join()
  // Waits for thread completion
  // Throws: InterruptedException
```

---

## Configuration & Constants

### Vehicle Rates

| Type  | Rate      | Use Case           |
| ----- | --------- | ------------------ |
| Car   | ₹50/hour  | Regular sedan      |
| Bike  | ₹20/hour  | Two-wheeler        |
| Truck | ₹100/hour | Commercial vehicle |

### Pricing Rules

| Strategy | Rule                            |
| -------- | ------------------------------- |
| Hourly   | Charge per hour (rounded up)    |
| Night    | 50% discount during 22:00-06:00 |

### System Constraints

| Constraint            | Value         |
| --------------------- | ------------- |
| Total Slots           | 10            |
| Vehicle Number Format | AA-00-AA-0000 |
| Slot Numbering        | 1-10          |
| Array Indexing        | 0-9           |

---

## Error Handling

### Exceptions Used

```java
IllegalArgumentException
  // Invalid vehicle number format
  // Invalid slot index

IllegalStateException
  // Slot already occupied
  // Slot not occupied
  // Parking lot is full
  // Vehicle hasn't exited yet

InterruptedException
  // Thread interrupted during sleep

IOException
  // File write error in SystemLogger
```

### Example Error Scenarios

```java
// Invalid vehicle number
try {
    Vehicle v = new Car("INVALID");  // Format error
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
    // Output: Invalid vehicle number format...
}

// Parking lot full
try {
    // Book 10 vehicles...
    manager.bookVehicle(11thVehicle);
} catch (IllegalStateException e) {
    System.out.println(e.getMessage());
    // Output: Parking lot is full!
}

// Double booking
try {
    slot.bookSlot(vehicle1);
    slot.bookSlot(vehicle2);  // Error!
} catch (IllegalStateException e) {
    System.out.println(e.getMessage());
    // Output: Slot X is already occupied
}
```

---

## Concurrency Considerations

### Thread Safety

Current implementation is single-threaded for main operations:

- BookVehicle: Not concurrent (synchronous)
- ExitVehicle: Not concurrent (synchronous)
- SystemLogger: Separate thread for I/O

### For Production

```java
// Add synchronization
public synchronized int bookVehicle(Vehicle vehicle) { ... }
public synchronized Vehicle exitVehicle(int slotIndex) { ... }

// Or use ReentrantLock
private ReentrantLock lock = new ReentrantLock();
public int bookVehicle(Vehicle vehicle) {
    lock.lock();
    try {
        // Critical section
    } finally {
        lock.unlock();
    }
}

// Or use ConcurrentHashMap for slot tracking
private Map<Integer, ParkingSlot> slots =
    new ConcurrentHashMap<>();
```

---

## Performance Analysis

### Time Complexity

```
Operation               | Complexity | Notes
------------------------|-----------|------------------------------------------
findAvailableSlot()     | O(n)      | n = number of slots (10)
bookVehicle()           | O(n)      | Calls findAvailableSlot()
exitVehicle()           | O(1)      | Direct array access
calculateFee()          | O(1)      | Simple arithmetic
displayStatus()         | O(n)      | Iterates all slots
isValidVehicleNumber()  | O(1)      | Regex matching
```

### Space Complexity

```
Data Structure          | Space     | Notes
------------------------|-----------|------------------------------------------
ParkingLot              | O(n)      | n slots
Vehicle objects         | O(m)      | m parked vehicles
SystemLogger threads    | O(1)      | One at a time
```

### Optimization Opportunities

1. **Slot Lookup**: Use Queue/Deque for O(1) next available
2. **Status Display**: Cache statistics, update on change
3. **Logging**: Use StringBuilder instead of String concatenation
4. **Validation**: Compile regex pattern once (done!)

---

This documentation provides complete technical understanding of the Smart Parking System architecture and implementation.
