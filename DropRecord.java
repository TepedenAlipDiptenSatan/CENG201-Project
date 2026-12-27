import java.time.Instant;
import java.util.Objects;

public class DropRecord {
    // Yignda saklanan dersi birakma kaydi
    private final int studentId;
    private final String courseCode;
    private final long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {
        this.studentId = studentId;
        this.courseCode = Objects.requireNonNull(courseCode);
        this.dropTime = dropTime;
    }

    @Override
    public String toString() {
        return studentId + " | " + courseCode + " | " + Instant.ofEpochMilli(dropTime);
    }
}
