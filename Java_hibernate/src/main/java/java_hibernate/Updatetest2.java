package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Updatetest2 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		et.begin();
		Review r=em.find(Review.class, 1);
		if(r!=null) {
			Product p=r.getPro();
			p.setName("Mobile");
			p.setPrice(20000.23);
			em.merge(p);
		}
		et.commit();

	}

}
