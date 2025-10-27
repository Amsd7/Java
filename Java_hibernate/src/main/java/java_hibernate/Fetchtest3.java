package java_hibernate;

import java.util.List;

import org.hibernate.internal.build.AllowSysOut;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Fetchtest3 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Student s=em.find(Student.class, 1);
		if(s!=null) {
			System.out.println(s.getName());
			List<Course> c=s.getCourse();
			
			for (Course course : c) {
				System.out.println(course.getCoursename());
				System.out.println(course.getDuration());
			}
		}
et.commit();
	}

}
