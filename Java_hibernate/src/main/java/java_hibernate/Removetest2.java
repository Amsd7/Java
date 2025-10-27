package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Removetest2 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Product p=em.find(Product.class, 1);
		if(p!=null) {
			List<Review> review=em.createQuery("Select rev from Review rev where rev.pro=:pro1",Review.class)
					.setParameter("pro1",p)
					.getResultList();
			for(Review review1:review) {
				em.remove(review1);
			}
		em.remove(p);
		et.commit();
		System.out.println("product and reviews removed");
	}
	else
	{
		System.out.println("product removed");
	}
}
}
