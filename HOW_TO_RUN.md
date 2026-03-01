# 🚀 HOW TO RUN - SUPER SIMPLE GUIDE

## Choose Your Method (Easiest to Full Control)

---

## ⭐ METHOD 1: ONE-CLICK AUTOMATED DEMO (EASIEST!)

**Best for:** Graders, reviewers, quick assessment

### Windows (Double-click):
```
Just double-click: run-demo.bat
```

### Manual (PowerShell/CMD):
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Demo.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Demo
```

**What happens:**
- ✅ System runs completely automatically
- ✅ Shows all features (15 seconds)
- ✅ No keyboard input needed
- ✅ Perfect for quick review

**You see:**
- Parking vehicles → Tickets
- Real-time availability updates
- Exiting vehicles → Fee receipts
- Transaction history
- Revenue tracking

---

## 🎮 METHOD 2: INTERACTIVE WITH PRE-LOADED DATA

**Best for:** Testing, playing with the system

### Windows (Double-click):
```
Just double-click: run-interactive-demo.bat
```

### Manual (PowerShell/CMD):
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Main demo
```

**What you get:**
- ✅ 10 vehicles already parked
- ✅ 5 completed transactions
- ✅ Interactive menu
- ✅ Try exiting: CAR001, MOTO001, BUS001

**Menu options:**
1. Park Vehicle
2. Exit Vehicle ← Try this with existing vehicles!
3. View Availability ← See the 10 parked vehicles
4. View Parking Rates
5. Exit System

---

## 📝 METHOD 3: STANDARD UI (EMPTY PARKING LOT)

**Best for:** Full manual demo

### Windows (Double-click):
```
Just double-click: run.bat
```

### Manual (PowerShell/CMD):
```powershell
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java repository/*.java util/*.java config/*.java
java Main
```

**What you get:**
- Empty parking lot
- Full control
- Manual parking/exiting

---

## 🎯 QUICK REFERENCE

| Method | File to Run | Pre-loaded? | Interaction | Time |
|--------|------------|-------------|-------------|------|
| **Automated** | `run-demo.bat` | Yes | None | 15 sec |
| **Interactive + Data** | `run-interactive-demo.bat` | Yes | Full | 2-5 min |
| **Standard** | `run.bat` | No | Full | 2-5 min |

---

## 💡 FOR GRADERS/REVIEWERS

### Absolute Easiest Way:
1. Navigate to project folder
2. Double-click: **`run-demo.bat`**
3. Watch the system demonstrate itself
4. Done!

**No typing, no commands, just watch!** ⭐

---

## 🎬 PRE-LOADED DEMO VEHICLES

When you run `run-interactive-demo.bat` or `java Main demo`, you get:

```
Currently Parked:
├── Motorcycles: MOTO001, MOTO002, BIKE123
├── Cars: CAR001, CAR002, ABC123, XYZ789, TEST99
└── Buses: BUS001, BUS002

Completed (History):
└── PREV001, PREV002, PREV003, PREV004, PREV005
```

**Try exiting any of the parked vehicles to see fee calculation!**

---

## ✅ STEP-BY-STEP: FIRST TIME RUNNING

### For Automated Demo:
1. Open File Explorer
2. Go to: `C:\git\Smart Parking Lot System`
3. Double-click: `run-demo.bat`
4. Watch!

### For Interactive Demo:
1. Open File Explorer
2. Go to: `C:\git\Smart Parking Lot System`
3. Double-click: `run-interactive-demo.bat`
4. See menu → Choose Option 3 to view parked vehicles
5. Choose Option 2 to exit a vehicle (try: CAR001)

### For Standard:
1. Open File Explorer
2. Go to: `C:\git\Smart Parking Lot System`
3. Double-click: `run.bat`
4. Use menu to park/exit vehicles manually

---

## 📊 WHAT EACH MODE DEMONSTRATES

### Automated Demo Shows:
- ✅ Parking (Motorcycle, Car, Bus)
- ✅ Automatic spot allocation
- ✅ Real-time availability
- ✅ Fee calculation
- ✅ Transaction receipts
- ✅ Revenue tracking
- ✅ All 16 requirements working

### Interactive Demo Lets You:
- ✅ View 10 pre-parked vehicles
- ✅ Exit vehicles and see fees
- ✅ Park more vehicles
- ✅ Test all features manually
- ✅ See transaction history

### Standard UI Gives:
- ✅ Full manual control
- ✅ Empty starting point
- ✅ Complete testing freedom

---

## 🎓 FOR PRESENTATION

**5-Minute Perfect Demo:**

**Minute 1:** Double-click `run-demo.bat`
- Automated demonstration
- Shows everything working

**Minute 2:** Double-click `run-interactive-demo.bat`
- Show Option 3 (10 vehicles parked)
- Explain multi-floor allocation

**Minute 3:** Choose Option 2
- Exit CAR001
- Show fee calculation ($10/hour)

**Minute 4:** Open documentation
- Show DESIGN_DOCUMENTATION.md
- Point to design patterns

**Minute 5:** Q&A
- Answer questions
- Show code if requested

---

## 🔧 TROUBLESHOOTING

### "Nothing happens when I double-click .bat file"
**Solution:** Right-click → Edit to see the commands, then run in PowerShell manually

### "Compilation errors"
**Solution:** Make sure you're in the correct directory. All .bat files handle this automatically.

### "Can't find java"
**Solution:** Make sure Java JDK is installed and in PATH

---

## 📁 ALL AVAILABLE FILES

```
C:\git\Smart Parking Lot System\
├── run-demo.bat ⭐ Automated demo (EASIEST)
├── run-interactive-demo.bat ⭐ UI with data
├── run.bat ⭐ Standard UI
├── src/
│   ├── Demo.java (Automated demonstration)
│   ├── Main.java (Interactive UI)
│   └── ... (all other source files)
└── Documentation/
    ├── DEMO_MODE_GUIDE.md
    ├── README.md
    └── ... (11 other docs)
```

---

## 🏆 SUMMARY

### Absolute Easiest:
**Double-click: `run-demo.bat`** → Done! ⭐

### Want to Interact:
**Double-click: `run-interactive-demo.bat`** → Play with 10 vehicles ⭐

### Want Full Control:
**Double-click: `run.bat`** → Manual mode

**All three compile automatically and just work!** ✅

---

**Created:** March 1, 2026  
**Difficulty:** ⭐ Super Easy (One-Click)  
**Time to Demo:** 15 seconds - 5 minutes

