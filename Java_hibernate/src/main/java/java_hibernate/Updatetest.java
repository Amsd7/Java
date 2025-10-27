package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Updatetest {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Car c=em.find(Car.class,2);
		if(c!=null) {
			Engine e=c.getEng();
			e.setCc(3000);
			em.merge(e);
		}
		
		et.commit();
		}
	}
