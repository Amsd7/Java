package java_hibernate;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Updatetest1 {

	public static void main(String[] args) {
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		et.begin();
		Bank b=em.find(Bank.class, 1);
		if(b!=null) {
			List<Account> a=b.getAcc();
			for (Account acc : a) {
				if(acc.getName().equals("Account3")) {
					acc.setName("Account4");
				}
				em.merge(acc);
				
			}
			et.commit();
		}
	}

}
