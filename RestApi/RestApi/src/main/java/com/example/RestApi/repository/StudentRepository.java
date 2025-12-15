package com.example.RestApi.repository;

import com.example.RestApi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//A Repository is an interface used to interact with the database.
//This is where you extend jparepo so that you can do query
@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
