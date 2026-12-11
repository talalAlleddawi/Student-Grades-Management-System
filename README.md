# 🎓 Student Grades Management System

A console-based Java application for managing student records and grades. It features a **custom generic `ArrayBag<T>` data structure** built from scratch, automatic grade categorization, statistics, and a text-based grade distribution chart.

![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk&logoColor=white)
![Type](https://img.shields.io/badge/Type-Console%20App-blue)
![Data Structures](https://img.shields.io/badge/DS-ArrayBag-green)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

---

## 📌 Table of Contents

- [Features](#-features)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Usage](#-usage)
- [Grade Categories](#-grade-categories)
- [Design Notes](#-design-notes)
- [Input Validation](#-input-validation)
- [Roadmap](#-roadmap)
- [Contributing](#-contributing)
- [License](#-license)

---

## ✨ Features

- **Add students** with ID, name, and grade (0–100)
- **Display all students** in a neatly formatted table
- **Search** for a student by ID
- **Remove** a student by ID
- **Statistics**: total students, average, highest, and lowest grade
- **Category breakdown**: number of students in each grade category
- **Grade distribution chart** rendered in the console
- **Grade lookup** using `ArrayBag` operations (`contains` / `frequencyOf`)
- **Clear all data** with a confirmation prompt
- **Duplicate ID protection** and robust input validation
- **Dynamic resizing**: internal arrays grow automatically as data is added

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
| `ArrayBag<T>` | Generic collection allowing duplicates. Supports `add`, `remove`, `contains`, `frequencyOf`, `size`, `isEmpty`, with automatic resizing when full. |
| `StudentManager` | Stores IDs, names, and grades in parallel arrays; validates input; computes average / highest / lowest; maintains per-category counts; uses an `ArrayBag<Double>` to track grades. |
| `Main` | Interactive menu loop, table and chart rendering, and input handling. |

---

## 🚀 Getting Started

### Prerequisites

- **JDK 17** or later (check with `java -version`)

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
=== Student Grades Management System ===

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
Choose an option:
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
Pass       | ## 1
Good       | #### 2
Very Good  | ### 1
Excellent  | ##### 3
```

> Sample outputs are illustrative; the exact formatting may differ slightly.

---

## 🏅 Grade Categories

| Category | Grade Range |
|----------|-------------|
| Fail | below 60 |
| Pass | 60 – 69 |
| Good | 70 – 79 |
| Very Good | 80 – 89 |
| Excellent | 90 – 100 |

---

## 🧠 Design Notes

- **`ArrayBag<T>`** is a generic, array-backed *bag* (an unordered collection that allows duplicates). It doubles its capacity automatically when full.
- **`StudentManager`** keeps `ids`, `names`, and `grades` as parallel arrays that grow together, plus a `categories` matrix and an `ArrayBag<Double>` used for grade queries.
- **Separation of concerns**: `Main` handles only I/O, while all logic lives in `StudentManager`.
- Locale is fixed to `Locale.US` so decimal formatting is consistent across systems.

---

## ✅ Input Validation

- Student ID, name, and grade must not be empty
- Grade must be a valid number between **0 and 100** (`NaN` and `Infinity` are rejected)
- Duplicate student IDs are rejected
- Invalid menu options and non-numeric input are handled gracefully
- Destructive actions (clear all) require confirmation

---

## 🗺 Roadmap

- [ ] Save / load data from a file (CSV or JSON)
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
