package service;

import model.Patient;
import model.VitalSigns;

public class DataProcessor {

    public boolean isAbnormal(VitalSigns vs) {
        return vs.getHeartRate() > 100 || vs.getTemperature() > 37.5;
    }

    public void updatePatientData(Patient patient, VitalSigns vs) {
        patient.getVitalSigns().update(
                vs.getHeartRate(),
                vs.getBloodPressure(),
                vs.getTemperature()
        );
    }
}

