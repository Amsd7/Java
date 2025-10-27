package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Fetchtablehibernate {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Query q=em.createQuery("Select s from Hibernate1 s");
		List<Hibernate1> st=q.getResultList();
		et.commit();
		for(Hibernate1 h:st) {
			System.out.println(h.getId());
			System.out.println(h.getName());
		}

	}
	}