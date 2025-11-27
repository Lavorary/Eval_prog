package elements;

public class Cours {
    private int id;
    private String label;
    private int credits;
    private Teachers teacher;

    public Cours(int id, String label, int credits, Teachers teacher) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.teacher = teacher;
    }

    public int getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public int getCredits() {
        return credits;
    }

    public Teachers getTeacher() {
        return teacher;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setTeacher(Teachers teacher) {
        this.teacher = teacher;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }
}
