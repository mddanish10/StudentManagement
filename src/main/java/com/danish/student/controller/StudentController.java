package com.danish.student.controller;

import com.danish.student.dto.AddStudentRequestDto;
import com.danish.student.dto.StudentDto;

import com.danish.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class StudentController {


    private final StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<List<StudentDto>> getStudents() {
        return ResponseEntity.ok(studentService.getAllStudents()) ;
    }
  //byid
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentByID(id));
    }
   //post
    @PostMapping("/students")
    public ResponseEntity<StudentDto> createStudent(@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createNewStudent(addStudentRequestDto));

    }


    //delete
    @DeleteMapping("/student/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();

    }

    //push
    @PutMapping("/student/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable Long id,@RequestBody AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,addStudentRequestDto));
    }

    //patch
    @PatchMapping("student/{id}")
    public ResponseEntity<StudentDto> updateNewStudent(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateNewStudent(id,updates));

    }
}
