
package com.academic.timetable.service;

import com.academic.timetable.model.TimetableEntry;

import java.util.ArrayList;
import java.util.List;

public class TimetableService {

    // Stores all timetable entries
    private List<TimetableEntry> timetableEntries;

    // Constructor
    public TimetableService() {
        timetableEntries = new ArrayList<>();
    }

    // Adds a timetable entry
    public void addEntry(TimetableEntry entry) {
        timetableEntries.add(entry);
    }

    // Removes a timetable entry
    public boolean removeEntry(TimetableEntry entry) {
        return timetableEntries.remove(entry);
    }

    // Retrieves all timetable entries
    public List<TimetableEntry> getAllEntries() {
        return new ArrayList<>(timetableEntries);
    }
	
	public boolean hasClassroomConflict(TimetableEntry newEntry) {

    for (TimetableEntry existingEntry : timetableEntries) {

        boolean sameDay =
            existingEntry.getDay() == newEntry.getDay();

        boolean sameClassroom =
            existingEntry.getClassroom().getClassroomID()
            .equals(newEntry.getClassroom().getClassroomID());

        boolean overlappingTime =
            newEntry.getStartTime().isBefore(existingEntry.getEndTime())
            && newEntry.getEndTime().isAfter(existingEntry.getStartTime());

        if (sameDay && sameClassroom && overlappingTime) {
            return true;
        }
    }

    return false;
}

}
