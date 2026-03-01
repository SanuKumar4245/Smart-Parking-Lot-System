# System Architecture Diagram

## Smart Parking Lot System - Visual Architecture

---

## 🏗️ High-Level Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                         USER LAYER                              │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │         ParkingLotConsoleUI (Interactive Menu)            │  │
│  │  • Park Vehicle  • Exit Vehicle  • View Availability      │  │
│  └────────────────────────┬──────────────────────────────────┘  │
└────────────────────────────┼────────────────────────────────────┘
                             │
                             ▼
┌─────────────────────────────────────────────────────────────────┐
│                      SERVICE LAYER                              │
│  ┌───────────────────────────────────────────────────────────┐  │
│  │              ParkingLot (Singleton)                       │  │
│  │  • parkVehicle()                                          │  │
│  │  • exitVehicle()                                          │  │
│  │  • getAvailability()                                      │  │
│  │  • Uses: ReadWriteLock for thread safety                 │  │
│  └────────┬─────────────┬─────────────┬──────────────┬───────┘  │
│           │             │             │              │           │
│  ┌────────▼────────┐ ┌──▼──────────┐ │              │           │
│  │ TicketManager   │ │ Transaction │ │              │           │
│  │ • generate()    │ │ Repository  │ │              │           │
│  │ • retrieve()    │ │ • save()    │ │              │           │
│  │ ConcurrentMap   │ │ • revenue() │ │              │           │
│  └─────────────────┘ └─────────────┘ │              │           │
└────────────────────────────────────────┼──────────────┼───────────┘
                                        │              │
                 ┌──────────────────────┼──────────────┼────────┐
                 │                      │              │        │
                 ▼                      ▼              ▼        ▼
┌────────────────────────┐  ┌─────────────────┐  ┌─────────┐  ┌──────────┐
│   STRATEGY LAYER       │  │  OBSERVER       │  │ FACTORY │  │  DOMAIN  │
│                        │  │  LAYER          │  │ LAYER   │  │  LAYER   │
│ ┌────────────────────┐ │  │                 │  │         │  │          │
│ │ FeeCalculation     │ │  │ ┌─────────────┐ │  │ ┌─────┐ │  │ ┌──────┐ │
│ │ Strategy           │ │  │ │ Parking     │ │  │ │Veh. │ │  │ │Floor │ │
│ │   ↑                │ │  │ │ Event       │ │  │ │Fact.│ │  │ │      │ │
│ │   │                │ │  │ │ Listener    │ │  │ └─────┘ │  │ ├──────┤ │
│ │   └───────────┐    │ │  │ │   ↑         │ │  │         │  │ │Spot  │ │
│ │ HourlyFee     │    │ │  │ │   │         │ │  │         │  │ │      │ │
│ │ Strategy      │    │ │  │ │   └───────┐ │ │  │         │  │ ├──────┤ │
│ └───────────────┘    │ │  │ │ Display   │ │  │         │  │ │Ticket│ │
│                      │ │  │ │ Listener  │ │  │         │  │ │      │ │
│ ┌────────────────────┐ │  │ └───────────┘ │  │         │  │ ├──────┤ │
│ │ SpotAllocation     │ │  │               │  │         │  │ │Trans.│ │
│ │ Strategy           │ │  │               │  │         │  │ │      │ │
│ │   ↑                │ │  │               │  │         │  │ ├──────┤ │
│ │   │                │ │  │               │  │         │  │ │Veh.  │ │
│ │   └───────────┐    │ │  │               │  │         │  │ │Types │ │
│ │ NearestFirst  │    │ │  │               │  │         │  │ └──────┘ │
│ │ Strategy      │    │ │  │               │  │         │  │          │
│ └───────────────┘    │ │  └───────────────┘  └─────────┘  └──────────┘
└────────────────────────┘
```

---

## 🔄 Operational Flow Diagrams

### Park Vehicle Flow

```
User Input
    │
    ├─→ Select Vehicle Type (1=Motorcycle, 2=Car, 3=Bus)
    │
    └─→ Enter License Plate
         │
         ▼
    VehicleFactory
         │
         ├─→ createVehicle(type, licensePlate)
         │
         └─→ Return: Vehicle Object
              │
              ▼
    ParkingLot.parkVehicle(vehicle)
         │
         ├─→ [WriteLock Acquired]
         │
         ├─→ Check if already parked → ❌ Error if exists
         │
         ├─→ findAvailableSpot(vehicle)
         │    │
         │    ├─→ Collect available spots from all floors
         │    │
         │    └─→ SpotAllocationStrategy.findSpot()
         │         │
         │         ├─→ Filter: spot.canFit(vehicle)
         │         │
         │         ├─→ Sort: floor → size → id
         │         │
         │         └─→ Return: Best spot or null
         │
         ├─→ spot.assignVehicle(vehicle) [Synchronized]
         │    │
         │    ├─→ Set: currentVehicle = vehicle
         │    │
         │    └─→ Set: isAvailable = false
         │
         ├─→ TicketManager.generateTicket()
         │    │
         │    ├─→ Generate: TKT-XXXXXX (AtomicLong)
         │    │
         │    ├─→ Capture: entry timestamp
         │    │
         │    └─→ Store in ConcurrentHashMap
         │
         ├─→ notifyObservers(vehicle, spot)
         │    │
         │    └─→ AvailabilityDisplayListener.onVehicleParked()
         │
         ├─→ [WriteLock Released]
         │
         └─→ Return: Ticket
              │
              ▼
    Display Formatted Ticket
         │
         └─→ Show: ID, Vehicle, Spot, Floor, Entry Time
