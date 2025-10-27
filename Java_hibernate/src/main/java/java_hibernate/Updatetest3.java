package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Updatetest3 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Student s=em.find(Student.class, 1);
		if(s!=null) {
			List<Course> c=s.getCourse();
			for (Course course : c) {
				if(course.getId()==1) {
					
				
				course.setCoursename("python");
				
				em.merge(course);
				}
				
				
			}
			
			em.merge(s);
			}
		et.commit();
			

	}

}
