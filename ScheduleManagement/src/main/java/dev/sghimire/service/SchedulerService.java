package dev.sghimire.service;

import dev.sghimire.model.Day;
import dev.sghimire.model.Employee;
import dev.sghimire.model.Shift;

import java.util.*;
import java.util.function.Predicate;

public class SchedulerService {
    public static final int MIN_PER_SHIFT = 2;

    public WeeklySchedule buildSchedule(List<Employee> employees) {
        WeeklySchedule w = new WeeklySchedule();
        List<Employee> pool = new ArrayList<>(employees);
        Collections.shuffle(pool);
        Random rnd = new Random();

        for (Day day : Day.values()) {
            // rotate by day to change who gets considered first
            Collections.rotate(pool, day.ordinal());

            Comparator<Employee> fair = Comparator
                    .comparingInt((Employee e) -> e.daysWorked)
                    .thenComparingInt(e -> rnd.nextInt()); // random tie-break

            for (Shift shift : Shift.values()) {
                fillShift(w, day, shift, pool, fair);
            }
        }
        return w;
    }

    private void fillShift(WeeklySchedule w, Day day, Shift shift,
                           List<Employee> pool, Comparator<Employee> fair) {
        List<Employee> assigned = w.get(day, shift);

        // Stage 1: first-preference candidates
        assignFromCandidates(w, assigned, pool, fair,
                e -> e.canWork(day) && firstPref(e, shift), MIN_PER_SHIFT, day, shift);

        // Stage 2: other ranked preferences
        if (assigned.size() < MIN_PER_SHIFT) {
            assignFromCandidates(w, assigned, pool, fair,
                    e -> e.canWork(day) && e.preference.likes(shift), MIN_PER_SHIFT, day, shift);
        }

        // Stage 3: any available employee
        if (assigned.size() < MIN_PER_SHIFT) {
            assignFromCandidates(w, assigned, pool, fair,
                    e -> e.canWork(day), MIN_PER_SHIFT, day, shift);
        }

        // Stage 4: still short? pick the least-worked available
        while (assigned.size() < MIN_PER_SHIFT) {
            Optional<Employee> pick = pool.stream()
                    .filter(e -> e.daysWorked < 5 && !e.assignedDays.contains(day))
                    .min(fair);
            if (pick.isEmpty()) break; // cannot satisfy constraints mathematically
            assign(pick.get(), day, shift, w);
        }
    }

    private boolean firstPref(Employee e, Shift s) {
        return e.preference.ordered() != null
                && !e.preference.ordered().isEmpty()
                && e.preference.ordered().get(0) == s; // safer than getFirst()
    }

    private void assignFromCandidates(
            WeeklySchedule w,
            List<Employee> assigned,
            List<Employee> pool,
            Comparator<Employee> fair,
            Predicate<Employee> predicate,
            int target,
            Day day,
            Shift shift) {

        if (assigned.size() >= target) return;

        pool.stream()
                .filter(predicate)
                .sorted(fair)
                .limit(target - assigned.size())
                .forEach(e -> assign(e, day, shift, w)); // IMPORTANT: write into schedule
    }

    private void assign(Employee e, Day day, Shift shift) {
        e.assignedDays.add(day);
        e.daysWorked++;
    }

    private void assign(Employee e, Day day, Shift shift, WeeklySchedule w) {
        assign(e, day, shift);
        w.get(day, shift).add(e);
    }
}
