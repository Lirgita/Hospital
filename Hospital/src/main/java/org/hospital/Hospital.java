package org.hospital;

import java.io.FileWriter;
import java.io.IOException;

public class Hospital {

    private Patient[] patients;
    private int patientCount;
    private int totalPatientsTreated = 0;
    private long totalWaitingTime = 0; // në minuta

    private boolean[] doctors;
    private boolean[] nurses;
    private boolean[] rooms;
    private boolean[] devices;

    private String[] doctorNames;
    private String[] nurseNames;
    private String[] roomNames;
    private String[] deviceNames;

    public Hospital(int maxPatients, String[] doctorNames, String[] nurseNames, String[] roomNames, String[] deviceNames) {
        patients = new Patient[maxPatients];
        patientCount = 0;

        int numDoctors = doctorNames.length;
        int numNurses = nurseNames.length;
        int numRooms = roomNames.length;
        int numDevices = deviceNames.length;

        doctors = new boolean[numDoctors];
        nurses = new boolean[numNurses];
        rooms = new boolean[numRooms];
        devices = new boolean[numDevices];

        for (int i = 0; i < numDoctors; i++) doctors[i] = true;
        for (int i = 0; i < numNurses; i++) nurses[i] = true;
        for (int i = 0; i < numRooms; i++) rooms[i] = true;
        for (int i = 0; i < numDevices; i++) devices[i] = true;

        this.doctorNames = doctorNames;
        this.nurseNames = nurseNames;
        this.roomNames = roomNames;
        this.deviceNames = deviceNames;
    }

    // ================= Shto pacient me prioritet =================
    public void addPatient(Patient p) {
        if (patientCount == patients.length) {
            System.out.println("Rradha është e mbushur!");
            return;
        }

        int i;
        for (i = patientCount - 1; i >= 0; i--) {
            if (patients[i].getPriorityScore() >= p.getPriorityScore()) break;
            patients[i + 1] = patients[i];
        }
        patients[i + 1] = p;
        patientCount++;
        System.out.println(p.getName() + " u shtua në radhë me prioritet " + p.getPriorityScore());

        System.out.println("Rradha aktuale e pacientëve:");
        for (int j = 0; j < patientCount; j++) {
            System.out.println("  " + (j+1) + ". " + patients[j].getName() + " | Prioritet: " + patients[j].getPriorityScore());
        }
    }

    // ================= Merr pacientin më urgjent =================
    public Patient getNextPatient() {
        if (patientCount == 0) return null;
        Patient next = patients[0];
        for (int i = 0; i < patientCount - 1; i++) {
            patients[i] = patients[i + 1];
        }
        patients[patientCount - 1] = null;
        patientCount--;
        return next;
    }

    // ================= Menaxhimi i burimeve =================
    private int assignResource(boolean[] resources) {
        for (int i = 0; i < resources.length; i++) {
            if (resources[i]) {
                resources[i] = false;
                return i;
            }
        }
        return -1;
    }

    private void releaseResource(boolean[] resources, int index) {
        if (index >= 0 && index < resources.length) resources[index] = true;
    }

    // ================= Trajtimi i pacientit =================
    public void treatPatient() {
        Patient p = getNextPatient();
        if (p == null) {
            System.out.println("Nuk ka pacientë për trajtim.");
            return;
        }

        boolean[][] allResources = { doctors, nurses, rooms, devices };
        int[] assigned = new int[allResources.length];

        for (int i = 0; i < allResources.length; i++) {
            assigned[i] = assignResource(allResources[i]);
        }

        boolean resourcesAvailable = true;
        for (int a : assigned) {
            if (a == -1) resourcesAvailable = false;
        }

        if (!resourcesAvailable) {
            System.out.println("Nuk ka burime të lira për " + p.getName() + ". Pacienti kthehet në radhë.");
            addPatient(p);
            return;
        }

        totalPatientsTreated++;
        totalWaitingTime += p.getWaitingTimeMinutes();

        System.out.println("Trajtohet pacienti " + p.getName() +
                " me doktor " + doctorNames[assigned[0]] +
                ", me infermiere " + nurseNames[assigned[1]] +
                ", në dhomë " + roomNames[assigned[2]] +
                ", me pajisjen " + deviceNames[assigned[3]]);

        p.startTreatment();
        System.out.println("Pacienti " + p.getName() + " është në fazën: " + p.getPhase());

        for (int i = 0; i < allResources.length; i++) {
            releaseResource(allResources[i], assigned[i]);
        }

        p.finishTreatment();
        System.out.println("Pacienti " + p.getName() + " ka përfunduar trajtimin dhe është në: " + p.getPhase());
        p.addTreatmentRecord(new TreatmentRecord(
                "TREATMENT",
                p.getPhaseTime(2),
                p.getPhaseTime(3),
                "Trajtim i suksesshëm"
        ));
    }

    public double getAverageWaitingTime() {
        if (totalPatientsTreated == 0) return 0.0;
        return (double) totalWaitingTime / totalPatientsTreated;
    }

    public int getTotalPatientsTreated() {
        return totalPatientsTreated;
    }

    // ================= Ruaj pacientët në file =================
    public void savePatientsToFile(String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            for (int i = 0; i < patientCount; i++) {
                Patient p = patients[i];
                writer.write(p.getId() + ","
                        + p.getName() + ","
                        + p.getSurname() + ","
                        + p.getAge() + ","
                        + p.getGender() + ","
                        + p.getPriorityScore() + ","
                        + p.getUrgency() + "\n");
            }
            System.out.println("Pacientët u ruajtën në " + filename);
        } catch (IOException e) {
            System.out.println("Gabim gjatë ruajtjes së pacientëve: " + e.getMessage());
        }
    }
}
