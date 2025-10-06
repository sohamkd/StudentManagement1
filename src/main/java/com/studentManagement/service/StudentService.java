package com.studentManagement.service;

import com.studentManagement.dtos.PageableResponse;
import com.studentManagement.dtos.StudentDto;



public interface StudentService {

    StudentDto createStudent(StudentDto studentDto);

    StudentDto updateStudent(StudentDto studentDto,String student_id);

    void deleteStudent(String studentId);

    StudentDto getSingleStudent(String studentId);

    PageableResponse<StudentDto> getAllStudents(int pageNumber, int pageSize, String sortBy, String sortDir);

}
