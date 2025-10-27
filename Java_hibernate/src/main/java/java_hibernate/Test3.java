package java_hibernate;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test3 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		
		Student s1= new Student();
		s1.setId(1);
		s1.setName("abc");
		s1.setEmail("abc@123");
		
		Student s2=new Student();
		s2.setId(2);
		s2.setName("xyz");
		s2.setEmail("xyz@123");
		
		Course c1=new Course();
		c1.setId(1);
		c1.setCoursename("java");
		c1.setDuration(60);
		
		Course c2=new Course();
		c2.setId(2);
		c2.setCoursename("javascript");
		c2.setDuration(30);
		
		List<Course> c=new ArrayList();
		c.add(c1);
		c.add(c2);
		
		s1.setCourse(c);
		s2.setCourse(c);
		em.persist(c1);
		em.persist(c2);
		em.persist(s1);
		em.persist(s2);
		et.commit();

	}

}
