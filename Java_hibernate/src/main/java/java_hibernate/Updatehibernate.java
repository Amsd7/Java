package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Updatehibernate {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Hibernate1 h=em.find(Hibernate1.class, 1);
		if(h!=null) {
			h.setName("akanksha");
			em.merge(h);
			System.out.println("name"+ h.getName());
			et.commit();
		}
		else {
			System.out.println("not found");
	
	}
	}
}
