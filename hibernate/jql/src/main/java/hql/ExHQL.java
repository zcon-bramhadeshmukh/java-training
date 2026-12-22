package hql;

import bean.Student;
import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class ExHQL {
    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        //HQL
        String query = "from Student as s where s.city=:c and s.name=:n";
        Query q = session.createQuery(query);
        q.setParameter("c","Nanded");
        q.setParameter("n","" + "Bramha");

        //single o/p

        //multiple- o/p
        List<Student> list = q.getResultList();
        for (Student s:list){
            System.out.println(s.getName()+" "+s.getId());
        }

        //delete
        Transaction tx = session.beginTransaction();
        String del = "delete from Student s where s.city=:c";
        Query q2 = session.createQuery(del);
        q2.setParameter("c", "Nanded");
        int r = q2.executeUpdate();
        System.out.println("Deleted");
        System.out.println(r);
        tx.rollback();

        //update
        Transaction tx1 = session.beginTransaction();
        String up = "update Student set city =:c where name=:n";
        Query q3 = session.createQuery(up);
        q3.setParameter("c", "Pune");
        q3.setParameter("n", "Bramha");
        int u = q3.executeUpdate();
        System.out.println("Updated");
        System.out.println(u);
        tx.commit();

        //join
        //Query q3 = session.createQuery("select q.question, a.answer from Question as q inner join q.answers as a ");
        //List<Student> list3 = q3.getResultList();         System.out.println(list3);




        factory.close();
    }
}
