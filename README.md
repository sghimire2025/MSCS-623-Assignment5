# Schedule Management Projects

This repository contains two implementations of a Schedule Management developed as part of the MSCS-632: Advanced Programming Languages course.
The project explores how the same application logic can be implemented in two different languages, Java and JavaScript to compare object-oriented and scripting paradigms.

---

## Project Structure

```
MSCS-632-Advanced Programming Languages/
│
├── ScheduleManagement/           # Java-based implementation (OOP + Collections)
│
├── ScheduleManagement-JS/        # JavaScript-based implementation (Web/Node)
```

---

## 1. ScheduleManagement (Java Project)

### Overview
A **Java-based scheduling system** that assigns employees to shifts across days of the week.  
The program demonstrates **object-oriented design**, **collections**, and **algorithmic fairness** in scheduling.

### Key Features
- Fair distribution of shifts using employee workload comparison.
- Randomized input ordering to avoid bias.
- Uses enums (`Day`, `Shift`) and models (`Employee`, `WeeklySchedule`).
- Outputs weekly shift assignments.

### Tech Stack
- **Language:** Java 21
- **Build Tool:** IntelliJ / Gradle (can also use `javac` CLI)
- **Paradigm:** Object-Oriented Programming (OOP)

### Run Instructions
```bash
# Run with sample data
./gradlew run

# Run with your own employees_schedule.csv
./gradlew run --args=employees_schedule.csv

```

---

## 2. ScheduleManagement-JS (JavaScript Project)

### Overview
A **JavaScript version** of the same scheduling logic, reimplemented for flexibility and experimentation with modern ES6+ syntax.

### Key Features
- Reads employee and shift data from **CSV or JSON**.
- Generates and displays a weekly schedule dynamically.
- Demonstrates the **functional programming** style.
- Includes basic HTML interface for user input.

### Tech Stack
- **Language:** JavaScript (Node.js / Browser)
- **Libraries:** CSV Parser (e.g., `papaparse` or `csv-parse`)
- **Frontend:** Simple HTML/JS UI (optional)

### Run Instructions
#### Node.js
```bash
cd ScheduleManagement-JS
npm install
node src/index.js
```
---

## Learning Objectives
- Demonstrate understanding of **language design and runtime environments**.
- Implement **same logic** in **two paradigms** for deeper conceptual understanding.
- Compare **type systems**, **syntax flexibility**, and **execution models** between Java and JavaScript.

---

