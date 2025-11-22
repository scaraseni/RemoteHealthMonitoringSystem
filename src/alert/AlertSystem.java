package alert;

import model.Patient;
import model.Doctor;

public class AlertSystem {

    public void sendAlert(Patient patient, Doctor doctor, String message) {
        Alert alert = new Alert(message, "HIGH");
        System.out.println("ALERT for patient: " + patient.getName());
        System.out.println("Doctor notified: " + doctor.getName());
        System.out.println("Message: " + alert.getMessage());
    }
}


