package com.example.RestApi.service;

import com.example.RestApi.dto.AddStudentRequestDto;
import com.example.RestApi.dto.StudentDto;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Map;

// we  use the services to write business logic and which acts as the middle man
// so that the presentaion layer cannot directly access the data from the persistent layer

//here we are declaring methods in interface which would be implemented in another package
public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}
