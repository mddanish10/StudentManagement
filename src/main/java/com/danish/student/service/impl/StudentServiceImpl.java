package com.danish.student.service.impl;

import com.danish.student.dto.AddStudentRequestDto;
import com.danish.student.dto.StudentDto;
import com.danish.student.entity.StudentEntity;
import com.danish.student.repository.StudentRepository;
import com.danish.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {

       List<StudentEntity> students=studentRepository.findAll();
       List<StudentDto> listofstudentdto= students.stream().map(student->new StudentDto(student.getId(),student.getName(),student.getEmail())
               ).toList();
        return listofstudentdto;
    }

    @Override
    public StudentDto getStudentByID(Long id) {
        StudentEntity studententity = studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found with given Id"));
        return modelMapper.map(studententity,StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        StudentEntity studentEntity = modelMapper.map(addStudentRequestDto, StudentEntity.class);

       StudentEntity student= studentRepository.save(studentEntity);
     return   modelMapper.map(student,StudentDto.class);

    }

    @Override
    public void deleteById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("student does exist by id");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        StudentEntity studententity = studentRepository.findById(id).
                orElseThrow(()->new IllegalArgumentException("Student not found with given Id"));
        modelMapper.map(addStudentRequestDto,studententity);
        studententity = studentRepository.save(studententity);

        return modelMapper.map(studententity,StudentDto.class);
    }

    @Override
    public StudentDto updateNewStudent(Long id, Map<String, Object> updates) {
        StudentEntity studententity = studentRepository.findById(id).
                orElseThrow(()->new IllegalArgumentException("Student not found with given Id " + id));
           updates.forEach((field,value)->
           {
               switch (field){
                   case "name":
                   studententity.setName((String)value);
                   break;
                   case "email":
                       studententity.setEmail((String)value);
                       break;
                   default :
                       throw new IllegalArgumentException("filed not supported");
               }
           });
           StudentEntity students =studentRepository.save(studententity);
            return modelMapper.map(students,StudentDto.class);
    }
}
