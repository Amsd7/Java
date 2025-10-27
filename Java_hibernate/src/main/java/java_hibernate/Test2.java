package java_hibernate;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test2 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Review r1=new Review();
		r1.setId(1);
		r1.setReview("good");
		
		Review r2=new Review();
		r2.setId(2);
		r2.setReview("neutral");
		
		Review r3=new Review();
		r3.setId(3);
		r3.setReview("bad");
		
		Product p=new Product();
		p.setId(1);
		p.setName("Laptop");
		p.setPrice(50000.67);
		
		List<Review> r=new ArrayList();
		r.add(r1);
		r.add(r2);
		r.add(r3);
		
		r1.setPro(p);
		r2.setPro(p);
		r3.setPro(p);
		
		et.begin();
		em.persist(r1);
		em.persist(r2);
		em.persist(r3);
		em.persist(p);
		et.commit();
	}

}
