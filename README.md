# 🎓 Student Grades Management System

A console-based Java application for managing student records and grades. It features a **custom generic `ArrayBag<T>` data structure** built from scratch, automatic grade categorization, live statistics, and a text-based grade distribution chart.

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk&logoColor=white)
![Type](https://img.shields.io/badge/Type-Console%20App-blue)
![Data Structures](https://img.shields.io/badge/Data%20Structures-ArrayBag-green)
![License](https://img.shields.io/github/license/talalAlleddawi/Student-Grades-Management-System)

---

## 📌 Table of Contents

- [Features](#-features)
- [Diagrams](#-diagrams)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Usage](#-usage)
- [Grade Categories](#-grade-categories)
- [Design Notes](#-design-notes)
- [Input Validation](#-input-validation)
- [Known Limitations](#-known-limitations)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [License](#-license)

---

## ✨ Features

- **Add students** with ID, name, and grade (0–100)
- **Display all students** in a formatted table
- **Search** for a student by ID
- **Remove** a student by ID
- **Statistics**: total students, average, highest, and lowest grade
- **Category breakdown**: number of students in each grade category
- **Grade distribution chart** rendered in the console
- **Grade lookup** using `ArrayBag` operations (`contains` / `frequencyOf`)
- **Clear all data** with a confirmation prompt
- **Duplicate ID protection** and robust input validation
- **Dynamic resizing**: internal arrays and the bag grow automatically (capacity doubles when full)
- Statistics, categories, and chart refresh automatically after every add, remove, or clear

---

## 📊 Diagrams

### Class diagram

```mermaid
classDiagram
    class Main {
        -StudentManager manager
        -Scanner in
        +main(String[] args)$ void
        -addStudent() void
        -displayAll() void
        -searchStudent() void
        -removeStudent() void
        -showStatistics() void
        -showCategories() void
        -showChart() void
        -checkGrade() void
        -clearAllData() void
    }

    class StudentManager {
        +String[] CATEGORY_NAMES$
        -String[] ids
        -String[] names
        -double[] grades
        -int count
        -int[][] categories
        -ArrayBag~Double~ gradeBag
        +addStudent(id, name, gradeText) String
        +removeStudent(id) boolean
        +indexOfId(id) int
        +clearAll() void
        +getAverage() double
        +getHighest() double
        +getLowest() double
        +getCategoryCount(i) int
        +containsGrade(g) boolean
        +frequencyOfGrade(g) int
    }

    class ArrayBag~T~ {
        -T[] items
        -int numberOfItems
        +add(item) boolean
        +remove(item) boolean
        +contains(item) boolean
        +frequencyOf(item) int
        +size() int
        +isEmpty() boolean
        -resize() void
    }

    Main --> StudentManager : uses
    StudentManager *-- ArrayBag : gradeBag (Double)
```

### Add-student flow

```mermaid
flowchart TD
    A([User chooses 1: Add student]) --> B[Enter ID, Name, Grade]
    B --> C{Any field empty?}
    C -- Yes --> E1[/Error: fill all fields/]
    C -- No --> D{Grade a valid number?}
    D -- No --> E2[/Error: invalid grade/]
    D -- Yes --> F{Grade between 0 and 100?}
    F -- No --> E3[/Error: out of range/]
    F -- Yes --> G{ID already exists?}
    G -- Yes --> E4[/Error: duplicate ID/]
    G -- No --> H[Store in arrays and add grade to ArrayBag]
    H --> I[Recalculate categories]
    I --> J[Show statistics, categories, and chart]
```

---

## 📂 Project Structure

```
.
└── app/
    ├── ArrayBag.java         # Generic bag (multiset) backed by a resizable array
    ├── StudentManager.java   # Business logic: students, stats, categories
    └── Main.java             # Console UI: menu and user interaction
```

| Class | Responsibility |
|-------|----------------|
| `ArrayBag<T>` | Generic collection that allows duplicates. Supports `add`, `remove`, `contains`, `frequencyOf`, `size`, `isEmpty`, and doubles its capacity when full (default capacity 25). |
| `StudentManager` | Stores IDs, names, and grades in parallel arrays (initial capacity 10, doubling when full); validates input; computes average / highest / lowest; maintains per-category counts; tracks grades in an `ArrayBag<Double>`. |
| `Main` | Interactive menu loop, table and chart rendering, and input handling. |

---

## 🚀 Getting Started

### Prerequisites

- **JDK 8** or later (check with `java -version`)

### Compile

```bash
javac -d out app/*.java
```

### Run

```bash
java -cp out app.Main
```

---

## 🖥 Usage

When the program starts, the following menu is displayed:

```
-------------------- MENU --------------------
 1. Add a new student
 2. Display all students (table)
 3. Search for a student by ID
 4. Remove a student
 5. Statistics (total, average, highest, lowest)
 6. Number of students in each category
 7. Grade distribution chart
 8. Check a grade (ArrayBag contains / frequencyOf)
 9. Clear all data (delete all students)
 10. Exit
----------------------------------------------
```

### Example: displaying students

```
+------------+----------------------+---------+------------+
| Student ID | Name                 | Grade   | Category   |
+------------+----------------------+---------+------------+
| 1001       | Ahmad Ali            | 92.50   | Excellent  |
| 1002       | Sara Khaled          | 78.00   | Good       |
+------------+----------------------+---------+------------+
```

### Example: grade distribution chart

```
---------- Grade Distribution Chart --------
Fail       |  0
Pass       |  0
Good       | # 1
Very Good  |  0
Excellent  | # 1
--------------------------------------------
```

> Sample outputs are illustrative; exact formatting may differ slightly.

---

## 🏅 Grade Categories

| Category | Grade Range |
|----------|-------------|
| Fail | 0 ≤ grade < 60 |
| Pass | 60 ≤ grade < 70 |
| Good | 70 ≤ grade < 80 |
| Very Good | 80 ≤ grade < 90 |
| Excellent | 90 ≤ grade ≤ 100 |

---

## 🧠 Design Notes

- **`ArrayBag<T>`** is a generic, array-backed *bag*: an unordered collection that allows duplicates. Removing an item swaps the last element into the freed slot, so order is not preserved.
- **`StudentManager`** keeps `ids`, `names`, and `grades` as parallel arrays that grow together, plus a `categories` matrix (`{min, max, count}` per category) that is recalculated after every change.
- **Separation of concerns**: `Main` handles only input and output, while all validation and logic live in `StudentManager`.
- Locale is fixed to `Locale.US` so decimal formatting is consistent across systems.

---

## ✅ Input Validation

- Student ID, name, and grade must not be empty
- Grade must be a valid number between **0 and 100** (`NaN` and `Infinity` are rejected)
- Duplicate student IDs are rejected
- Invalid menu options and non-numeric input are handled gracefully
- Clearing all data requires confirmation (`y/n`)

---

## ⚠️ Known Limitations

- Student IDs are case-sensitive.
- Searching by ID is a linear scan (O(n)).
- All data is stored in memory and is lost when the program exits.

---

## 🗺 Roadmap

- [ ] Save and load data from a file (CSV or JSON)
- [ ] Sort students by name or grade
- [ ] Edit existing student records
- [ ] Unit tests with JUnit
- [ ] GUI version (JavaFX or Swing)

---

## 🤝 Contributing

Contributions are welcome!

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add your feature"`
4. Push the branch: `git push origin feature/your-feature`
5. Open a Pull Request

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

<p align="center">Made with ☕ and Java</p>
