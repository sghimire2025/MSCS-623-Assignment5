package dev.sghimire;

import dev.sghimire.model.Employee;
import dev.sghimire.model.Preference;
import dev.sghimire.model.Shift;
import dev.sghimire.service.CsvDataReader;
import dev.sghimire.service.LogSchedule;
import dev.sghimire.service.SchedulerService;
import dev.sghimire.service.WeeklySchedule;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        // Load employees from CSV passed as arg, or use a tiny built-in sample
        final String filePath ="employees_schedule.csv";
        List<Employee> employees;
        if (args.length > 0) {
            employees = new CsvDataReader().fromCsv(Path.of(filePath));
        } else {
            employees = sample();
            System.out.println("[INFO] No CSV provided. Using sample employees. Pass employees.csv to override.\n");
        }


        SchedulerService svc = new SchedulerService();
        WeeklySchedule schedule = svc.buildSchedule(employees);


        System.out.println(LogSchedule.pretty(schedule));
        reportStats(employees);
    }


    static void reportStats(List<Employee> employees) {
        System.out.println("Totals (days worked):");
        employees.stream()
                .sorted(Comparator.comparingInt(e -> -e.daysWorked))
                .forEach(e -> System.out.printf(" %-12s %d%n", e.name, e.daysWorked));
    }


    static List<Employee> sample() {
        return List.of(
                new Employee("1","Alice", new Preference(List.of(Shift.MORNING, Shift.AFTERNOON))),
                new Employee("2","Bob", new Preference(List.of(Shift.MORNING, Shift.EVENING))),
                new Employee("3","Carol", new Preference(List.of(Shift.AFTERNOON, Shift.MORNING))),
                new Employee("4","Dan", new Preference(List.of(Shift.EVENING, Shift.AFTERNOON))),
                new Employee("5","Eve", new Preference(List.of(Shift.MORNING))),
                new Employee("6","Frank", new Preference(List.of(Shift.AFTERNOON))),
                new Employee("7","Grace", new Preference(List.of(Shift.EVENING))),
                new Employee("8","Heidi", new Preference(List.of(Shift.MORNING))),
                new Employee("9","Ivan", new Preference(List.of(Shift.AFTERNOON))),
                new Employee("10","Judy", new Preference(List.of(Shift.EVENING)))
        );
    }
}
