package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		Car c=new Car();
		c.setId(3);
		c.setName("Car3");
		c.setPrice(210000);
		
		Engine e=new Engine();
		e.setId(3);
		e.setCc(2000);
		c.setEng(e);
		et.begin();
		em.persist(c);
		em.persist(e);
		et.commit();
	}

}
