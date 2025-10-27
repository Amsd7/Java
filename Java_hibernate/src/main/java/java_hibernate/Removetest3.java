package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Removetest3 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Student s=em.find(Student.class, 1);
		if(s!=null) {
			s.setCourse(null);
			Course c=em.find(Course.class, 1);
			em.remove(c);
			et.commit();
			
			}
		}
	}
