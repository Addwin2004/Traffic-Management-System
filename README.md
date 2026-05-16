# 🅿️ Smart Parking System

A comprehensive demonstration of Java OOP concepts with an interactive frontend dashboard.
<img width="1890" height="1077" alt="Screenshot 2026-05-09 183656" src="https://github.com/user-attachments/assets/4129e997-e278-4092-8417-989e9771b26b" />

## Project Structure

```
Smart Parking System/
├── com/parking/
│   ├── model/
│   │   ├── Vehicle.java          (Abstract class - Abstraction)
│   │   ├── Car.java              (Inheritance)
│   │   ├── Bike.java             (Inheritance)
│   │   ├── Truck.java            (Inheritance)
│   │   ├── ParkingSlot.java       (Model class)
│   │   └── ParkingLot.java        (Core logic - Automatic Allocation)
│   ├── strategy/
│   │   ├── PricingStrategy.java   (Interface - Strategy pattern)
│   │   ├── HourlyPricing.java     (Implementation)
│   │   └── NightPricing.java      (Implementation)
│   └── service/
│       └── ParkingManager.java    (Service layer)
├── Main.java                      (Entry point - Demo)
├── SystemLogger.java              (Multi-threading)
├── index.html                     (Frontend Dashboard)
├── styles.css                     (Modern CSS - Flexbox/Grid)
├── script.js                      (Frontend Logic)
└── README.md                      (This file)
```

## Core OOP Concepts Demonstrated

### 1. **Abstraction**

- `Vehicle` is an abstract class with:
  - Concrete properties: `vehicleNumber`, `entryTime`, `exitTime`
  - Abstract methods: `getVehicleType()`, `getHourlyRate()`
  - Vehicle number validation using Regex

### 2. **Inheritance**

- `Car`, `Bike`, and `Truck` classes extend `Vehicle`
- Each implements abstract methods with specific rates
- Different hourly rates: Car (₹50), Bike (₹20), Truck (₹100)

### 3. **Interface & Strategy Pattern**

- `PricingStrategy` interface defines contract for fee calculation
- Two implementations:
  - `HourlyPricing`: Fixed hourly rates
  - `NightPricing`: 50% discount during night hours (10 PM - 6 AM)

### 4. **Multi-threading**

- `SystemLogger` thread saves parking tickets to file
- Runs in background without blocking main operations
- Demonstrates proper thread lifecycle management

### 5. **Automatic Allocation**

- `ParkingLot.findAvailableSlot()` finds next available slot
- Uses array iteration to locate first green/available slot
- Returns -1 if lot is full

### 6. **Validation**

- Vehicle number format: `AA-00-AA-0000`
- Regex pattern: `^[A-Z]{2}-\d{2}-[A-Z]{2}-\d{4}$`
- Both Java and JavaScript validate the same pattern

## Running the Backend (Java)

### Prerequisites

- Java JDK 8 or higher
- Command-line/Terminal access

### Compilation

**On Windows (PowerShell):**

```powershell
# Navigate to project directory
cd "Smart Parking System"

# Compile all Java files
javac -d . Main.java SystemLogger.java com\parking\model\*.java com\parking\strategy\*.java com\parking\service\*.java
```

**On macOS/Linux:**

```bash
cd "Smart Parking System"

javac -d . Main.java SystemLogger.java com/parking/model/*.java com/parking/strategy/*.java com/parking/service/*.java
```

### Execution

**On Windows (PowerShell):**

```powershell
java Main
```

**On macOS/Linux:**

```bash
java Main
```

### What the Demo Shows

1. ✓ Booking vehicles (Car, Bike, Truck)
2. ✓ Displaying parking lot status
3. ✓ Vehicle exit with fee calculation
4. ✓ Multi-threading: SystemLogger saves tickets to `parking_tickets.log`
5. ✓ Strategy switching: Changes pricing from Hourly to Night
6. ✓ Validation: Demonstrates invalid vehicle number rejection
7. ✓ Full lot scenario: Shows error when lot is full

## Running the Frontend (Web Dashboard)

### Method 1: Live Server (Recommended)

1. Install VS Code extension: "Live Server" by Ritwick Dey
2. Right-click on `index.html`
3. Select "Open with Live Server"
4. Dashboard opens at `http://127.0.0.1:5500`

### Method 2: Simple Python Server

```bash
# Python 3
python -m http.server 8000

# Then open: http://localhost:8000
```

### Method 3: Direct File

- Simply open `index.html` in your web browser

## Frontend Features

### Visual Design

- **Modern Layout**: CSS Grid & Flexbox for responsive design
- **10 Parking Slots**: Visual representation with status
- **Color Coding**:
  - 🟢 Green = Available slot
  - 🔴 Red = Occupied slot

### Interactive Elements

