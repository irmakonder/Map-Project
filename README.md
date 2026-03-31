# 🗺️ SE115 Maps System

A Java-based shortest path finder that reads city and route data from a file and calculates the fastest route between two cities using **Dijkstra's Algorithm**.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [How It Works](#how-it-works)
- [Input File Format](#input-file-format)
- [Output](#output)
- [How to Run](#how-to-run)
- [Example](#example)

---

## 📌 Overview

SE115 Maps System is a console-based Java application that:
- Reads a map (cities + routes) from a text file
- Builds an adjacency matrix to represent the road network
- Finds the **fastest (shortest time) route** between a start and end city
- Writes the result to an output file

---

## ✨ Features

- Adjacency matrix representation of city connections
- Dijkstra's algorithm for shortest path calculation
- File-based input/output
- Robust error handling for malformed input files
- Clean path reconstruction and display

---

## 🗂️ Project Structure

```
SE115-Maps-System/
│
├── City.java          # Represents a single city
├── CountryMap.java    # Holds a collection of City objects
├── WayFinder.java     # Core logic: adjacency matrix + Dijkstra's algorithm
└── Main.java          # Entry point: file I/O and orchestration
```

### Class Descriptions

| Class | Responsibility |
|-------|---------------|
| `City` | Simple model class storing a city name |
| `CountryMap` | Container for City objects with a fixed-size array |
| `WayFinder` | Builds the graph and computes the shortest path |
| `Main` | Reads the input file, drives the program, writes results |

---

## ⚙️ How It Works

1. **Input is read** from a user-specified file path.
2. **Cities** are stored in a `String[]` array inside `WayFinder`.
3. **Routes** are stored in a 2D `int[][]` adjacency matrix (bidirectional, weighted by travel time).
4. **Dijkstra's algorithm** runs from the start city to find the minimum travel time to all other cities.
5. A **path is reconstructed** by tracing back through a `previous[]` array.
6. The result is **written** to `irmak_output.txt` (or `irmak_outputerror.txt` on error).

---

## 📄 Input File Format

The input file must follow this exact structure:

```
<number of cities>
<city1> <city2> <city3> ...
<number of routes>
<cityA> <cityB> <travelTime>
...
<startCity> <endCity>
```

### Rules
- City names are **case-sensitive** and must be separated by spaces.
- Travel time must be a **positive integer** (in minutes).
- Routes are **bidirectional** (undirected graph).
- Start and end cities must match names listed on line 2.

---

## 📤 Output

Results are written to a file in the same directory:

| Scenario | Output File | Content |
|----------|-------------|---------|
| Route found | `irmak_output.txt` | `fastest Way: A -> B -> C` and `Total Time: X min` |
| No route exists | `irmak_output.txt` | `No route found.` |
| Invalid city name | `irmak_output.txt` | `Invalid city names.` |
| File/IO error | `irmak_outputerror.txt` | Error description |

---

## ▶️ How to Run

### 1. Compile

```bash
javac City.java CountryMap.java WayFinder.java Main.java
```

### 2. Run

```bash
java Main
```

### 3. Follow the prompt

```
welcome to SE115 Maps System
enter the input file's path: input.txt
```

---

## 💡 Example

**`input.txt`:**
```
4
Istanbul Ankara Izmir Bursa
5
Istanbul Ankara 6
Istanbul Bursa 3
Bursa Izmir 4
Bursa Ankara 2
Izmir Ankara 5
Istanbul Izmir
```

**`irmak_output.txt`:**
```
fastest Way: Istanbul -> Bursa -> Izmir
Total Time: 7 min
```

---

## 🔧 Notes

- The maximum number of cities is set at initialization — the array is fixed-size.
- `WayFinder.getInfinity()` returns `999999` to represent "no direct connection."
- `CountryMap` is defined in the project for OOP structure but the core routing logic uses `WayFinder` directly.

---

## 👩‍💻 Author

Developed as part of the **SE115** course project.
