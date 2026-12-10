import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Holds all doctors, patients, and appointments, and enforces all booking rules.
public class Hospital {
    // Fixed list of allowed appointment time slots
    public static final List<String> VALID_SLOTS = Arrays.asList(
            "09:00", "10:00", "11:00", "12:00", "14:00", "15:00", "16:00"
    );

    private final String name;
    private final List<Doctor> doctors = new ArrayList<>();
    private final List<Patient> patients = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private int nextDoctorId = 1;  // Auto-incrementing ID for new doctors
    private int nextPatientId = 1; // Auto-incrementing ID for new patients

    public Hospital(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<Doctor> getDoctors() { return doctors; }
    public List<Patient> getPatients() { return patients; }
    public List<Appointment> getAppointments() { return appointments; }

    // --- Registration ---
    public Doctor addDoctor(String name, int age, String phone, String spec) {
        Doctor d = new Doctor(nextDoctorId, name, age, phone, spec);
        doctors.add(d);
        nextDoctorId++; // Only increment after Doctor is created without errors
        return d;
    }

    public Patient addPatient(String name, int age, String phone, String problem) {
        Patient p = new Patient(nextPatientId, name, age, phone, problem);
        patients.add(p);
        nextPatientId++;
        return p;
    }

    // --- Find helpers (throw an error if the ID does not exist) ---
    public Doctor findDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) return d;
        }
        throw new IllegalArgumentException("No doctor found with ID " + id);
    }

    public Patient findPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) return p;
        }
        throw new IllegalArgumentException("No patient found with ID " + id);
    }

    public Appointment findAppointment(String id) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equalsIgnoreCase(id.trim())) return a;
        }
        throw new IllegalArgumentException("No appointment found with ID " + id);
    }

    // --- Validation helpers (private: only used inside Hospital) ---
    private String validateSlot(String slot) {
        if (slot == null || !VALID_SLOTS.contains(slot.trim())) {
            throw new IllegalArgumentException("Invalid slot. Valid slots: " + VALID_SLOTS);
        }
        return slot.trim();
    }

    private void validateDate(LocalDate date) {
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Date cannot be in the past.");
        }
    }

    // Checks if a doctor already has an active (BOOKED) appointment at that date & slot.
    // 'ignore' lets reschedule() skip the appointment being moved so it doesn't clash with itself.
    private boolean isDoctorBusy(Doctor d, LocalDate date, String slot, Appointment ignore) {
        for (Appointment a : appointments) {
            if (a != ignore && a.isBooked() && a.getDoctor() == d
                    && a.getDate().equals(date) && a.getSlot().equals(slot)) {
                return true;
            }
        }
        return false;
    }

    // Checks if a patient already has an active appointment at that date & slot.
    private boolean isPatientBusy(Patient p, LocalDate date, String slot, Appointment ignore) {
        for (Appointment a : appointments) {
            if (a != ignore && a.isBooked() && a.getPatient() == p
                    && a.getDate().equals(date) && a.getSlot().equals(slot)) {
                return true;
            }
        }
        return false;
    }

    // --- Core booking, cancelling, and rescheduling ---
    public Appointment book(int patientId, String spec, LocalDate date, String slot) {
        validateDate(date);
        slot = validateSlot(slot);
        Patient p = findPatient(patientId);

        // Stop if the patient is already booked at this date & slot
        if (isPatientBusy(p, date, slot, null)) {
            throw new IllegalStateException(p.getName() + " already has an appointment at that time.");
        }

        // Loop through doctors with the requested specialization and pick the first free one
        boolean specExists = false;
        for (Doctor d : doctors) {
            if (d.getSpecialization().equalsIgnoreCase(spec.trim())) {
                specExists = true;
                if (!isDoctorBusy(d, date, slot, null)) {
                    Appointment a = new Appointment(d, p, date, slot);
                    appointments.add(a);
                    return a;
                }
            }
        }

        // Give a clear error depending on whether no such doctor exists or all are busy
        if (!specExists) {
            throw new IllegalArgumentException("No doctor available for specialization: " + spec);
        }
        throw new IllegalStateException("All " + spec + " doctors are booked on " + date + " at " + slot);
    }

    public void cancel(String appointmentId) {
        Appointment a = findAppointment(appointmentId);
        if (!a.isBooked()) {
            throw new IllegalStateException("Appointment is already cancelled.");
        }
        if (a.getDate().isBefore(LocalDate.now())) {
            throw new IllegalStateException("Past appointments cannot be cancelled.");
        }
        a.cancel(); // Changes status to CANCELLED, freeing up the slot
    }

    public Appointment reschedule(String appointmentId, LocalDate newDate, String newSlot) {
        Appointment a = findAppointment(appointmentId);
        if (!a.isBooked()) {
            throw new IllegalStateException("Cancelled appointments cannot be rescheduled.");
        }
        validateDate(newDate);
        newSlot = validateSlot(newSlot);

        // Pass 'a' as ignore so it does not conflict with its own current time
        if (isDoctorBusy(a.getDoctor(), newDate, newSlot, a)) {
            throw new IllegalStateException("Dr. " + a.getDoctor().getName() + " is already booked then.");
        }
        if (isPatientBusy(a.getPatient(), newDate, newSlot, a)) {
            throw new IllegalStateException(a.getPatient().getName() + " already has another appointment then.");
        }

        a.reschedule(newDate, newSlot);
        return a;
    }

    // Prints every slot of the day for one doctor, marking each as FREE or booked
    public void printDailySchedule(int doctorId, LocalDate date) {
        Doctor d = findDoctor(doctorId);
        System.out.println("\n===== DAILY SCHEDULE =====");
        System.out.println("Doctor: Dr. " + d.getName() + " (" + d.getSpecialization() + ")");
        System.out.println("Date  : " + date);
        System.out.println("--------------------------");

        int bookedCount = 0;
        for (String slot : VALID_SLOTS) {
            Appointment match = null;
            for (Appointment a : appointments) {
                if (a.isBooked() && a.getDoctor() == d
                        && a.getDate().equals(date) && a.getSlot().equals(slot)) {
                    match = a;
                    break;
                }
            }
            if (match == null) {
                System.out.println(slot + " -> FREE");
            } else {
                bookedCount++;
                System.out.println(slot + " -> " + match.getPatient().getName()
                        + " (" + match.getPatient().getProblem() + ") [" + match.getAppointmentId() + "]");
            }
        }
        System.out.println("Total booked: " + bookedCount);
    }
}
