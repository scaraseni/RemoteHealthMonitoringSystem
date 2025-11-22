import model.*;
import service.*;
import alert.*;

public class Main {
    public static void main(String[] args) {

        Patient patient = new Patient("John", 45);
        Doctor doctor = new Doctor("Dr. Smith");

        WearableDevice device = new WearableDevice();
        DataProcessor processor = new DataProcessor();
        RecommendationService recService = new RecommendationService();
        AlertSystem alertSystem = new AlertSystem();

        VitalSigns newData = device.measure();
        processor.updatePatientData(patient, newData);

        if (processor.isAbnormal(patient.getVitalSigns())) {
            alertSystem.sendAlert(patient, doctor, "Abnormal vital signs detected!");
        }

        System.out.println("Recommendation: " + recService.getRecommendation(patient));
    }
}
