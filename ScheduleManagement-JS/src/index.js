// --- Employee Shift Scheduler ---
// Company operates 7 days/week with Morning, Afternoon, and Evening shifts

const DAYS = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"];
const SHIFTS = ["Morning", "Afternoon", "Evening"];
const MIN_EMP_PER_SHIFT = 2;
const MAX_DAYS_PER_EMPLOYEE = 5;

// --- Sample input data ---
const employees = [
  { name: "Alice", preferences: ["Morning"] },
  { name: "Bob", preferences: ["Afternoon"] },
  { name: "Charlie", preferences: ["Evening"] },
  { name: "Diana", preferences: ["Morning", "Afternoon"] },
  { name: "Ethan", preferences: ["Evening"] },
  { name: "Fiona", preferences: ["Afternoon", "Evening"] },
  { name: "George", preferences: ["Morning"] },
  { name: "Hannah", preferences: ["Morning", "Evening"] },
];

// --- Initialize data structure ---
function initSchedule() {
  const schedule = {};
  for (const day of DAYS) {
    schedule[day] = {};
    for (const shift of SHIFTS) {
      schedule[day][shift] = [];
    }
  }
  return schedule;
}

// --- Main Scheduling Logic ---
function buildSchedule(employees) {
  const schedule = initSchedule();
  const workCount = new Map(employees.map(e => [e.name, 0]));

  for (const day of DAYS) {
    const dailyAssigned = new Set();

    for (const shift of SHIFTS) {
      // Employees preferring this shift and available
      let candidates = employees.filter(e =>
        e.preferences.includes(shift) &&
        !dailyAssigned.has(e.name) &&
        workCount.get(e.name) < MAX_DAYS_PER_EMPLOYEE
      );

      // Ensure at least 2 employees per shift
      if (candidates.length < MIN_EMP_PER_SHIFT) {
        const remaining = employees.filter(e =>
          !dailyAssigned.has(e.name) && workCount.get(e.name) < MAX_DAYS_PER_EMPLOYEE
        );
        candidates = [...candidates, ...remaining.slice(0, MIN_EMP_PER_SHIFT - candidates.length)];
      }

      // Randomly select up to MIN_EMP_PER_SHIFT employees
      const assigned = randomPick(candidates, MIN_EMP_PER_SHIFT);
      for (const emp of assigned) {
        dailyAssigned.add(emp.name);
        workCount.set(emp.name, workCount.get(emp.name) + 1);
      }
      schedule[day][shift] = assigned.map(a => a.name);
    }
  }
  return schedule;
}

// --- Utility to randomly pick unique items ---
function randomPick(array, n) {
  const shuffled = [...array].sort(() => 0.5 - Math.random());
  return shuffled.slice(0, n);
}

// --- Display readable weekly schedule ---
function printSchedule(schedule) {
  console.log("\n Weekly Shift Schedule ");
  for (const day of DAYS) {
    console.log(`\n ${day}`);
    for (const shift of SHIFTS) {
      console.log(`  ${shift}: ${schedule[day][shift].join(", ")}`);
    }
  }
}

// --- Run the scheduler ---
const finalSchedule = buildSchedule(employees);
printSchedule(finalSchedule);
