package dev.sghimire.model;

import java.util.EnumSet;
import java.util.Set;

public class Employee {
    public final String id;
    public final String name;
    public final Preference preference;
    public final Set<Day> assignedDays = EnumSet.noneOf(Day.class);
    public int daysWorked = 0;

    public Employee(String id, String name, Preference pref) {
        this.id = id; this.name = name; this.preference = pref;
    }
    public boolean canWork(Day day) {
        return !assignedDays.contains(day) && daysWorked < 5;
    }
}
