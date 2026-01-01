package org.hospital;

import java.util.Scanner;

public class HospitalSimulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Emrat e doktorëve dhe infermierëve
        String[] doctorNames = {"Arben", "Blerina", "Ilir"};
        String[] nurseNames = {"Leta", "Liria"};

        // Emrat e dhomave dhe pajisjeve
        String[] roomNames = {"me numer 1", "me numer 2", "me numer 3"};
        String[] deviceNames = {"numer 1", "numer 2"};

        // Krijo spitalin
        Hospital hospital = new Hospital(10, doctorNames, nurseNames, roomNames, deviceNames);

        boolean addMore = true;
        int patientId = 1;

        while (addMore) {
            System.out.println("\nPacienti #" + patientId);

            System.out.print("Emri: ");
            String name = sc.nextLine();

            System.out.print("Mbiemri: ");
            String surname = sc.nextLine();

            System.out.print("Mosha: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Gjinia (M/F): ");
            char gender = sc.nextLine().charAt(0);

            System.out.println("Urgjenca: 0=LOW, 1=MEDIUM, 2=HIGH, 3=CRITICAL");
            System.out.print("Zgjedh urgjencën: ");
            int urgency = Integer.parseInt(sc.nextLine());

            Patient p = new Patient(patientId, name, surname, age, gender, urgency);
            hospital.addPatient(p);

            System.out.print("Dëshiron të shtosh pacient tjetër? (po/jo): ");
            String ans = sc.nextLine();
            addMore = ans.equalsIgnoreCase("po");
            patientId++;
        }

        System.out.println("\n--- Trajtimi i pacientëve ---");
        while (hospital.getTotalPatientsTreated() < patientId - 1) {
            hospital.treatPatient();
        }

        hospital.savePatientsToFile("pacientet.txt");

        System.out.println("\nStatistika spitali:");
        System.out.println("Numri total i pacientëve të trajtuar: " + hospital.getTotalPatientsTreated());
        System.out.println("Koha mesatare e pritjes (min): " + hospital.getAverageWaitingTime());
    }
}
