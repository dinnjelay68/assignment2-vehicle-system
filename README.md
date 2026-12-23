# Vehicle Management System (Assignment 2)

A Java console application implementing a Vehicle Management System to demonstrate core **Object-Oriented Programming (OOP)** principles: **inheritance**, **polymorphism**, **encapsulation**, and **association/aggregation** between vehicles and drivers.

## Project Structure
```text
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java       # Base class for all vehicles
│   ├── Car.java           # Subclass of Vehicle (adds doors)
│   ├── Motorcycle.java    # Subclass of Vehicle (adds hasSidecar)
│   ├── Truck.java         # Subclass of Vehicle (adds payloadCapacityTons)
│   ├── Driver.java        # Represents a driver (name, licenseNumber)
│   └── Main.java          # Entry point: creates objects, assigns drivers, runs fleet loop
├── screenshots/
│   └── run.png            # Console execution output
└── README.md
```

## Class Overview & OOP Concepts
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend the base `Vehicle` class, reusing shared attributes (`brand`, `model`, `year`) and methods.
- **Polymorphism:** All vehicles are stored in a unified `Vehicle[] fleet` array. Iterating over the array calls `displayInfo()`, `startEngine()`, and `stopEngine()`, executing each subclass's overridden behavior at runtime.
- **Association / Aggregation:** `Driver` objects are created independently and linked to vehicles via `setDriver(Driver driver)` (e.g., `car` and `motorcycle` share `driver1`, `truck` uses `driver2`).

## Demo Scenario in `Main.java`
1. Creates two drivers:
   - `Aruzhan` (`KZ-10492`)
   - `Daniyar` (`KZ-88321`)
2. Creates three vehicles:
   - `Car`: 2023 Toyota Camry (`doors: 4`)
   - `Motorcycle`: 2022 Yamaha MT-07 (`hasSidecar: false`)
   - `Truck`: 2024 Volvo FH16 (`payloadCapacityTons: 25.0`)
3. Assigns drivers to `car` and `truck`, iterates through `Vehicle[] fleet` calling `displayInfo()`, `startEngine()`, and `stopEngine()`.
4. Reassigns `driver1` (`Aruzhan`) to `motorcycle` and calls `motorcycle.displayInfo()`.

## How to Run
### IntelliJ IDEA
1. Open the `assignment2-vehicle-system` project in IntelliJ IDEA.
2. Open `src/Main.java`.
3. Click the green **Run** button next to `main(String[] args)`.

### Terminal
```bash
javac -d out src/*.java
java -cp out Main
```

## Execution Output
Console output confirms clean execution (`Process finished with exit code 0`):

![Run output](assignment2-vehicle-system/screenshots/Screenshot%202026-12-23%20at%2019.42.35.png)
