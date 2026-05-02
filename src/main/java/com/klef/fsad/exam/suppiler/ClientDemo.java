package com.klef.fsad.exam.suppiler;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{
	public static void main(String[] args)
	{
		ClientDemo cd = new ClientDemo();
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter choice: 1. Add Supplier  2. Update Supplier");
		int choice = sc.nextInt();

		switch(choice)
		{
			case 1:
				cd.addSupplier();
				break;

			case 2:
				cd.updateSupplier();
				break;

			default:
				System.out.println("Invalid Choice");
		}

		sc.close();
	}

	// ✅ ADD SUPPLIER (no category)
	public void addSupplier()
	{
		Configuration cfg = new Configuration();
		cfg.configure("Hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Scanner sc = new Scanner(System.in);

		Supplier s = new Supplier();

		System.out.print("Enter Name: ");
		String name = sc.next();

		System.out.print("Enter Status: ");
		String status = sc.next();

		System.out.print("Enter Date: ");
		String date = sc.next();

		s.setName(name);
		s.setStatus(status);
		s.setDate(date);

		Transaction t = session.beginTransaction();

		session.persist(s);

		t.commit();

		System.out.println("Supplier Added Successfully");

		session.close();
		sf.close();
		sc.close();
	}

	// ✅ UPDATE SUPPLIER (no category)
	public void updateSupplier()
	{
		Configuration cfg = new Configuration();
		cfg.configure("Hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Supplier ID: ");
		int id = sc.nextInt();

		Supplier s = session.find(Supplier.class, id);

		if(s != null)
		{
			Transaction t = session.beginTransaction();

			System.out.print("Enter New Name: ");
			String name = sc.next();

			System.out.print("Enter New Status: ");
			String status = sc.next();

			System.out.print("Enter New Date: ");
			String date = sc.next();

			s.setName(name);
			s.setStatus(status);
			s.setDate(date);

			t.commit();

			System.out.println("Supplier Updated Successfully");
		}
		else
		{
			System.out.println("Supplier ID not found");
		}

		session.close();
		sf.close();
		sc.close();
	}
}