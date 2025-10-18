package dev.sghimire.model;

import java.util.List;

public record Preference (List<Shift> ordered) {
    public boolean likes(Shift s) { return ordered != null && ordered.contains(s); }
}
