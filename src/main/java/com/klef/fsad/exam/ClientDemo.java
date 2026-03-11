package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory factory =
new Configuration().configure().buildSessionFactory();

Session session = factory.openSession();

Transaction tx = session.beginTransaction();

Library lib = new Library();

lib.setName("Java Programming");
lib.setDescription("Programming Book");
lib.setDate(new Date());
lib.setStatus("Available");

session.save(lib);

tx.commit();

System.out.println("Record Inserted");

int id = lib.getId();   // get generated id

session.close();

Session session2 = factory.openSession();
Transaction tx2 = session2.beginTransaction();

Library l = session2.get(Library.class,id);

if(l!=null)
{
session2.delete(l);
System.out.println("Record Deleted Successfully");
}

tx2.commit();
session2.close();

factory.close();
}
}