ityutik# Smart Parking Lot Management System

A comprehensive parking lot management system built with Java, demonstrating industry-standard design patterns, SOLID principles, and concurrent programming best practices.

## 🎯 Project Overview

This system efficiently manages a multi-floor parking lot with automatic vehicle entry/exit, smart spot allocation, dynamic fee calculation, and real-time availability tracking.

## ✨ Features

- **Automated Parking Spot Allocation**: Intelligently assigns spots based on vehicle size and availability
- **Multi-Vehicle Type Support**: Handles motorcycles, cars, and buses
- **Real-Time Availability Tracking**: Live updates of parking spot status
- **Dynamic Fee Calculation**: Time-based pricing with vehicle type differentiation
- **Thread-Safe Concurrent Operations**: Handles multiple vehicles entering/exiting simultaneously
- **Interactive Console UI**: User-friendly menu-driven interface
- **Comprehensive Transaction History**: Tracks all parking sessions and revenue

## 🏗️ Architecture & Design Patterns

### SOLID Principles Implementation

#### 1. **Single Responsibility Principle (SRP)**
- Each class has one clear responsibility:
  - `Vehicle`: Represents vehicle data
  - `ParkingSpot`: Manages spot state
  - `TicketManager`: Handles ticket operations
  - `TransactionRepository`: Manages transaction storage
  - `ParkingLot`: Orchestrates parking operations

#### 2. **Open/Closed Principle (OCP)**
- `Vehicle` is abstract base class, open for extension (Motorcycle, Car, Bus)
- `FeeCalculationStrategy` and `SpotAllocationStrategy` interfaces allow new algorithms without modifying existing code

#### 3. **Liskov Substitution Principle (LSP)**
- All vehicle subclasses (Motorcycle, Car, Bus) can substitute the base `Vehicle` class
- Strategy implementations can be swapped without affecting client code

#### 4. **Interface Segregation Principle (ISP)**
- Separate interfaces for different concerns:
  - `FeeCalculationStrategy`: Only fee calculation methods
  - `SpotAllocationStrategy`: Only spot allocation methods
  - `ParkingEventListener`: Only event notification methods

#### 5. **Dependency Inversion Principle (DIP)**
- `ParkingLot` depends on abstractions (Strategy interfaces), not concrete implementations
- Easy to inject different strategies at runtime

### Design Patterns

#### 1. **Singleton Pattern**
- **Implementation**: `ParkingLot` class
- **Purpose**: Ensures single parking lot instance throughout application
- **Benefits**: Centralized state management, controlled access

#### 2. **Factory Pattern**
- **Implementation**: `VehicleFactory` class
- **Purpose**: Encapsulates vehicle object creation
- **Benefits**: Centralized creation logic, easier to extend

#### 3. **Strategy Pattern**
- **Implementations**: 
  - `FeeCalculationStrategy` → `HourlyFeeCalculationStrategy`
  - `SpotAllocationStrategy` → `NearestFirstStrategy`
- **Purpose**: Allows runtime algorithm selection
- **Benefits**: Flexibility, extensibility, clean separation

#### 4. **Observer Pattern**
- **Implementation**: `ParkingEventListener` → `AvailabilityDisplayListener`
- **Purpose**: Real-time event notifications
- **Benefits**: Decoupled event handling, multiple listeners support

## 📦 Package Structure

```
src/
├── Main.java                          # Application entry point
├── model/                             # Domain models
│   ├── Vehicle.java                   # Abstract vehicle base class
│   ├── Motorcycle.java                # Motorcycle implementation
│   ├── Car.java                       # Car implementation
│   ├── Bus.java                       # Bus implementation
│   ├── VehicleType.java               # Vehicle type enum
│   ├── ParkingSpot.java               # Parking spot entity
│   ├── SpotSize.java                  # Spot size enum
│   ├── Floor.java                     # Floor management
│   ├── Ticket.java                    # Parking ticket
│   └── Transaction.java               # Transaction record
├── service/                           # Business logic layer
│   ├── ParkingLot.java                # Main parking lot service (Singleton)
│   ├── TicketManager.java             # Ticket management
│   └── TransactionRepository.java     # Transaction storage
├── strategy/                          # Strategy pattern implementations
│   ├── FeeCalculationStrategy.java    # Fee calculation interface
│   ├── HourlyFeeCalculationStrategy.java
│   ├── SpotAllocationStrategy.java    # Spot allocation interface
│   └── NearestFirstStrategy.java
├── observer/                          # Observer pattern implementations
│   ├── ParkingEventListener.java      # Event listener interface
│   └── AvailabilityDisplayListener.java
├── factory/                           # Factory pattern implementations
│   └── VehicleFactory.java            # Vehicle creation factory
└── ui/                                # User interface layer
    └── ParkingLotConsoleUI.java       # Console interface
```

## 🔄 System Flow

### Parking a Vehicle
1. User selects vehicle type and enters license plate
2. `VehicleFactory` creates appropriate vehicle object
3. `ParkingLot` finds available spot using `NearestFirstStrategy`
4. `ParkingSpot` is marked as occupied (thread-safe)
5. `TicketManager` generates unique ticket
6. `Observer` notifies listeners of parking event
7. Ticket is displayed to user

