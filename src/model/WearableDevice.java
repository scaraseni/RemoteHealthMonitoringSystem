package model;

public class WearableDevice {
    public VitalSigns measure() {
        VitalSigns vs = new VitalSigns();
        vs.update(120, 80, 37.2);
        return vs;
    }
}

