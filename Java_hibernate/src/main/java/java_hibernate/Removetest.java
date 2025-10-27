package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Removetest {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et= em.getTransaction();
		et.begin();
		Car c=em.find(Car.class,3);
		if(c!=null) {
			em.remove(c);
		}else
		{
			System.out.println("not found");
		}
		et.commit();
				}

}
