# Schedule Management

## Overview
This project is a **Java-based employee scheduling application** that manages weekly shift assignments. It ensures fairness, avoids overworking, and respects employees’ preferred shifts. The company operates **7 days a week** with three shifts: **Morning, Afternoon, and Evening**.

### Features
- Collect employee names and shift preferences (morning, afternoon, evening)
- Assign shifts ensuring:
    - No employee works more than one shift per day
    - No employee exceeds 5 days per week
    - Minimum of 2 employees per shift per day
- Detect and resolve conflicts when preferred shifts are full
- Output a readable weekly schedule

## Setup Instructions
### Prerequisites
- Java 21 or higher
- Gradle (or use the included wrapper)

### Build & Run
```bash
# Clone project
cd ScheduleManagement

# Run with sample data
./gradlew run

# Run with your own employees_schedule.csv
./gradlew run --args=employees_schedule.csv

```

## Example CSV Input
```csv
name,pref1,pref2,pref3
Alice,MORNING,AFTERNOON
Bob,MORNING,EVENING
Carol,AFTERNOON,MORNING
Dan,EVENING,AFTERNOON
Eve,MORNING
Frank,AFTERNOON
Grace,EVENING
Heidi,MORNING
Ivan,AFTERNOON
Judy,EVENING
```

## How It Works
1. **Csv Data Reader:** Reads employee names and preferences from CSV.
2. **Scheduling Logic:** Assigns shifts ensuring fairness and respecting limits.
3. **Conflict Resolution:** If a preferred shift is full, moves employee to another shift.
4. **Output:** Logs a week-long readable schedule.

### Example Output
```
MON:
  MORNING  : Alice, Bob
  AFTERNOON: Carol, Frank
  EVENING  : Dan, Grace
```

