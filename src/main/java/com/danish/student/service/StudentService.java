package com.danish.student.service;

import com.danish.student.dto.AddStudentRequestDto;
import com.danish.student.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {

    public List<StudentDto> getAllStudents();

    StudentDto getStudentByID(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteById(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updateNewStudent(Long id, Map<String, Object> updates);
}
