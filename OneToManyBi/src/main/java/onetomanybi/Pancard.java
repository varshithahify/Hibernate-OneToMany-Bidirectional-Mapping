package onetomanybi;



import javax.persistence.*;

@Entity
public class Pancard {

    @Id
    private int pan_id;

    private String department;

    @ManyToOne
    @JoinColumn(name = "person_id")
    private Person person;

    // Getters & Setters

    public int getPan_id() { return pan_id; }
    public void setPan_id(int pan_id) { this.pan_id = pan_id; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
}
