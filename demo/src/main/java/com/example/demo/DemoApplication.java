package com.example.demo;

import com.example.demo.dao.StudentRepository;
import com.example.demo.entities.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
        StudentRepository studentRepository = context.getBean(StudentRepository.class);

        //create object
        //Student s1=new Student();
        //s1.setEmail("bramha@email.com");
        //s1.setName("Bramha");
        //s1.setMarks(90);

        //Student s2=new Student();
        //s2.setEmail("xyz@email.com");
        //s2.setName("XYZ");
        //s2.setMarks(92);

        //Student res = studentRepository.save(s1);
        //Iterable<Student> res = studentRepository.saveAll(List.of(s1,s2));
        //res.forEach(System.out::println);
        //System.out.println(res);


        //search object
        Optional<Student> optional = studentRepository.findById(1);
        Student s = optional.get();
        System.out.println(s);
        //update object
        s.setMarks(95);
        Student res = studentRepository.save(s);
        System.out.println(res);

        //findall
        Iterable<Student> itr = studentRepository.findAll();
        Iterator<Student> iterator = itr.iterator();

        while(iterator.hasNext())
        {
            Student user=iterator.next();
            System.out.println(user);
        }

        //delete
        //studentRepository.deleteById(2);
        //System.out.println("Deleted");


        //derived custom query
        List<Student> lst = studentRepository.findByName("Bramha");
        lst.forEach(System.out::println);
    }

}
