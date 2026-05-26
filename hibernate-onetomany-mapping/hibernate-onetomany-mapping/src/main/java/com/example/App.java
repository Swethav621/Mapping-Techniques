package com.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.model.Course;
import com.example.model.ReportCard;
import com.example.model.Student;
import com.example.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        // Open Session
        Session session =
                HibernateUtil.getSessionFactory().openSession();

        // Begin Transaction
        Transaction tx = session.beginTransaction();

        // Student 1
        Student s1 = new Student("Niti");

        s1.addCourse(new Course("Java"));
        s1.addCourse(new Course("PD"));

        ReportCard rc1 = new ReportCard(450);
        s1.setReportcard(rc1);

        // Student 2
        Student s2 = new Student("Rahul");

        s2.addCourse(new Course("Spring"));
        s2.addCourse(new Course("Hibernate"));

        ReportCard rc2 = new ReportCard(500);
        s2.setReportcard(rc2);

        // Student 3
        Student s3 = new Student("Amit");

        s3.addCourse(new Course("React"));
        s3.addCourse(new Course("JavaScript"));

        ReportCard rc3 = new ReportCard(420);
        s3.setReportcard(rc3);

        // Persist Students
        session.persist(s1);
        session.persist(s2);
        session.persist(s3);

        // Commit Transaction
        tx.commit();

        session.close();

        // Fetch Data
        Session getSession =
                HibernateUtil.getSessionFactory().openSession();

        Student stud = getSession.get(Student.class, 1L);

        System.out.println("Student Details : " + stud.getName());

        for (Course c : stud.getCourses()) {
            System.out.println("Courses enrolled for : " + c.getTitle());
        }

        System.out.println("Done Fetching Courses");

        getSession.close();

        HibernateUtil.close();
    }
}