package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Fetchhibernate {

	public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	et.begin();
	Hibernate1 h=em.find(Hibernate1.class, 1);
	et.commit();
	if(h!=null) {
		System.out.println("id"+ h.getId());
	}
	else {
		System.out.println("not found");
	}
	}

}
