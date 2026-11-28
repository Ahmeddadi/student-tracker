package esp.irt.student_tracker.model;

public class StudentErrorResponse {

    private int status;
    private String message;
    private long timeStamp;

    // Constructeur sans argument
    public StudentErrorResponse() {
    }

    // Constructeur avec arguments
    public StudentErrorResponse(int status, String message, long timeStamp) {
        this.status = status;
        this.message = message;
        this.timeStamp = timeStamp;
    }

    // Getter et Setter de status
    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    // Getter et Setter de message
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Getter et Setter de timeStamp
    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }
}