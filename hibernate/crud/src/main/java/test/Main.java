package test;

import bean.Address;
import bean.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Date;
import java.util.List;


public class Main {

    public static void main(String[] args) throws IOException {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();


        Session session = factory.openSession();
        session.beginTransaction();
        session.persist(new Student(10, "Bramha", "Nanded"));

        Address ad=new Address();
        ad.setStreet("street1 ");
        ad.setCity("Nanded");
        ad.setOpen(true);
        ad.setAddedDate(new Date());
        ad.setX(1234.234);
        // Reading image
        FileInputStream fis=new FileInputStream("src/main/resources/diya.jpg");
        byte[] data=new byte[fis.available()];
        fis.read(data);
        System.out.println("Img added");
        ad.setImage(data);

        session.beginTransaction();
        session.persist(ad);
        session.getTransaction().commit();
        session.close();


        session = factory.openSession();
        Student s = session.load(Student.class, 10);
        System.out.println("READ: " + s);
        session.close();

        session = factory.openSession();
        List<Student> list = session.createQuery("FROM Student", Student.class).list();
        list.forEach(st -> System.out.println("ALL: " + st));
        session.close();

        session = factory.openSession();
        session.beginTransaction();
        s = session.get(Student.class, 10);
        s.setCity("Pune");
        session.getTransaction().commit();
        System.out.println("UPDATED");
        session.close();

        session = factory.openSession();
        session.beginTransaction();
        s = session.get(Student.class, 10);
        session.remove(s);
        session.getTransaction().commit();
        System.out.println("DELETED");
        session.close();

    }
}
