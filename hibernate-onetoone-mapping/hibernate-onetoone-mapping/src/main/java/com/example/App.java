package com.example;

import com.example.model.ReportCard;
import com.example.model.Student;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        // Parent object
        Student s = new Student("Niti");

        // Child object
        ReportCard rc = new ReportCard(56.0);

        // Association
        s.setReportcard(rc);

        // Save parent
        session.persist(s);

        tx.commit();

        System.out.println("Transaction Committed");

        System.out.println(s);

        HibernateUtil.close();
    }
}