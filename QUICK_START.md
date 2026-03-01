# Quick Start Guide - Smart Parking Lot System

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Command line terminal (PowerShell, CMD, or Terminal)

### Installation & Setup

#### Step 1: Navigate to Project Directory
```powershell
cd "C:\git\Smart Parking Lot System\src"
```

#### Step 2: Compile the Project
```powershell
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java
```

#### Step 3: Run the Application
```powershell
java Main
```

---

## 📖 User Guide

### Main Menu Options

```
┌────────────────────────────────────────────────────────┐
│                    MAIN MENU                           │
├────────────────────────────────────────────────────────┤
│  1. Park Vehicle                                       │
│  2. Exit Vehicle                                       │
│  3. View Availability                                  │
│  4. View Parking Rates                                 │
│  5. Exit System                                        │
└────────────────────────────────────────────────────────┘
```

---

## 💡 Usage Examples

### Example 1: Parking a Motorcycle

**Steps:**
1. Select option `1` (Park Vehicle)
2. Select vehicle type `1` (Motorcycle)
3. Enter license plate: `ABC123`

**Expected Output:**
```
┌────── PARK VEHICLE ──────┐
Select vehicle type:
  1. Motorcycle
  2. Car
  3. Bus
Enter choice (1-3): 1
Enter license plate number: ABC123

✓ Vehicle parked successfully!

╔════════════════════════════════════════╗
║         PARKING TICKET                 ║
╠════════════════════════════════════════╣
║ Ticket ID    : TKT-000001              ║
║ Vehicle      : Motorcycle              ║
║ License Plate: ABC123                  ║
║ Spot         : F1-S001                 ║
║ Floor        : 1                       ║
║ Entry Time   : 2026-03-01 10:30:00    ║
╚════════════════════════════════════════╝

✓ Motorcycle [ABC123] parked at F1-S001 (Floor 1)
```

---

### Example 2: Parking a Car

**Steps:**
1. Select option `1` (Park Vehicle)
2. Select vehicle type `2` (Car)
3. Enter license plate: `XYZ789`

**Expected Output:**
```
✓ Vehicle parked successfully!

╔════════════════════════════════════════╗
║         PARKING TICKET                 ║
╠════════════════════════════════════════╣
║ Ticket ID    : TKT-000002              ║
║ Vehicle      : Car                     ║
║ License Plate: XYZ789                  ║
║ Spot         : F1-M001                 ║
║ Floor        : 1                       ║
║ Entry Time   : 2026-03-01 10:35:00    ║
╚════════════════════════════════════════╝

✓ Car [XYZ789] parked at F1-M001 (Floor 1)
```

---

### Example 3: Parking a Bus

**Steps:**
1. Select option `1` (Park Vehicle)
2. Select vehicle type `3` (Bus)
3. Enter license plate: `BUS456`

**Expected Output:**
```
✓ Vehicle parked successfully!

╔════════════════════════════════════════╗
║         PARKING TICKET                 ║
╠════════════════════════════════════════╣
║ Ticket ID    : TKT-000003              ║
║ Vehicle      : Bus                     ║
║ License Plate: BUS456                  ║
║ Spot         : F1-L001                 ║
║ Floor        : 1                       ║
║ Entry Time   : 2026-03-01 10:40:00    ║
╚════════════════════════════════════════╝

✓ Bus [BUS456] parked at F1-L001 (Floor 1)
```

---

### Example 4: Exiting by Ticket ID

**Steps:**
1. Select option `2` (Exit Vehicle)
2. Select exit method `1` (Ticket ID)
3. Enter ticket ID: `TKT-000001`

**Expected Output (after 2 hours):**
```
┌────── EXIT VEHICLE ──────┐
Exit by:
  1. Ticket ID
  2. License Plate
Enter choice (1-2): 1
Enter ticket ID: TKT-000001

✓ Vehicle exited successfully!

╔════════════════════════════════════════╗
║         PARKING RECEIPT                ║
╠════════════════════════════════════════╣
║ Transaction ID: TXN-000001             ║
║ Ticket ID     : TKT-000001             ║
║ Vehicle       : Motorcycle             ║
║ License Plate : ABC123                 ║
║ Entry Time    : 2026-03-01 10:30:00   ║
║ Exit Time     : 2026-03-01 12:30:00   ║
║ Duration      : 2h 0m                  ║
║ Fee           : $10.00                 ║
╚════════════════════════════════════════╝

✓ Motorcycle [ABC123] exited from F1-S001 (Fee: $10.00)
```

---

### Example 5: Exiting by License Plate

**Steps:**
1. Select option `2` (Exit Vehicle)
2. Select exit method `2` (License Plate)
3. Enter license plate: `XYZ789`

