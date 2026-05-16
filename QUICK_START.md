# Quick Start Guide - Smart Parking System

## 🚀 Getting Started (5 Minutes)

### Option 1: Run Frontend (Immediate Demo)

1. Open `index.html` in your web browser
2. Book vehicles using the form
3. Click slots to exit vehicles
4. See pricing calculated instantly

**No Java knowledge needed!**

---

### Option 2: Run Java Backend (Shows OOP Concepts)

#### Windows Users:

```batch
run.bat
```

Then select option "3. Compile and Run"

#### macOS/Linux Users:

```bash
chmod +x run.sh
./run.sh
```

Then select option "3. Compile and Run"

#### Manual Compilation (Windows):

```powershell
javac -d . Main.java SystemLogger.java com\parking\model\*.java com\parking\strategy\*.java com\parking\service\*.java
java Main
```

#### Manual Compilation (macOS/Linux):

```bash
javac -d . Main.java SystemLogger.java com/parking/model/*.java com/parking/strategy/*.java com/parking/service/*.java
java Main
```

---

## 📋 What You'll See

### Java Demo Output

```
╔══════════════════════════════════════╗
║   SMART PARKING SYSTEM - DEMO       ║
╚══════════════════════════════════════╝

--- DEMO 1: Booking a Car ---
✓ Vehicle booked successfully!
  [CAR] Vehicle: AB-12-CD-1234 | Entry: 2026-05-07T10:30:45.123
  Slot: 1

=== PARKING LOT STATUS ===
Total Slots: 10
Occupied: 1
Available: 9
------------------------
...
```

### Frontend Demo

- Interactive 10-slot grid
- Real-time slot status updates
- Automatic price calculation
- Modern, responsive design

---

## 💡 Key Demonstrations

### OOP Concepts Shown

1. ✅ **Abstraction** - Vehicle abstract class
2. ✅ **Inheritance** - Car, Bike, Truck extend Vehicle
3. ✅ **Interfaces** - PricingStrategy interface
4. ✅ **Polymorphism** - HourlyPricing, NightPricing implementations
5. ✅ **Multi-threading** - SystemLogger thread saves tickets
6. ✅ **Encapsulation** - Private fields, public getters/setters

### Patterns Implemented

- **Strategy Pattern** - Pricing strategy switching
- **Factory Pattern** - Vehicle creation
- **Observer Pattern** (Frontend) - State updates

### Features

- **Validation** - Vehicle number regex pattern
- **Exception Handling** - Proper error throwing
- **File I/O** - Parking tickets logged to file
- **Thread Safety** - Background logging

---

## 📂 File Organization

```
Smart Parking System/
├── Backend (Java)
│   ├── com/parking/model/     ← Vehicle hierarchy
│   ├── com/parking/strategy/  ← Pricing strategies
│   ├── com/parking/service/   ← Business logic
│   ├── Main.java              ← Run this
│   └── SystemLogger.java      ← Background thread
│
├── Frontend (Web)
│   ├── index.html             ← Dashboard
│   ├── styles.css             ← Modern styling
│   └── script.js              ← Interactive logic
│
├── Scripts
│   ├── run.bat                ← Windows
│   └── run.sh                 ← macOS/Linux
│
└── Documentation
    └── README.md              ← Full documentation
```

---

## 🧪 Testing Scenarios

### Test 1: Basic Booking & Exit

1. Open `index.html`
2. Select "Car"
3. Enter: `AB-12-CD-1234`
4. Click "Book Slot"
5. Click the red slot
6. Click "Confirm Exit"
7. See receipt with calculated fee: ₹50/hour

### Test 2: Vehicle Number Validation

1. Try entering: `INVALID-FORMAT`
2. See error message
3. Try: `AB-12-CD-1234`
4. Works perfectly!

### Test 3: Fill Parking Lot

1. Book 10 vehicles one by one
2. Try to book 11th
3. See error: "Parking lot is full!"

### Test 4: Multi-vehicle Management

1. Book: Car, Bike, Truck
2. Exit in random order
3. Each calculates correct fee:
   - Car: ₹50/hour
   - Bike: ₹20/hour
   - Truck: ₹100/hour

---

## 💻 Example Commands

### Windows PowerShell

```powershell
# Navigate to project
cd "C:\Users\YourName\OneDrive\Desktop\dudu\Smart Parking System"

# Quick run
.\run.bat

# Or manual compile
javac -d . Main.java SystemLogger.java com\parking\model\*.java com\parking\strategy\*.java com\parking\service\*.java
java Main
```

### macOS/Linux Terminal

```bash
# Navigate to project
cd ~/Desktop/dudu/"Smart Parking System"

# Make script executable
chmod +x run.sh

# Run
./run.sh

# Or manual compile
javac -d . Main.java SystemLogger.java com/parking/model/*.java com/parking/strategy/*.java com/parking/service/*.java
java Main
```

---

## 🎯 Interview Talking Points

When demoing this project, emphasize:

1. **Architecture**
   - "Clean separation: model, strategy, service packages"
   - "No dependencies on external frameworks"

2. **OOP**
   - "Vehicle is abstract with concrete subclasses"
   - "Strategy pattern for flexible pricing"

3. **Code Quality**
   - "Validation using regex"
   - "Proper exception handling"
   - "Professional JavaDoc comments"

4. **Frontend Integration**
   - "JavaScript mirrors Java class structure"
   - "Demonstrates understanding of both platforms"

5. **Concurrency**
   - "SystemLogger thread shows multi-threading"
   - "Non-blocking I/O for file operations"

---

## 📊 Stats

- **Java Classes**: 11 total
- **Lines of Code**: ~1,500
- **Frontend Components**: 3 files
- **Total Features**: 20+
- **Interview Readiness**: ⭐⭐⭐⭐⭐

---

## ✅ Checklist Before Interview

- [ ] Run Java demo (shows backend works)
- [ ] Test frontend in browser (shows UI)
- [ ] Show README (explains architecture)
- [ ] Check parking_tickets.log created (proves threading)
- [ ] Demonstrate validation (shows error handling)
- [ ] Show full parking lot error (edge cases)

---

## 📞 Troubleshooting

### Java not found?

```
Install Java JDK from: https://www.oracle.com/java/technologies/downloads/
```

### Compilation fails?

```
Make sure you're in the right directory:
cd "Smart Parking System"

Then run the compile command again
```

### Frontend not loading?

```
Use VS Code Live Server extension (easiest way)
or run: python -m http.server 8000
then open: http://localhost:8000
```

### Port 8000 already in use?

```
Use different port:
python -m http.server 8080
```

---

**This project is interview-ready and demonstrates professional coding practices!** 🎉
