package dev.sghimire.service;

import dev.sghimire.model.Employee;
import dev.sghimire.model.Preference;
import dev.sghimire.model.Shift;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class CsvDataReader {
    public List<Employee> fromCsv(Path path) throws IOException {
        List<Employee> result = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(path)) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line == null) continue;
                line = line.strip();                       // trim outer whitespace
                if (line.isEmpty()) continue;

                // Drop BOM if present and skip header
                String headerSafe = line.replace("\uFEFF", "");
                if (headerSafe.toLowerCase().startsWith("name,")) continue;

                String[] parts = headerSafe.split("\\s*,\\s*"); // trim around commas
                if (parts.length == 0 || parts[0].isEmpty())
                    continue;

                String name = parts[0];

                List<Shift> prefs = new ArrayList<>();
                for (int i = 1; i < parts.length; i++) {
                    String p = parts[i].trim();
                    if (p.isEmpty()) continue;
                    try {
                        prefs.add(Shift.valueOf(p.toUpperCase()));
                    } catch (IllegalArgumentException iae) {
                        throw new IllegalArgumentException(
                                "Invalid shift '" + p + "' for employee '" + name +
                                        "'. Use MORNING/AFTERNOON/EVENING.");
                    }
                }
                if (prefs.isEmpty())
                    throw new IllegalArgumentException(
                            "Employee must have at least one preference: " + name);

                result.add(new Employee(name, name, new Preference(prefs)));
            }
        }

        // Basic validation: duplicate names
        Set<String> names = new HashSet<>();
        for (Employee e : result) {
            if (!names.add(e.name))
                throw new IllegalArgumentException("Duplicate employee: " + e.name);
        }
        return result;
    }
}
