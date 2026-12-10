import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

// Entry point of the program: shows the console menu and reads user input.
public class Main {
    // One shared Scanner for reading keyboard input throughout the program
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Hospital hospital = new Hospital("City Care Hospital");
        loadSampleData(hospital); // Pre-load sample doctors, patients, and 1 booking

        System.out.println("Welcome to " + hospital.getName());
        boolean running = true;

        // Main menu loop: keeps running until the user chooses 0 (Exit)
        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1: addDoctor(hospital); break;
                    case 2: addPatient(hospital); break;
                    case 3: bookAppointment(hospital); break;
                    case 4: cancelAppointment(hospital); break;
                    case 5: rescheduleAppointment(hospital); break;
                    case 6: showDailySchedule(hospital); break;
                    case 7: printList("DOCTORS", hospital.getDoctors()); break;
                    case 8: printList("PATIENTS", hospital.getPatients()); break;
                    case 9: printList("ALL APPOINTMENTS", hospital.getAppointments()); break;
                    case 0: running = false; System.out.println("Goodbye!"); break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (DateTimeParseException e) {
                // Happens if the user types a date in the wrong format
                System.out.println("ERROR: Use date format yyyy-MM-dd (e.g. 2026-11-20).");
            } catch (Exception e) {
                // Catches validation and booking errors from Hospital/Person without crashing
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n------ MENU ------");
        System.out.println("1. Add doctor");
        System.out.println("2. Register patient");
        System.out.println("3. Book appointment");
        System.out.println("4. Cancel appointment");
        System.out.println("5. Reschedule appointment");
        System.out.println("6. Doctor's daily schedule");
        System.out.println("7. List doctors");
        System.out.println("8. List patients");
        System.out.println("9. List all appointments");
        System.out.println("0. Exit");
    }

    // --- Menu action methods: collect input and call Hospital ---
    private static void addDoctor(Hospital h) {
        String name = readText("Doctor name: ");
        int age = readInt("Age: ");
        String phone = readText("Phone (10 digits): ");
        String spec = readText("Specialization: ");
        System.out.println("Added: " + h.addDoctor(name, age, phone, spec));
    }

    private static void addPatient(Hospital h) {
        String name = readText("Patient name: ");
        int age = readInt("Age: ");
        String phone = readText("Phone (10 digits): ");
        String problem = readText("Problem: ");
        System.out.println("Registered: " + h.addPatient(name, age, phone, problem));
    }

    private static void bookAppointment(Hospital h) {
        int pid = readInt("Patient ID: ");
        String spec = readText("Specialization needed: ");
        LocalDate date = LocalDate.parse(readText("Date (yyyy-MM-dd): "));
        System.out.println("Valid slots: " + Hospital.VALID_SLOTS);
        String slot = readText("Slot: ");
        System.out.println("Booked! " + h.book(pid, spec, date, slot));
    }

    private static void cancelAppointment(Hospital h) {
        String id = readText("Appointment ID (e.g. APT1001): ");
        h.cancel(id);
        System.out.println("Appointment " + id.toUpperCase() + " cancelled.");
    }

    private static void rescheduleAppointment(Hospital h) {
        String id = readText("Appointment ID: ");
        LocalDate date = LocalDate.parse(readText("New date (yyyy-MM-dd): "));
        System.out.println("Valid slots: " + Hospital.VALID_SLOTS);
        String slot = readText("New slot: ");
        System.out.println("Rescheduled! " + h.reschedule(id, date, slot));
    }

    private static void showDailySchedule(Hospital h) {
        int did = readInt("Doctor ID: ");
        LocalDate date = LocalDate.parse(readText("Date (yyyy-MM-dd): "));
        h.printDailySchedule(did, date);
    }

    // Prints any list (doctors, patients, or appointments) using each object's toString()
    private static void printList(String title, List<?> items) {
        System.out.println("\n===== " + title + " =====");
        if (items.isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (Object item : items) {
            System.out.println(item);
        }
    }

    // Keeps asking until the user enters a valid whole number
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    // Adds starter data so you can test listing/scheduling right away
    private static void loadSampleData(Hospital h) {
        h.addDoctor("Anil Sharma", 45, "9876543210", "Cardiology");
        h.addDoctor("Meera Joshi", 38, "9123456780", "Cardiology");
        h.addDoctor("Rahul Patil", 50, "9988776655", "Orthopedics");
        h.addDoctor("Sneha Kulkarni", 35, "9090909090", "Dermatology");

        h.addPatient("Sahil Kaware", 24, "9000000001", "Chest pain");
        h.addPatient("Amit Desai", 30, "9000000002", "Knee pain");
        h.addPatient("Priya More", 28, "9000000003", "Skin rash");

        h.book(1, "Cardiology", LocalDate.now().plusDays(1), "10:00");
    }
}