```

---

### Exit Vehicle Flow

```
User Input
    │
    ├─→ Select Exit Method (1=Ticket ID, 2=License Plate)
    │
    └─→ Enter Identifier
         │
         ▼
    ParkingLot.exitVehicle(ticketId/licensePlate)
         │
         ├─→ [WriteLock Acquired]
         │
         ├─→ TicketManager.getTicket(id)
         │    │
         │    └─→ Return: Ticket or null → ❌ Error if null
         │
         ├─→ Capture: exit timestamp
         │
         ├─→ Calculate: duration = exitTime - entryTime
         │
         ├─→ FeeCalculationStrategy.calculateFee()
         │    │
         │    ├─→ Check: duration ≤ 15 min? → $0.00
         │    │
         │    ├─→ Round: up to nearest hour
         │    │
         │    ├─→ Get: hourly rate for vehicle type
         │    │
         │    └─→ Return: hours × rate
         │
         ├─→ spot.removeVehicle() [Synchronized]
         │    │
         │    ├─→ Set: currentVehicle = null
         │    │
         │    └─→ Set: isAvailable = true
         │
         ├─→ TransactionRepository.saveTransaction()
         │    │
         │    ├─→ Generate: TXN-XXXXXX (AtomicLong)
         │    │
         │    └─→ Store in ConcurrentHashMap
         │
         ├─→ TicketManager.removeTicket(id)
         │
         ├─→ notifyObservers(vehicle, spot, fee)
         │    │
         │    └─→ AvailabilityDisplayListener.onVehicleExited()
         │
         ├─→ [WriteLock Released]
         │
         └─→ Return: Transaction
              │
              ▼
    Display Receipt
         │
         └─→ Show: ID, Vehicle, Times, Duration, Fee
