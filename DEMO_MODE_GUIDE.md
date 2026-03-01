# 🚀 DEMO MODE - Quick Start Guide

## Three Ways to Run the Project

---

## 1️⃣ AUTOMATED DEMO (No UI Interaction Required) ⭐ **RECOMMENDED FOR QUICK VIEW**

**Perfect for:** Reviewers, graders, anyone who wants to see the system in action immediately.

### Run:
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Demo.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Demo
```

### What It Does:
- ✅ Automatically demonstrates all features
- ✅ Parks multiple vehicles (Motorcycle, Car, Bus)
- ✅ Shows real-time availability updates
- ✅ Exits vehicles and calculates fees
- ✅ Displays transaction receipts
- ✅ Shows final parking lot status
- ✅ No user input required - just watch!

### Duration: ~15 seconds (automatic with pauses)

---

## 2️⃣ INTERACTIVE UI WITH PRE-LOADED DATA

**Perfect for:** Testing the UI with existing data already in the system.

### Run:
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Main demo
```

### What You Get:
- ✅ **10 vehicles already parked:**
  - 3 Motorcycles: MOTO001, MOTO002, BIKE123
  - 5 Cars: CAR001, CAR002, ABC123, XYZ789, TEST99
  - 2 Buses: BUS001, BUS002

- ✅ **5 completed transactions** in history

- ✅ **Interactive menu** where you can:
  - View current status (Option 3)
  - Park more vehicles (Option 1)
  - Exit vehicles by ticket or license plate (Option 2)
  - Try exiting: `MOTO001`, `CAR001`, `BUS001`, etc.

### Try This:
```
1. Choose Option 3 → See 10 vehicles parked
2. Choose Option 2 → Exit vehicle
   - Enter license plate: CAR001
   - See fee calculation!
3. Choose Option 3 → See updated availability
```

---

## 3️⃣ STANDARD INTERACTIVE UI (Empty Parking Lot)

**Perfect for:** Full manual testing, demonstrations where you control everything.

### Run:
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Main
```

### What You Get:
- Empty parking lot
- Full interactive console menu
- Park and exit vehicles manually

---

## 📊 Quick Comparison

| Mode | Command | Pre-loaded Data | Interaction | Best For |
|------|---------|----------------|-------------|----------|
| **Automated Demo** | `java Demo` | Yes | None (watch) | Quick review ⭐ |
| **UI + Demo Data** | `java Main demo` | Yes | Full UI | Testing with data |
| **Standard UI** | `java Main` | No | Full UI | Manual demo |

---

## 🎯 FOR GRADERS/REVIEWERS: USE AUTOMATED DEMO

If you just want to see the system working **without any clicks**, run:

```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Demo.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Demo
```

**Sit back and watch the system demonstrate itself!** 🍿

---

## 📋 What the Demo Shows

### Automated Demo (Demo.java) Shows:
1. ✅ Empty parking lot initial state
2. ✅ Parking motorcycle → Get ticket
3. ✅ Parking car → Get ticket
4. ✅ Parking bus → Get ticket
5. ✅ Parking multiple vehicles
6. ✅ Real-time availability updates
7. ✅ Exit by ticket ID → Fee calculation
8. ✅ Exit by license plate → Fee calculation
9. ✅ Loading additional demo data
10. ✅ Final status with revenue tracking

### Pre-loaded Vehicles (Main demo mode):
```
Currently Parked:
- MOTO001, MOTO002, BIKE123 (Motorcycles)
- CAR001, CAR002, ABC123, XYZ789, TEST99 (Cars)
- BUS001, BUS002 (Buses)

Completed Transactions:
- PREV001, PREV002, PREV003, PREV004, PREV005 (Already exited)
```

---

## 🔥 QUICK DEMO COMMANDS

### See it work (no interaction):
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Demo.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Demo
```

### Play with pre-loaded data:
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Main demo
```

### Start fresh:
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Main
```

---

## ✅ WHAT GETS DEMONSTRATED

### Features:
- ✅ Multi-vehicle type support (Motorcycle, Car, Bus)
- ✅ Automatic spot allocation by size
- ✅ Multi-floor parking management
- ✅ Real-time availability tracking
- ✅ Entry/exit time recording
- ✅ Duration-based fee calculation
- ✅ Vehicle type-based pricing
- ✅ Transaction history
- ✅ Revenue tracking

### Technical:
- ✅ Design Patterns (Singleton, Factory, Strategy, Observer, Repository)
- ✅ SOLID Principles (all 5 demonstrated)
- ✅ Thread-safe operations
- ✅ Clean architecture
- ✅ Professional code structure

---

## 🎓 FOR PRESENTATION

**Recommended Flow:**

1. **Start with Automated Demo** (1 minute)
   - `java Demo` - Let it run automatically
   - Shows all features working

2. **Then Show Interactive UI** (2 minutes)
   - `java Main demo` - Start with data
   - Interact: View availability, exit a vehicle

3. **Explain Architecture** (2 minutes)
   - Show package structure
   - Explain design patterns
   - Point to documentation

**Total: 5 minutes for complete demo!**

---

## 💡 TIPS

### For Quick Assessment:
Just run: `java Demo` and watch!

### For Testing:
Run: `java Main demo` and try exiting these:
- `MOTO001` (Motorcycle - $5/hour)
- `CAR001` (Car - $10/hour)
- `BUS001` (Bus - $20/hour)

### For Full Control:
Run: `java Main` and manually park/exit

---

**Created:** March 1, 2026  
**Demo Mode:** ✅ Ready to Use  
**Pre-loaded Data:** ✅ Available

