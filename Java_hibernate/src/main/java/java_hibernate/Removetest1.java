package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

//
//import java.util.List;
//
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.EntityTransaction;
//import jakarta.persistence.Persistence;
//
//public class Removetest1 {
//
//	public static void main(String[] args) {
//		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
//		EntityManager em=emf.createEntityManager();
//		EntityTransaction et=em.getTransaction();
//		et.begin();
//		Bank b=em.find(Bank.class, 1);
//		Account acc=em.find(Account.class,1);
//		if(b!=null && acc!=null) {
//			List<Account> a=b.getAcc();
//			a.remove(acc);
//			em.remove(acc);
//			em.merge(b);
//			
//		}
//				
//			
//		
//		et.commit();
//	}
//
//}
public class Removetest1 {
	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Bank b=em.find(Bank.class, 1);
		Account acc=em.find(Account.class, 2);
		if(b!=null&&acc!=null) {
			List<Account> a=b.getAcc();
			a.remove(acc);
			em.remove(acc);
			em.merge(b);
		}
		et.commit();
	}
}
