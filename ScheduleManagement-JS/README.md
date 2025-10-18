# Employee Schedule Management

This project is a Node.js application designed to automatically manage and generate employee shift schedules for a company that operates 7 days a week** with Morning, Afternoon, and Evening shifts.  
It ensures fairness, prevents conflicts, and allows employees to specify preferred shifts via CSV input.

---

## Features

Collect employee data (name + shift preferences) from a CSV file  
Schedule employees for 7 days (Mon–Sun) and 3 shifts per day  
Enforce scheduling rules:
- No employee works more than **1 shift per day**
- An employee works a maximum of **5 days per week**
- Each shift has at least **2 employees**
Resolve shift conflicts (assign alternate shifts when preferred slots are full)  
Output a readable weekly schedule and export it as a `.csv` file  

---

## Scheduling Logic

1. **Input and Storage**
   - The application reads employee names and shift preferences (Morning, Afternoon, Evening) from a CSV file.
   - Example input file: `data/employees_schedule.csv`

   ```csv
   name,pref1,pref2,pref3
   Alice,Morning,Afternoon,
   Bob,Afternoon,Evening,
   Charlie,Evening,Morning,Afternoon
   ```

2. **Scheduling Rules**
   - Each day (`Monday` → `Sunday`) has three shifts.
   - Each shift must have **at least 2 employees**.
   - Each employee:
     - Can work a **maximum of 5 shifts per week**
     - Cannot work **more than one shift per day**
   - If a shift does not meet the minimum requirement, the system **randomly assigns available employees**.

3. **Conflict Resolution**
   - If an employee’s preferred shift is full, they are reassigned to another shift that day or on a nearby day.

4. **Output**
   - Displays a clear weekly schedule in the console.
   - Optionally, the final result can be written to a new CSV file.

---

## Project Setup

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/ScheduleManagement-JS.git
cd ScheduleManagement-JS
```

### 2. Initialize Project
```bash
npm install
```

### 3. Project Structure
```
ScheduleManagement-JS/
│
├── data/
│   └── employees_schedule.csv      # Employee input data
│
├── src/
│   └── index.js                    # Main scheduling logic
│
├── package.json
└── README.md
```
---

## Run the Application

Run the script using Node:
```bash
node src/index.js 
```

If using **nodemon** for auto-restart:
```bash
npm run dev
```
