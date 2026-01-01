package org.hospital;


import java.time.LocalDateTime;

public class Patient  {

    private int id;
    private String name;
    private String surname;
    private int age;
    private char gender;

    // Urgjenca & faza
    private int urgencyIndex;
    private int phaseIndex;

    // Koha
    private LocalDateTime arrivalTime;
    private LocalDateTime treatmentStartTime;
    private LocalDateTime treatmentEndTime;

    // Prioritet dinamik
    private int priorityScore;

    // HISTORI TRAJTIMESH (ARRAY)
    private TreatmentRecord[] treatmentHistory;
    private int treatmentCount;

    // KOHA E SECILËS FAZË
    private LocalDateTime[] phaseTimes;

    // ARRAY STATIKE
    public static final String[] URGENCIES = {
            "LOW", "MEDIUM", "HIGH", "CRITICAL"
    };

    public static final String[] PHASES = {
            "WAITING", "DIAGNOSIS", "TREATMENT", "RECOVERY"
    };


    public Patient(int id, String name, String surname, int age, char gender, int urgencyIndex) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.gender = gender;

        // Validim urgjence
        if (urgencyIndex < 0 || urgencyIndex >= URGENCIES.length) {
            this.urgencyIndex = 0;
        } else {
            this.urgencyIndex = urgencyIndex;
        }

        this.phaseIndex = 0; // WAITING
        this.arrivalTime = LocalDateTime.now();

        this.treatmentHistory = new TreatmentRecord[10];
        this.treatmentCount = 0;

        this.phaseTimes = new LocalDateTime[PHASES.length];
        this.phaseTimes[0] = arrivalTime;

        updatePriority();
    }




    public void updatePriority() {
        int base = urgencyIndex * 10;
        int waitingMinutes = getWaitingTimeMinutes();
        this.priorityScore = base + waitingMinutes;
    }


    public int getWaitingTimeMinutes() {
        return LocalDateTime.now().getMinute() - arrivalTime.getMinute();
    }

    // Kalon në fazën tjetër
    public void nextPhase() {
        if (phaseIndex < PHASES.length - 1) {
            phaseIndex++;
            phaseTimes[phaseIndex] = LocalDateTime.now();
        }
    }

    // Fillon trajtimin
    public void startTreatment() {
        phaseIndex = 2; // TREATMENT
        treatmentStartTime = LocalDateTime.now();
        phaseTimes[phaseIndex] = treatmentStartTime;
    }

    // Përfundon trajtimin
    public void finishTreatment() {
        phaseIndex = 3; // RECOVERY
        treatmentEndTime = LocalDateTime.now();
        phaseTimes[phaseIndex] = treatmentEndTime;
    }

    // ================= HISTORI TRAJTIMESH =================
    public void addTreatmentRecord(TreatmentRecord record) {
        if (record == null) return;


        if (treatmentCount == treatmentHistory.length) {
            TreatmentRecord[] newArray = new TreatmentRecord[treatmentHistory.length * 2];
            for (int i = 0; i < treatmentHistory.length; i++) {
                newArray[i] = treatmentHistory[i];
            }
            treatmentHistory = newArray;
        }

        treatmentHistory[treatmentCount] = record;
        treatmentCount++;
    }

    public int getTreatmentCount() {
        return treatmentCount;
    }

    public TreatmentRecord[] getTreatmentHistory() {
        TreatmentRecord[] result = new TreatmentRecord[treatmentCount];
        for (int i = 0; i < treatmentCount; i++) {
            result[i] = treatmentHistory[i];
        }
        return result;
    }

    // Koha kur ka filluar çdo fazë
    public LocalDateTime getPhaseTime(int phase) {
        if (phase < 0 || phase >= phaseTimes.length) return null;
        return phaseTimes[phase];
    }


    public int getPriorityScore() {
        updatePriority();
        return priorityScore;
    }

    public String getUrgency() {
        return URGENCIES[urgencyIndex];
    }

    public String getPhase() {
        return PHASES[phaseIndex];
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return id + " - " + name + " " + surname +
                " | Urgjenca: " + getUrgency() +
                " | Faza: " + getPhase() +
                " | Prioriteti: " + getPriorityScore() +
                " | Pritje(min): " + getWaitingTimeMinutes();
    }
}
