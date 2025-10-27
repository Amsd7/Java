package java_hibernate;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Fetchtest {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		
		Car c=em.find(Car.class,1);
		if(c!=null) {
			 Engine e=c.getEng();	
			 
			 System.out.println(e.getCc());
			 
		}
		et.begin();
		

	}

}