**Expected Output (after 3.5 hours):**
```
Exit by:
  1. Ticket ID
  2. License Plate
Enter choice (1-2): 2
Enter license plate: XYZ789

✓ Vehicle exited successfully!

╔════════════════════════════════════════╗
║         PARKING RECEIPT                ║
╠════════════════════════════════════════╣
║ Transaction ID: TXN-000002             ║
║ Ticket ID     : TKT-000002             ║
║ Vehicle       : Car                    ║
║ License Plate : XYZ789                 ║
║ Entry Time    : 2026-03-01 10:35:00   ║
║ Exit Time     : 2026-03-01 14:05:00   ║
║ Duration      : 3h 30m                 ║
║ Fee           : $40.00                 ║
╚════════════════════════════════════════╝

✓ Car [XYZ789] exited from F1-M001 (Fee: $40.00)
```

**Note:** Fee is $40 because duration is rounded up to 4 hours × $10/hour for cars.

---

### Example 6: Viewing Availability

**Steps:**
1. Select option `3` (View Availability)

**Expected Output:**
```
╔════════════════════════════════════════════════════════╗
║  Downtown Parking Center - Availability                ║
╠════════════════════════════════════════════════════════╣
║  Floor 1:                                              ║
║    Small  (Motorcycle):  7/ 8 available                ║
║    Medium (Car):         7/ 8 available                ║
║    Large  (Bus):         3/ 4 available                ║
║  Floor 2:                                              ║
║    Small  (Motorcycle):  8/ 8 available                ║
║    Medium (Car):         8/ 8 available                ║
║    Large  (Bus):         4/ 4 available                ║
║  Floor 3:                                              ║
║    Small  (Motorcycle):  8/ 8 available                ║
║    Medium (Car):         8/ 8 available                ║
║    Large  (Bus):         4/ 4 available                ║
╠════════════════════════════════════════════════════════╣
║  Total Vehicles Parked: 3                              ║
║  Total Transactions:    2                              ║
║  Total Revenue:         $50.00                         ║
╚════════════════════════════════════════════════════════╝
```

---

### Example 7: Viewing Parking Rates

**Steps:**
1. Select option `4` (View Parking Rates)

**Expected Output:**
```
╔════════════════════════════════════════════════════════╗
║                  PARKING RATES                         ║
╠════════════════════════════════════════════════════════╣
║  Hourly Rates:                                         ║
║    Motorcycle: $5.00/hour                              ║
║    Car:        $10.00/hour                             ║
║    Bus:        $20.00/hour                             ║
║    Grace Period: 15 minutes (Free)                     ║
╠════════════════════════════════════════════════════════╣
║  Note: Fees are rounded up to the nearest hour        ║
╚════════════════════════════════════════════════════════╝
```

---

## ⚠️ Error Handling Examples

### Error 1: Parking Duplicate Vehicle

**Scenario:** Try to park a vehicle that's already in the lot

**Input:**
```
1. Park Vehicle
2. Car
License Plate: ABC123
```

**Output:**
```
❌ Error: Vehicle ABC123 is already parked!
```

---

### Error 2: No Available Spots

**Scenario:** Try to park when all suitable spots are full

**Output:**
```
❌ Error: No available parking spot for Bus
```

---

### Error 3: Invalid Ticket ID

**Scenario:** Try to exit with non-existent ticket

**Input:**
```
2. Exit Vehicle
1. Ticket ID
Ticket ID: TKT-999999
```

**Output:**
```
❌ Error: Invalid ticket ID: TKT-999999
```

---

### Error 4: Invalid License Plate

**Scenario:** Try to exit with vehicle not in system

**Input:**
```
2. Exit Vehicle
2. License Plate
License Plate: NOTHERE
```

**Output:**
```
❌ Error: No vehicle found with license plate: NOTHERE
```

---

### Error 5: Empty License Plate

**Scenario:** Try to park without entering license plate

**Input:**
```
1. Park Vehicle
2. Car
License Plate: [press Enter]
```

**Output:**
```
❌ License plate cannot be empty.
```

---

## 💰 Fee Calculation Examples

### Example 1: Grace Period (Free)
- **Vehicle Type:** Motorcycle
- **Duration:** 10 minutes
- **Fee:** $0.00 (within 15-minute grace period)

### Example 2: Exactly 1 Hour
- **Vehicle Type:** Car
- **Duration:** 60 minutes
- **Fee:** $10.00 (1 hour × $10/hour)

### Example 3: Just Over 1 Hour
- **Vehicle Type:** Car
- **Duration:** 61 minutes
- **Fee:** $20.00 (rounded up to 2 hours × $10/hour)

### Example 4: Half Day Parking
- **Vehicle Type:** Motorcycle
- **Duration:** 5 hours 30 minutes
- **Fee:** $30.00 (rounded up to 6 hours × $5/hour)

### Example 5: Bus Long Stay
- **Vehicle Type:** Bus
- **Duration:** 8 hours 15 minutes
- **Fee:** $180.00 (rounded up to 9 hours × $20/hour)

---

## 🎯 Test Scenarios

### Scenario 1: Full Workflow Test

**Steps:**
1. Start the system
2. Park 3 motorcycles
3. Park 2 cars
4. Park 1 bus
5. View availability (should show 6 vehicles parked)
6. Exit 1 motorcycle
7. Exit 1 car
8. View availability (should show 4 vehicles parked)
9. Check total revenue

