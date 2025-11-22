package model;

public class Patient {
    private String name;
    private int age;
    private VitalSigns vitalSigns;

    public Patient(String name, int age) {
        this.name = name;
        this.age = age;
        this.vitalSigns = new VitalSigns();
    }

    public String getName() {
        return name;
    }

    public VitalSigns getVitalSigns() {
        return vitalSigns;
    }
}
