package dev.sghimire.service;

import dev.sghimire.model.Day;
import dev.sghimire.model.Shift;

import java.util.stream.Collectors;

public class LogSchedule {
    public static String pretty(WeeklySchedule w) {
        StringBuilder sb = new StringBuilder();
        for (Day d : Day.values()) {
            sb.append(d).append(":\n");
            for (Shift s : Shift.values()) {
                String names = w.get(d, s).stream()
                        .map(emp -> emp.name)
                        .collect(Collectors.joining(", "));
                sb.append(" ").append(String.format("%-9s", s + ":"))
                        .append(" ").append(names).append('\n');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
