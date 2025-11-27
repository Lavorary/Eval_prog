package elements;

import java.time.LocalDate;

public class Teachers extends AbstractPerson {
    private String firstName;
    private String lastName;
    private String speciality;

    public Teachers(int id, String lastName, String firstName, LocalDate birthDate,
                   String email, String phoneNumber, String speciality) {
        super(id, lastName, firstName, birthDate, email, phoneNumber);
        this.speciality = speciality;
    }
}
