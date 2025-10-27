package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class HibernateMain {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
        EntityManager em=emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        
        Hibernate1 h=new Hibernate1();
        h.setId(2);
        h.setName("vidhi");
        et.begin();
        em.persist(h);
        et.commit();
        System.out.println("✅ Table created successfully! and added in table");
    }
}