1. **Booking Form**:
   - Vehicle type dropdown (Car, Bike, Truck)
   - Vehicle number input with live validation
   - Real-time format guidance: `AA-00-AA-0000`

2. **Parking Grid**:
   - Click available slot to book
   - Click occupied slot to exit
   - Live slot updates

3. **Statistics Dashboard**:
   - Total slots: 10
   - Occupied count
   - Available count
   - Progress bar showing occupancy

4. **Exit Modal**:
   - Shows vehicle details
   - Displays parking duration
   - Confirm or cancel exit

5. **Receipt Modal**:
   - Itemized parking charges
   - Entry & exit times
   - Duration and rate
   - **Total fee calculated**

6. **Notifications**:
   - Success messages (green)
   - Error messages (red)
   - Info messages (blue)

## Testing Scenarios

### Scenario 1: Book and Exit a Vehicle

1. Select "Car" from dropdown
2. Enter vehicle number: `AB-12-CD-1234`
3. Click "Book Slot"
4. Click the red occupied slot
5. Click "Confirm Exit"
6. View the receipt with calculated fee

### Scenario 2: Multiple Vehicles

1. Book a Car: `AB-12-CD-1234`
2. Book a Bike: `EF-45-GH-5678`
3. Book a Truck: `IJ-78-KL-9012`
4. Observe parking lot fills up (shows 3/10 occupied)
5. Exit vehicles in any order

### Scenario 3: Invalid Input Handling

1. Try vehicle number: `INVALID-FORMAT`
2. See error message: "Invalid vehicle number format"
3. Try with correct format: `AB-12-CD-1234`
4. Successfully books

### Scenario 4: Full Parking Lot

1. Book vehicles until all 10 slots are filled
2. Try to book 11th vehicle
3. See error: "Parking lot is full!"

## Code Quality Features

### Java Code

- ✅ Clean package organization (com.parking.\*)
- ✅ Professional documentation (Javadoc comments)
- ✅ Proper exception handling
- ✅ Thread-safe logging
- ✅ Interview-ready structure
- ✅ SOLID principles applied
- ✅ No server-side dependencies (No Servlets/Tomcat)

### Frontend Code

- ✅ Object-oriented JavaScript (ES6 classes)
- ✅ Mirrors Java architecture exactly
- ✅ Clean separation of concerns
- ✅ Modern CSS (Flexbox/Grid)
- ✅ Responsive design (mobile-friendly)
- ✅ Input validation
- ✅ No backend required (Pure JavaScript)

## Key Files Explained

### `com/parking/model/Vehicle.java`

- Abstract base class
- Vehicle number validation with Regex
- Duration calculation methods
- Template for subclasses

### `com/parking/model/ParkingLot.java`

- Array-based slot management
- `findAvailableSlot()` - Core allocation logic
- Status tracking methods

### `com/parking/strategy/PricingStrategy.java`

- Interface defining fee calculation contract
- Enables strategy switching at runtime
- Design Pattern: Strategy Pattern

### `SystemLogger.java`

- Extends `Thread` class
- Saves tickets in background
- File I/O demonstration
- Demonstrates concurrency

### `script.js`

- Mirrors all Java classes in JavaScript
- Vehicle, ParkingLot, PricingStrategy, etc.
- Event handling for UI interactions
- Real-time validation

## Performance Notes

- **Backend**: Handles instant slot allocation (O(n) search)
- **Frontend**: Instant UI updates with DOM manipulation
- **Memory**: Efficient use of data structures
- **Logging**: Non-blocking thread for file I/O

## Interview Talking Points

1. **OOP Concepts**: Vehicle abstraction, inheritance hierarchy, strategy pattern
2. **Data Structures**: Array-based slot management
3. **Design Patterns**: Strategy pattern for pricing, Factory for vehicle creation
4. **Multi-threading**: SystemLogger demonstrates Thread lifecycle
5. **Validation**: Regex-based vehicle number pattern matching
6. **Algorithm**: Linear search for available slots
7. **Frontend-Backend Sync**: JavaScript mirrors Java logic
8. **Error Handling**: Proper exception throwing and handling

## Future Enhancements

- Database integration (MySQL/PostgreSQL)
- REST API backend (Spring Boot)
- Real-time updates (WebSockets)
- Payment gateway integration
- Admin dashboard
- Vehicle history tracking
- Reservation system
- Dynamic pricing based on demand

## Files Generated

- **Java**: 11 files (Model, Strategy, Service, Logger, Main)
- **Frontend**: 3 files (HTML, CSS, JS)
- **Total LOC**: ~1500 lines of professional code

## License

Educational project - Open for learning and modification.

---

**Created by**: Expert Java Developer & Frontend Designer  
**Purpose**: OOP Concept Demonstration & Interview Preparation  
**Version**: 1.0
