package dev.sghimire.service;

import dev.sghimire.model.Day;
import dev.sghimire.model.Employee;
import dev.sghimire.model.Shift;

import java.util.*;


public class WeeklySchedule {
    public final Map<Day, Map<Shift, List<Employee>>> grid = new EnumMap<>(Day.class);


    public WeeklySchedule() {
        for (Day d : Day.values()) {
            Map<Shift, List<Employee>> perShift = new EnumMap<>(Shift.class);
            for (Shift s : Shift.values()) perShift.put(s, new ArrayList<>());
            grid.put(d, perShift);
        }
    }


    public List<Employee> get(Day d, Shift s) { return grid.get(d).get(s); }
}
