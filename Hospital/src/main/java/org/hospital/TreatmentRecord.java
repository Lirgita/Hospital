package org.hospital;

import java.time.LocalDateTime;

public class TreatmentRecord {

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String phase;
    private String notes;


    public TreatmentRecord(String phase, LocalDateTime startTime, LocalDateTime endTime, String notes) {
        this.phase = phase;
        this.startTime = startTime;
        this.endTime = endTime;
        this.notes = notes;
    }

    public TreatmentRecord(String phase, LocalDateTime startTime, LocalDateTime endTime) {
        this(phase, startTime, endTime, "");
    }


    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public String getPhase() {
        return phase;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        return phase + " | Start: " + startTime + ", End: " + endTime +
                (notes.isEmpty() ? "" : " | Notes: " + notes);
    }
}
