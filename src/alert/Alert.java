package alert;

public class Alert {
    private String message;
    private String severity;

    public Alert(String message, String severity) {
        this.message = message;
        this.severity = severity;
    }

    public String getMessage() {
        return message;
    }

    public String getSeverity() {
        return severity;
    }
}


