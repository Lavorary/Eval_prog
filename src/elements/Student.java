package elements;

import java.time.LocalDate;

public class Student extends AbstractPerson{
    private String group;
    private Tutor tutor;

    public Student(int id, String lastName, String firstName, LocalDate birthDate,
                   String email, String phoneNumber, String group, Tutor tutor) {
        super(id, lastName, firstName, birthDate, email, phoneNumber);
        this.group = group;
        this.tutor = tutor;
    }

    public String getGroup() {
        return group;
    }
    public void setGroup(String group) {
        this.group = group;
    }
    public Tutor getTutor() {
        return tutor;
    }
    public void setTutor(Tutor tutor) {
        this.tutor = tutor;
    }
    @Override
    public String toString() {
        return "Student{" + "group= " + group + ", tutor= " + tutor + '}';
    }
}
