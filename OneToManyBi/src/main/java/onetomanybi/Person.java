package onetomanybi;



import javax.persistence.*;
import java.util.List;

@Entity
public class Person {

    @Id
    private int p_id;

    private String name;

    @OneToMany(mappedBy = "person")
    private List<Pancard> pancards;

    // Getters & Setters

    public int getP_id() { return p_id; }
    public void setP_id(int p_id) { this.p_id = p_id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Pancard> getPancards() { return pancards; }
    public void setPancards(List<Pancard> pancards) { this.pancards = pancards; }
}
