# Neighborhood Sports Preferences Simulation

A Java-based simulation that models how households in a neighborhood adopt, change, or lose interest in various sports over time. Each household occupies a cell in a square grid and holds a sports preference (Baseball, Basketball, Football, Rugby, Soccer, Everything, or Nothing). The simulation evolves month by month — each household surveys its 3x3 neighborhood and applies rule-based logic to determine its preference for the next month, creating an emergent pattern of shifting community interests.

---

## Features

- **Grid-based neighborhood model** with configurable grid size (NxN)
- **7 household types** — Baseball, Basketball, Football, Rugby, Soccer, Everything, and Nothing — each with unique transition rules
- **Interest level tracking** (0-5) for sport-specific households that influences state transitions
- **Two initialization modes**: random generation or file-based input
- **Interactive CLI menu** for running multiple simulations in sequence
- **Month-by-month evolution** with printable grid output at each step
- **File I/O support** — read grid configurations from text files and write results to output files
- **JUnit 5 test suite** covering household behavior, grid operations, and simulation logic

---

## Tech Stack

| Component       | Technology         |
|-----------------|--------------------|
| Language        | Java 21            |
| Build Tool      | Apache Maven       |
| Testing         | JUnit 5 (Jupiter)  |
| Paradigm        | OOP / Inheritance  |

---

## Project Architecture

```
                    +----------------+
                    |    Sports      |  (Enum: 7 sport types)
                    +-------+--------+
                            |
                    +-------v--------+
                    |   Household    |  (Abstract base class)
                    |   - survey()   |
                    |   - next()     |
                    +---+--------+---+
                        |        |
          +-------------v--+  +--v--------------+
          |SportsHouseholds|  |   Everything    |
          |(+interestLevel)|  |   Nothing       |
          +--+--+--+--+---+  +-----------------+
             |  |  |  |
        Baseball Basketball Football Rugby Soccer
                            |
                    +-------v--------+
                    |NeighborhoodGrid|  (Grid storage, init, I/O)
                    +-------+--------+
                            |
                    +-------v--------+
                    |  Neighborhood  |  (Simulation loop + CLI)
                    +----------------+
```

### Workflow

1. **Initialize** — Create an NxN grid either randomly or from a text file
2. **Survey** — Each household counts sport preferences in its 3x3 neighborhood
3. **Transition** — Based on neighbor counts and its own interest level, each household determines its next state using type-specific rules
4. **Update** — A new grid is produced for the next month
5. **Repeat** — Steps 2-4 repeat for the specified number of months

---

## Repository Structure

```
├── pom.xml                          # Maven build configuration (Java 21, JUnit 5)
├── 8x8.txt                         # Sample 8x8 input grid file
├── LICENSE                          # MIT License
├── src/
│   ├── main/java/edu/iastate/cs2280/hw1/
│   │   ├── Sports.java             # Enum defining 7 sport types
│   │   ├── Household.java          # Abstract base: survey(), count(), next()
│   │   ├── InterestLevel.java      # Interface for interest level tracking
│   │   ├── SportsHouseholds.java   # Abstract class for sport-specific households
│   │   ├── Baseball.java           # Baseball household transition rules
│   │   ├── Basketball.java         # Basketball household transition rules
│   │   ├── Football.java           # Football household transition rules (season-aware)
│   │   ├── Rugby.java              # Rugby household transition rules
│   │   ├── Soccer.java             # Soccer household transition rules
│   │   ├── Everything.java         # All sports household transitions
│   │   ├── Nothing.java            # No interest household transitions
│   │   ├── NeighborhoodGrid.java   # Grid management, file I/O, random init
│   │   ├── Neighborhood.java       # Simulation loop and interactive CLI
│   │   └── Runner.java             # Quick-start runner (random 8x8 grid)
│   └── test/java/edu/iastate/cs2280/hw1/
│       ├── BaseballTest.java        # Tests for Baseball household
│       ├── BasketballTest.java      # Tests for Basketball household
│       ├── FootballTest.java        # Tests for Football household
│       ├── RugbyTest.java           # Tests for Rugby household
│       ├── SoccerTest.java          # Tests for Soccer household
│       ├── EverythingTest.java      # Tests for Everything household
│       ├── NothingTest.java         # Tests for Nothing household
│       ├── NeighborhoodGridTest.java# Tests for grid operations and file I/O
│       └── NeighborhoodTest.java    # Tests for simulation update logic
└── target/                          # Maven build output (not tracked)
```

---

## Installation & Setup

### Prerequisites
- **Java 21** (or later)
- **Apache Maven 3.8+**

### Steps

```bash
# Clone the repository
git clone https://github.com/Vignan2659/Neighborhood-Sports-Preferences-Simulation.git
cd Neighborhood-Sports-Preferences-Simulation

# Build the project
mvn clean compile

# Run tests
mvn test
```

---

## How to Run

### Option 1: Interactive Simulation (CLI Menu)

```bash
mvn package -q
java -cp target/HW1-1.0-SNAPSHOT.jar edu.iastate.cs2280.hw1.Neighborhood
```

The menu offers three choices:
- **1** — Generate a random grid (specify size and number of months)
- **2** — Load a grid from file (e.g., `8x8.txt`) and run for N months
- **3** — Exit

### Option 2: Quick Runner

```bash
java -cp target/HW1-1.0-SNAPSHOT.jar edu.iastate.cs2280.hw1.Runner
```

Generates a random 8x8 grid, prints it, and writes it to `out.txt`.

---

## Sample Input & Output

### Input File (`8x8.txt`)

```
A0  B4  B0  B3  F0  B2  A4  N
B4  B4  B0  B4  B0  B4  B3  N
E   A2  A0  B3  B0  B0  E   E
E   N   A0  A4  A2  B3  B3  B3
B2  A5  A5  N   N   A5  R2  B3
E   F1  F5  A4  A5  A4  F3  R4
F2  F3  N   B3  R3  A4  R5  F3
E   N   B3  A0  R2  R4  R3  R4
```

### Sample Grid Output (after simulation)

Each cell is displayed as a 3-character token — a letter code for the sport type followed by the interest level (or spaces for Everything/Nothing):

```
A1 B5 E  B4 F1 B3 N  N
B5 B5 E  B5 E  B5 B4 N
E  A3 A1 B4 E  E  E  E
...
```

*(Actual output depends on the transition rules applied each month.)*

---

## Transition Rules Overview

| Household | Key Rules |
|-----------|-----------|
| **Baseball** | Switches to Soccer if >3 soccer neighbors; to Rugby if <2 baseball neighbors; interest caps at 5 → Nothing |
| **Basketball** | Switches to Football if >5 football neighbors; to Soccer if >=2 soccer; to Everything if <2 basketball |
| **Football** | Season-aware (spring boost in months 4-6); switches to Everything if team sports >7; interest caps at 5 → Nothing |
| **Rugby** | Switches to Soccer if football+soccer >=8; to Baseball if baseball >2x basketball; interest caps at 5 → Nothing |
| **Soccer** | Switches to Everything if football+basketball >= soccer; to Nothing if no Everything neighbors |
| **Everything** | Converts to Soccer, Football, Basketball, or Rugby based on neighbor majority |
| **Nothing** | Gradually adopts the most popular neighboring sport if thresholds are met |

---

## Contributors

- **Vignan Karthikeya** — Development and implementation

---

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.
