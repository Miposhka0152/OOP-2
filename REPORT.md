# OOP Assignment 2 — Vehicle Management System

**Student barcode:** 261485
**Repository:** [Miposhka0152/OOP-2](https://github.com/Miposhka0152/OOP-2)
**Language:** Java
**Run entry point:** `Main`

## 1. Objective

This program models cars, motorcycles, trucks, drivers, and engines. It demonstrates abstraction, inheritance, polymorphism, composition, aggregation, encapsulation, and safe handling of absent references.

## 2. Design overview

`Vehicle` is an abstract base class. `Car`, `Motorcycle`, and `Truck` extend it and implement its three abstract operations. Every vehicle creates and owns its own `Engine`. A `Driver` is created independently and can be assigned to more than one vehicle, so the driver relationship is shared.

### UML class diagram

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        #String brand
        #int year
        -Engine engine
        -Driver driver
        #Vehicle(String brand, int year)
        #Engine getEngine()
        +void setDriver(Driver driver)
        +Driver getDriver()
        +void displayDriverInfo()
        +abstract void startEngine()
        +abstract void stopEngine()
        +abstract void displayInfo()
    }
    class Car {
        -int doors
        -String fuelType
        +Car(String brand, int year, int doors, String fuelType)
        +void startEngine()
        +void stopEngine()
        +void displayInfo()
    }
    class Motorcycle {
        -boolean hasSidecar
        +Motorcycle(String brand, int year, boolean hasSidecar)
        +void startEngine()
        +void stopEngine()
        +void displayInfo()
    }
    class Truck {
        -double capacity
        -int numAxles
        +Truck(String brand, int year, double capacity, int numAxles)
        +void startEngine()
        +void stopEngine()
        +void displayInfo()
    }
    class Driver {
        -String name
        -String licenseNumber
        +Driver(String name, String licenseNumber)
        +void displayDriverInfo()
        +String getName()
        +String getLicenseNumber()
    }
    class Engine {
        -boolean running
        ~void start(String vehicleName)
        ~void stop(String vehicleName)
    }
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle *-- Engine : owns one
    Vehicle o-- Driver : may share
```

UML visibility symbols are `+` public, `-` private, `#` protected, and `~` package-private (default access). The `Engine` class is deliberately package-private, and its operations are package-private too.

## 3. How the requirements are met

| Requirement | Implementation |
| --- | --- |
| Abstraction | `Vehicle` is abstract and declares `startEngine`, `stopEngine`, and `displayInfo`. |
| Inheritance | Each concrete vehicle class extends `Vehicle` and calls `super(brand, year)` first in its constructor. |
| Polymorphism | A `Vehicle[]` stores instances of all three subclasses. Calls in the loop dispatch to each subclass's overridden methods. |
| Composition | `Vehicle` constructs its own private `Engine` and does not accept an external engine. The engine belongs to that vehicle. |
| Aggregation | `Driver` objects are created independently. One `Driver` instance is assigned to both the car and truck. |
| Encapsulation and access | Driver and subtype-specific data are private, common vehicle data is protected, and Engine uses package-private access. |
| Null safety | `displayDriverInfo` checks a missing driver before dereferencing it. The main loop also skips a null array entry safely. Constructors reject invalid or empty required data. |

## 4. Class-by-class explanation

### `Engine.java`

`Engine` represents the composed engine. Its `running` state is private. Package-private `start` and `stop` methods change that state and print a clear message. Repeated calls report the current state instead of producing an invalid transition. The class is package-private because only classes in this application package need it.

### `Vehicle.java`

`Vehicle` holds protected `brand` and `year`, which subclasses use when displaying their details. Its private `engine` is created inside the constructor, demonstrating composition. The private `driver` can be set through `setDriver`. `displayDriverInfo` checks for `null` before calling the driver. Three abstract methods require each subtype to provide its own engine and display behavior.

### `Driver.java`

`Driver` stores a name and license number as private final fields. Its constructor validates both values. `displayDriverInfo` prints them, and getters provide controlled read access. A Driver has no dependency on a Vehicle, so it can exist on its own and can be shared.

### `Car.java`

`Car` adds a positive number of doors and a non-empty fuel type. It calls `super(brand, year)` before initializing its own fields. Its overrides use the engine owned by `Vehicle` and print car-specific information.

### `Motorcycle.java`

`Motorcycle` adds the `hasSidecar` boolean. Its three overrides give it motorcycle-specific start, stop, and display behavior.

### `Truck.java`

`Truck` adds cargo capacity and axle count. The constructor requires a positive finite capacity and a positive axle count. Its overridden methods operate on the truck's own engine and display truck-specific data.

### `Main.java`

`main` creates two drivers and three different vehicles. The Ayan Driver is shared by the car and truck, while Dana is assigned to the motorcycle. All vehicles are put into one `Vehicle[]`. The enhanced `for` loop checks for a null element, then calls the common methods. Java selects the matching subclass implementation at runtime. A blank line separates each vehicle's output.

## 5. Build and run

From the repository root, compile and run with a JDK:

```text
javac -d out src/Engine.java src/Vehicle.java src/Driver.java src/Car.java src/Motorcycle.java src/Truck.java src/Main.java
java -cp out Main
```

The program compiled with Java 21 using `javac -Xlint:all` and ran successfully.

## 6. Verified console output

![Rendered console output from the successful run](output.png)

The image is a rendered view of the verified program output.

```text
Car Toyota engine started.
Car | brand=Toyota, year=2022, doors=4, fuel=Hybrid
Driver: Ayan (license 261485)
Car Toyota engine stopped.

Motorcycle Honda engine started.
Motorcycle | brand=Honda, year=2021, sidecar=no
Driver: Dana (license D-2048)
Motorcycle Honda engine stopped.

Truck Volvo engine started.
Truck | brand=Volvo, year=2020, capacity=18.5 tonnes, axles=3
Driver: Ayan (license 261485)
Truck Volvo engine stopped.
```

## 7. AI use

OpenAI Codex assisted with drafting and checking the Java implementation, the UML diagram, and this report. The student should review the code and be ready to explain each class and relationship.
