package com.example.demo.dao;


import com.example.demo.entities.Student;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends CrudRepository<Student, Integer> {
    //derived custom queries
    public List<Student> findByName(String name);
    public  List<Student> findByNameAndEmail(String name, String email);
    //refer: https://docs.spring.io/spring-data/jpa/reference/repositories/query-keywords-reference.html for more info

    //JPQL query
    @Query("select u FROM Student u")
    public List<Student> getAllUser();
    @Query("select u From Student u WHERE u.name= :n")
    public List<Student> getUserByName(@Param("n") String name);

    //native query
    @Query(value="select *from student", nativeQuery = true)
    public List<Student> getStudents();

}

