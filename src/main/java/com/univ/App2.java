package com.univ;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;


public class App2 {
    public static void main(String[] args) {
    	AlianName an = new AlianName();
    	an.setFname("abs");
    	an.setLname("sh");
    	an.setMname("mno");
    	
        Alian telusko = new Alian();
        telusko.setAid(101);
        telusko.setAname(an);
        telusko.setColor("Green");

        Configuration con = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Alian.class);

        ServiceRegistry reg = new StandardServiceRegistryBuilder()
        	    .applySettings(con.getProperties())
        	    .build();


        SessionFactory sf = con.buildSessionFactory(reg);
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        session.save(telusko);
        tx.commit();

        System.out.println(telusko);
    }
}