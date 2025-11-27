package elements;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Grade {
    private Student student;
    private Exams exam;
    private List<Grade> history;

    public Grade(Student student, Exams exam) {
        this.student = student;
        this.exam = exam;
        this.history = new ArrayList<>();
    }
}