**Expected Results:**
- ✅ All vehicles park successfully
- ✅ Tickets are issued with unique IDs
- ✅ Availability updates in real-time
- ✅ Fees calculated correctly
- ✅ Revenue tracked accurately

---

### Scenario 2: Concurrent Operations Test

**Steps:**
1. Simulate multiple vehicles arriving together
2. Park them one after another quickly
3. Verify no duplicate spot assignments
4. Verify all tickets have unique IDs

**Expected Results:**
- ✅ Thread-safe spot allocation
- ✅ No race conditions
- ✅ Sequential ticket IDs
- ✅ Correct availability counts

---

### Scenario 3: Spot Allocation Strategy Test

**Steps:**
1. Park a motorcycle
2. Note the spot (should be F1-S001 - Floor 1, Small spot)
3. Park a car
4. Note the spot (should be F1-M001 - Floor 1, Medium spot)
5. Park a bus
6. Note the spot (should be F1-L001 - Floor 1, Large spot)

**Expected Results:**
- ✅ Lower floors filled first
- ✅ Best-fit sizing (smallest suitable spot)
- ✅ Motorcycles get small spots when available
- ✅ Cars don't take bus spots unless necessary

---

## 📊 Sample Session Transcript

```
╔════════════════════════════════════════════════════════╗
║                                                        ║
║        SMART PARKING LOT MANAGEMENT SYSTEM             ║
║                                                        ║
║        Welcome to Downtown Parking Center              ║
║                                                        ║
╚════════════════════════════════════════════════════════╝

┌────────────────────────────────────────────────────────┐
│                    MAIN MENU                           │
├────────────────────────────────────────────────────────┤
│  1. Park Vehicle                                       │
│  2. Exit Vehicle                                       │
│  3. View Availability                                  │
│  4. View Parking Rates                                 │
│  5. Exit System                                        │
└────────────────────────────────────────────────────────┘
Enter your choice (1-5): 1

┌────── PARK VEHICLE ──────┐
Select vehicle type:
  1. Motorcycle
  2. Car
  3. Bus
Enter choice (1-3): 2
Enter license plate number: TEST123

✓ Vehicle parked successfully!

╔════════════════════════════════════════╗
║         PARKING TICKET                 ║
╠════════════════════════════════════════╣
║ Ticket ID    : TKT-000001              ║
║ Vehicle      : Car                     ║
║ License Plate: TEST123                 ║
║ Spot         : F1-M001                 ║
║ Floor        : 1                       ║
║ Entry Time   : 2026-03-01 15:30:00    ║
╚════════════════════════════════════════╝

✓ Car [TEST123] parked at F1-M001 (Floor 1)

Enter your choice (1-5): 3

╔════════════════════════════════════════════════════════╗
║  Downtown Parking Center - Availability                ║
╠════════════════════════════════════════════════════════╣
║  Floor 1:                                              ║
║    Small  (Motorcycle):  8/ 8 available                ║
║    Medium (Car):         7/ 8 available                ║
║    Large  (Bus):         4/ 4 available                ║
║  Floor 2:                                              ║
║    Small  (Motorcycle):  8/ 8 available                ║
║    Medium (Car):         8/ 8 available                ║
║    Large  (Bus):         4/ 4 available                ║
║  Floor 3:                                              ║
║    Small  (Motorcycle):  8/ 8 available                ║
║    Medium (Car):         8/ 8 available                ║
║    Large  (Bus):         4/ 4 available                ║
╠════════════════════════════════════════════════════════╣
║  Total Vehicles Parked: 1                              ║
║  Total Transactions:    0                              ║
║  Total Revenue:         $0.00                          ║
╚════════════════════════════════════════════════════════╝

Enter your choice (1-5): 5

╔════════════════════════════════════════════════════════╗
║                                                        ║
║         Thank you for using our parking system!        ║
║                   Drive safely!                        ║
║                                                        ║
╚════════════════════════════════════════════════════════╝
```

---

## 🔧 Troubleshooting

### Issue: Compilation Errors

**Solution:**
```powershell
# Make sure you're in the src directory
cd "C:\git\Smart Parking Lot System\src"

# Compile all files explicitly
javac -d . Main.java
javac -d . model/*.java
javac -d . service/*.java
javac -d . strategy/*.java
javac -d . observer/*.java
javac -d . factory/*.java
javac -d . ui/*.java
```

### Issue: ClassNotFoundException

**Solution:**
```powershell
# Run from src directory
cd "C:\git\Smart Parking Lot System\src"
java Main
```

### Issue: Can't Park Vehicle

**Possible Causes:**
1. ✓ Vehicle already parked (check license plate)
2. ✓ No available spots (check availability)
3. ✓ Invalid vehicle type selected

---

## 📞 Support

For issues or questions:
1. Check error messages carefully
2. Refer to DESIGN_DOCUMENTATION.md for architecture details
3. Review README.md for project overview

---

**Happy Parking! 🚗🏍️🚌**

