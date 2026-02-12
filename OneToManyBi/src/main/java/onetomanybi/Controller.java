package onetomanybi;

import javax.persistence.*;
import java.util.Arrays;

public class Controller {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("dev");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Person p = new Person();
        p.setP_id(1);
        p.setName("Varsha");

        Pancard pan1 = new Pancard();
        pan1.setPan_id(101);
        pan1.setDepartment("IT");

        Pancard pan2 = new Pancard();
        pan2.setPan_id(102);
        pan2.setDepartment("Finance");

        // Linking both sides
        pan1.setPerson(p);
        pan2.setPerson(p);
        p.setPancards(Arrays.asList(pan1, pan2));

        et.begin();
        em.persist(p);
        em.persist(pan1);
        em.persist(pan2);
        et.commit();

        System.out.println("One-To-Many Bidirectional Mapping Done");
    }
}

