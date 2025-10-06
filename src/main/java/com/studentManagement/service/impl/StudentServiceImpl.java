package com.studentManagement.service.impl;

import com.studentManagement.Helper.Helper;
import com.studentManagement.dtos.PageableResponse;
import com.studentManagement.dtos.StudentDto;
import com.studentManagement.entity.Student;
import com.studentManagement.repository.StudentRepository;
import com.studentManagement.service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public StudentDto createStudent(StudentDto studentDto) {

        String studentId= UUID.randomUUID().toString();
        studentDto.setStud_id(studentId);
        Student student = modelMapper.map(studentDto, Student.class);

        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentDto.class);
    }

    @Override
    public StudentDto updateStudent(StudentDto studentDto, String student_id) {

        Student student1 = studentRepository.findById(student_id).orElseThrow(() -> new RuntimeException("Student with given id not found"));
        student1.setName(studentDto.getName());
        student1.setAge(studentDto.getAge());
        Student savedStudent = studentRepository.save(student1);

        return modelMapper.map(savedStudent, StudentDto.class);
    }

    @Override
    public void deleteStudent(String studentId) {
        Student student1 = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student with given id not found"));

        studentRepository.delete(student1);
    }

    @Override
    public StudentDto getSingleStudent(String studentId) {

        Student student1 = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student with given id not found"));

        return modelMapper.map(student1, StudentDto.class);
    }

    @Override
    public PageableResponse<StudentDto> getAllStudents(int pageNumber, int pageSize, String sortBy, String sortDir) {

        Sort sort= (sortDir.equalsIgnoreCase("asc")) ? (Sort.by(sortBy).ascending()) : (Sort.by(sortBy).descending());
        Pageable pageable= PageRequest.of(pageNumber,pageSize,sort);

        Page<Student> page = studentRepository.findAll(pageable);
        PageableResponse<StudentDto> pageableResponse = Helper.getPageableResponse(page, StudentDto.class);

        return pageableResponse;
    }
}
