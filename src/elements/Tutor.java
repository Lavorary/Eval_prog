package elements;

import java.time.LocalDate;

public class Tutor extends AbstractPerson{
    private String RelationshipDescri;

    public Tutor(int id, String lastName, String firstName, LocalDate birthDate,
                 String email, String phoneNumber, String RelationshipDescri) {
        super(id, lastName, firstName, birthDate, email, phoneNumber);
        this.RelationshipDescri = RelationshipDescri;
    }

    public String getRelationshipDescri() {
        return RelationshipDescri;
    }


}
