package com.example.RestApi.controller;

import com.example.RestApi.dto.AddStudentRequestDto;
import com.example.RestApi.dto.StudentDto;
import com.example.RestApi.repository.StudentRepository;
import com.example.RestApi.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//we would never want access to entity and repository from controller

//controller code is responsible for handling HTTP requests,
//        processing inputs, and returning responses (HTML, JSON, etc.).

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

  //  private final StudentRepository studentRepository ;
    //this was used to directly access the persistant layer
    // from the presentation layer which is not safe

//    public StudentController(StudentService studentService, StudentRepository studentRepository) {
//        this.studentService = studentService;
//        this.studentRepository = studentRepository;
//    }  these constructors don't need to be made as annotation is already applied

    @GetMapping
    public ResponseEntity<List<StudentDto>> getStudents ()
    {
//        return studentRepository.findAll();   this was used to directly access the persistant layer
        // from the presentation layer which is not safe
        return ResponseEntity.ok(studentService.getAllStudents());

    }


    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> createNewStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,
                                                    @RequestBody AddStudentRequestDto addStudentRequestDto) {
        return ResponseEntity.ok(studentService.updateStudent(id, addStudentRequestDto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updatePartialStudent(@PathVariable Long id,
                                                           @RequestBody Map<String, Object> updates) {
        return ResponseEntity.ok(studentService.updatePartialStudent(id, updates));
    }




}