```

---

## 🧵 Thread-Safety Architecture

```
┌─────────────────────────────────────────────────────────┐
│              CONCURRENT ACCESS CONTROL                  │
├─────────────────────────────────────────────────────────┤
│                                                         │
│  Level 1: ParkingLot (ReadWriteLock)                   │
│  ┌───────────────────────────────────────────────────┐ │
│  │  Read Operations (Multiple Threads)               │ │
│  │  • getAvailability()                              │ │
│  │  • viewStats()                                    │ │
│  │  [Multiple threads can read simultaneously]       │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  ┌───────────────────────────────────────────────────┐ │
│  │  Write Operations (Exclusive Access)              │ │
│  │  • parkVehicle()                                  │ │
│  │  • exitVehicle()                                  │ │
│  │  [Only ONE thread can write at a time]            │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  Level 2: ParkingSpot (Synchronized Methods)           │
│  ┌───────────────────────────────────────────────────┐ │
│  │  synchronized assignVehicle(vehicle)              │ │
│  │    ↓                                              │ │
│  │    Check → Set → Return (ATOMIC)                  │ │
│  │                                                   │ │
│  │  synchronized removeVehicle()                     │ │
│  │    ↓                                              │ │
│  │    Get → Clear → Return (ATOMIC)                  │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  Level 3: Collections (ConcurrentHashMap)              │
│  ┌───────────────────────────────────────────────────┐ │
│  │  activeTickets <String, Ticket>                   │ │
│  │  transactions <String, Transaction>               │ │
│  │  [Lock-free concurrent access]                    │ │
│  └───────────────────────────────────────────────────┘ │
│                                                         │
│  Level 4: Counters (AtomicLong)                        │
│  ┌───────────────────────────────────────────────────┐ │
│  │  ticketCounter.getAndIncrement()                  │ │
│  │  transactionCounter.getAndIncrement()             │ │
│  │  [Atomic increment, no locks needed]              │ │
│  └───────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘
```

---

## 🎯 Design Pattern Implementation Map

```
┌────────────────────────────────────────────────────────────┐
│                    SINGLETON PATTERN                       │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  ParkingLot                                          │  │
│  │  • private static instance                          │  │
│  │  • private constructor                              │  │
│  │  • public static synchronized getInstance()         │  │
│  │                                                      │  │
│  │  Ensures: Only ONE parking lot instance exists      │  │
│  └──────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────┘

┌────────────────────────────────────────────────────────────┐
│                    FACTORY PATTERN                         │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  VehicleFactory                                      │  │
│  │  • createVehicle(type, licensePlate)                │  │
│  │                                                      │  │
│  │  Creates:                                            │  │
│  │  ├─→ Motorcycle (if type == MOTORCYCLE)             │  │
│  │  ├─→ Car (if type == CAR)                           │  │
│  │  └─→ Bus (if type == BUS)                           │  │
│  │                                                      │  │
│  │  Centralizes: Object creation logic                 │  │
│  └──────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────┘

┌────────────────────────────────────────────────────────────┐
│                    STRATEGY PATTERN                        │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Fee Calculation Strategy                           │  │
│  │  ┌────────────────────────────────────────────────┐ │  │
│  │  │ <<interface>> FeeCalculationStrategy          │ │  │
│  │  │ + calculateFee(type, duration): double        │ │  │
│  │  └────────────────┬───────────────────────────────┘ │  │
│  │                   │                                  │  │
│  │                   │ implements                       │  │
│  │                   ▼                                  │  │
│  │  ┌────────────────────────────────────────────────┐ │  │
│  │  │ HourlyFeeCalculationStrategy                  │ │  │
│  │  │ • Grace period: 15 min                        │ │  │
│  │  │ • Rates: Motorcycle=$5, Car=$10, Bus=$20      │ │  │
│  │  └────────────────────────────────────────────────┘ │  │
│  └──────────────────────────────────────────────────────┘  │
│                                                            │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Spot Allocation Strategy                           │  │
│  │  ┌────────────────────────────────────────────────┐ │  │
│  │  │ <<interface>> SpotAllocationStrategy          │ │  │
│  │  │ + findSpot(spots, vehicle): ParkingSpot       │ │  │
│  │  └────────────────┬───────────────────────────────┘ │  │
│  │                   │                                  │  │
│  │                   │ implements                       │  │
│  │                   ▼                                  │  │
│  │  ┌────────────────────────────────────────────────┐ │  │
│  │  │ NearestFirstStrategy                          │ │  │
│  │  │ • Priority: Lower floor → Best fit → ID      │ │  │
│  │  └────────────────────────────────────────────────┘ │  │
│  └──────────────────────────────────────────────────────┘  │
│                                                            │
│  Allows: Runtime algorithm selection                      │
└────────────────────────────────────────────────────────────┘

