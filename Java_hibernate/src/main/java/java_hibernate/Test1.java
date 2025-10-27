package java_hibernate;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Test1 {

	public static void main(String[] args) {
		EntityManagerFactory emf=Persistence.createEntityManagerFactory("jpa-hibernate-mysql");
		EntityManager em=emf.createEntityManager();
		EntityTransaction et=em.getTransaction();
		Bank b=new Bank();
		b.setId(1);
		b.setName("Bank1");
		b.setIfsc("34252474H325");
		
		Account a=new Account();
		a.setAccId(1);
		a.setName("Acccount1");
		a.setBalance(23344.34);
		
		Account a1=new Account();
		a1.setAccId(2);
		a1.setName("Account2");
		a1.setBalance(43677.24);
		
		Account a2=new Account();
		a2.setAccId(3);
		a2.setName("Account3");
		a2.setBalance(54567.88);
		
		List<Account> al=new ArrayList();
		al.add(a);
		al.add(a1);
		al.add(a2);
		
		
		
		b.setAcc(al);
		et.begin();
		em.persist(b);
		em.persist(a1);
		em.persist(a2);
		em.persist(a);
		
		et.commit();

	}

}
