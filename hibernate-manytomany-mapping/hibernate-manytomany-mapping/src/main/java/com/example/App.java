package com.example;

import com.example.model.Course;
import com.example.model.Student;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class App {

    public static void main(String[] args) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        Transaction tx = session.beginTransaction();

        Student s1 = new Student("Rahul");
        Student s2 = new Student("Aman");

        Course c1 = new Course("Java");

        c1.getStudents().add(s1);
        c1.getStudents().add(s2);

        session.persist(c1);

        tx.commit();

        session.close();

        System.out.println("Data Saved Successfully");
    }
}