┌────────────────────────────────────────────────────────────┐
│                    OBSERVER PATTERN                        │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  Subject: ParkingLot                                │  │
│  │  • List<ParkingEventListener> listeners             │  │
│  │  • registerEventListener(listener)                  │  │
│  │  • notifyVehicleParked()                            │  │
│  │  • notifyVehicleExited()                            │  │
│  └──────────────────────┬───────────────────────────────┘  │
│                         │                                  │
│                         │ notifies                         │
│                         ▼                                  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  <<interface>> ParkingEventListener                 │  │
│  │  + onVehicleParked(vehicle, spot)                   │  │
│  │  + onVehicleExited(vehicle, spot, fee)              │  │
│  │  + onSpotAvailabilityChanged(spot, available)       │  │
│  └──────────────────────┬───────────────────────────────┘  │
│                         │                                  │
│                         │ implements                       │
│                         ▼                                  │
│  ┌──────────────────────────────────────────────────────┐  │
│  │  AvailabilityDisplayListener                        │  │
│  │  • Displays real-time updates to console           │  │
│  │  • Can be enabled/disabled                          │  │
│  └──────────────────────────────────────────────────────┘  │
│                                                            │
│  Enables: Real-time event notifications                   │
└────────────────────────────────────────────────────────────┘
```

---

## 📊 Data Model ER Diagram

```
┌─────────────────┐
│    Vehicle      │
├─────────────────┤
│ licensePlate PK │──┐
│ vehicleType     │  │
│ sizeRequirement │  │
└─────────────────┘  │
                     │
                     │ 0..1
                     │
                     │
┌─────────────────┐  │    ┌─────────────────┐
│     Floor       │  │    │  ParkingSpot    │
├─────────────────┤  │    ├─────────────────┤
│ floorNumber PK  │──┼───│ spotId PK       │
│ totalSpots      │  │  1 │ floorNumber FK  │
│ availableSpots  │  │    │ spotSize        │
└─────────────────┘  │    │ capacity        │
                     │    │ isAvailable     │
                     └───→│ currentVehicle FK
                          └────────┬────────┘
                                   │
                                   │ 1
                                   │
                                   │
                          ┌────────▼────────┐
                          │     Ticket      │
                          ├─────────────────┤
                          │ ticketId PK     │
                          │ vehicle FK      │
                          │ spot FK         │
                          │ entryTime       │
                          │ isActive        │
                          └────────┬────────┘
                                   │
                                   │ 1
                                   │
                                   │
                          ┌────────▼────────┐
                          │  Transaction    │
                          ├─────────────────┤
                          │ transactionId PK│
                          │ ticket FK       │
                          │ exitTime        │
                          │ duration        │
                          │ fee             │
                          └─────────────────┘

Relationships:
• Floor → ParkingSpot: One-to-Many
• Vehicle → ParkingSpot: Zero-or-One-to-One (current)
• ParkingSpot → Ticket: One-to-One (active)
• Ticket → Transaction: One-to-One
```

---

## 🎨 Layer Dependencies

```
┌─────────────────────────────────────────────────┐
│  UI Layer (Presentation)                        │
│  • ParkingLotConsoleUI                          │
└──────────────────┬──────────────────────────────┘
                   │ depends on
                   ▼
┌─────────────────────────────────────────────────┐
│  Service Layer (Business Logic)                 │
│  • ParkingLot (orchestrator)                    │
│  • TicketManager                                │
│  • TransactionRepository                        │
└──────────────────┬──────────────────────────────┘
                   │ depends on
                   ▼
┌──────────────┬──────────────┬──────────────┬────┐
│  Strategy    │  Observer    │  Factory     │etc │
│  Layer       │  Layer       │  Layer       │    │
└──────────────┴──────────────┴──────────────┴────┘
                   │ depends on
                   ▼
┌─────────────────────────────────────────────────┐
│  Domain Layer (Core Models)                     │
│  • Vehicle, ParkingSpot, Floor, Ticket, etc.    │
│  • NO EXTERNAL DEPENDENCIES                     │
└─────────────────────────────────────────────────┘

Dependency Rule: Inner layers don't depend on outer layers
```

---

This architecture ensures:
- ✅ Separation of concerns
- ✅ Loose coupling
- ✅ High cohesion
- ✅ Extensibility
- ✅ Maintainability
- ✅ Testability

