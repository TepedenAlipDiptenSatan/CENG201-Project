import java.time.Instant;
import java.util.Objects;

public class RegistrationRequest {
    // Kuyruga eklenen ders kayit istegi
    private int studentId;
    private String courseCode;
    private long requestTime;

    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = Objects.requireNonNull(courseCode);
        this.requestTime = requestTime;
    }

    public int getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return studentId + " | " + courseCode + " | " + Instant.ofEpochMilli(requestTime);
    }
}