### Exiting a Vehicle
1. User provides ticket ID or license plate
2. `TicketManager` retrieves ticket
3. `FeeCalculationStrategy` calculates fee based on duration
4. `ParkingSpot` is freed (thread-safe)
5. `Transaction` is created and stored
6. `Observer` notifies listeners of exit event
7. Receipt is displayed to user

## 🔒 Concurrency Handling

### Thread-Safety Mechanisms

1. **ReadWriteLock** (`ParkingLot`)
   - Read lock for viewing availability
   - Write lock for parking/exiting operations
   - Allows multiple concurrent reads, exclusive writes

2. **Synchronized Methods** (`ParkingSpot`)
   - `assignVehicle()` and `removeVehicle()` are synchronized
   - Prevents race conditions on spot assignment

3. **Concurrent Collections**
   - `ConcurrentHashMap` in `TicketManager` and `TransactionRepository`
   - Thread-safe map operations

4. **Atomic Counters**
   - `AtomicLong` for ticket and transaction ID generation
   - Ensures unique, sequential IDs in concurrent environment

## 💰 Fee Calculation Logic

### Hourly Fee Structure
- **Motorcycle**: $5.00/hour
- **Car**: $10.00/hour
- **Bus**: $20.00/hour

### Additional Features
- **Grace Period**: First 15 minutes free
- **Rounding**: Duration rounded up to nearest hour
- **Real-time Calculation**: Fee calculated at exit time

## 🎯 Spot Allocation Algorithm

### Nearest-First Strategy
1. **Priority 1**: Lower floors first (faster access)
2. **Priority 2**: Best-fit sizing (smallest suitable spot)
3. **Priority 3**: Consistent spot ordering

### Spot Distribution (per floor)
- 40% Small spots (Motorcycles)
- 40% Medium spots (Cars)
- 20% Large spots (Buses)

### Size Compatibility
- Small spots: Motorcycles only
- Medium spots: Motorcycles, Cars
- Large spots: All vehicle types

## 🚀 How to Run

### Compilation
```bash
cd "C:\git\Smart Parking Lot System\src"
javac Main.java model/*.java service/*.java strategy/*.java observer/*.java factory/*.java ui/*.java
```

### Execution
```bash
java Main
```

### Using the System
1. **Park Vehicle**: Select vehicle type, enter license plate
2. **Exit Vehicle**: Use ticket ID or license plate to exit
3. **View Availability**: See real-time parking status
4. **View Rates**: Check current pricing structure

## 📊 Data Model

### Core Entities

**Vehicle**
- License Plate (Primary Key)
- Vehicle Type (Motorcycle/Car/Bus)
- Size Requirement

**ParkingSpot**
- Spot ID (Primary Key)
- Floor Number
- Spot Size (Small/Medium/Large)
- Availability Status
- Current Vehicle (nullable)

**Ticket**
- Ticket ID (Primary Key)
- Vehicle Reference
- Parking Spot Reference
- Entry Timestamp

**Transaction**
- Transaction ID (Primary Key)
- Ticket Reference
- Exit Timestamp
- Duration (calculated)
- Fee (calculated)

## 🧪 Testing Scenarios

### Basic Operations
✅ Park single vehicle  
✅ Exit single vehicle  
✅ View availability  
✅ Calculate fees correctly  

### Edge Cases
✅ Park duplicate vehicle (should reject)  
✅ Exit with invalid ticket (should reject)  
✅ Park when lot is full (should reject)  
✅ Grace period fee calculation (should be $0)  

### Concurrent Operations
✅ Multiple vehicles parking simultaneously  
✅ Simultaneous park and exit operations  
✅ Concurrent availability queries  

## 🎓 Learning Outcomes

This project demonstrates:
- ✅ Professional-grade software architecture
- ✅ Industry-standard design patterns
- ✅ SOLID principles in practice
- ✅ Thread-safe concurrent programming
- ✅ Clean code organization
- ✅ Comprehensive error handling
- ✅ User-friendly interface design

## 🔧 Extensibility

Easy to extend with:
- New vehicle types (add subclass of `Vehicle`)
- Different fee strategies (implement `FeeCalculationStrategy`)
- Alternative allocation algorithms (implement `SpotAllocationStrategy`)
- Additional event listeners (implement `ParkingEventListener`)
- Reserved parking spots
- VIP/Premium parking tiers
- Payment gateway integration
- Database persistence layer

## 📝 Configuration

Current configuration in `Main.java`:
```java
final String PARKING_LOT_NAME = "Downtown Parking Center";
final int NUMBER_OF_FLOORS = 3;
final int SPOTS_PER_FLOOR = 20;
```

Easily customizable for different parking lot sizes.

## 🏆 Best Practices Demonstrated

1. **Separation of Concerns**: Clear layer separation (model, service, UI)
2. **Encapsulation**: Private fields with controlled access
3. **Immutability**: Final fields where appropriate
4. **Defensive Coding**: Input validation and error handling
5. **Code Reusability**: Abstract classes and interfaces
6. **Documentation**: Comprehensive Javadoc comments
7. **Naming Conventions**: Self-documenting code
8. **DRY Principle**: No code duplication

## 👨‍💻 Author

Smart Parking Lot System v1.0

---

**Note**: This system is designed for educational purposes and demonstrates professional software engineering practices suitable for academic projects and portfolio showcases.

