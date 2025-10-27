package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Fetchtest1 {

	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		
		Bank b=em.find(Bank.class, 1);
		if(b!=null) {
			List<Account> a= b.getAcc();
		for (Account acc : a) {
			System.out.println(acc.getAccId());
			System.out.println(acc.getBalance());
			System.out.println(acc.getName());
			System.out.println("------------------------");
		}	
		}
		

	}

}
