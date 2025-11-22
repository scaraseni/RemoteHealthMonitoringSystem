package service;

import model.Doctor;

public class RecommendationService {

    public String getRecommendation(Patient patient) {

        if (patient.getVitalSigns().getTemperature() > 37.5) {
            return "Patient needs rest and hydration.";
        }

        if (patient.getVitalSigns().getHeartRate() > 100) {
            return "Patient should avoid physical activity.";
        }

        return "Patient is stable.";
    }
}
