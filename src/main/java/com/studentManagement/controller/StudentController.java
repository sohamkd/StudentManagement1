package com.studentManagement.controller;

import com.studentManagement.dtos.ApiResponse;
import com.studentManagement.dtos.PageableResponse;
import com.studentManagement.dtos.StudentDto;
import com.studentManagement.service.StudentService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@Slf4j
@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody StudentDto studentDto)
    {
        StudentDto student = studentService.createStudent(studentDto);

        return new ResponseEntity<>(student, HttpStatus.CREATED);
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<StudentDto> updateStudent(@Valid @RequestBody StudentDto studentDto,@PathVariable String studentId)
    {
        StudentDto updateStudent = studentService.updateStudent(studentDto, studentId);
        return new ResponseEntity<>(updateStudent,HttpStatus.OK);
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<ApiResponse> deleteStudent(@PathVariable String studentId)
    {
        studentService.deleteStudent(studentId);

        ApiResponse response=ApiResponse.builder().message("Student deleted successfully").success(true).status(HttpStatus.OK).build();
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentDto> getSingleStudent(@PathVariable String studentId)
    {
        StudentDto singleStudent = studentService.getSingleStudent(studentId);
        return new ResponseEntity<>(singleStudent,HttpStatus.OK);
    }


    @GetMapping
    public ResponseEntity<PageableResponse<StudentDto>> getAllStudents(@RequestParam(value = "pageNumber",defaultValue ="0",required = false) int pageNumber,
                                                           @RequestParam(value = "pageSize",defaultValue ="3",required = false) int pageSize,
                                                           @RequestParam(value = "sortDir",defaultValue ="asc",required = false) String sortDir,
                                                           @RequestParam(value = "sortBy",defaultValue ="name",required = false) String sortBy)
    {
        PageableResponse<StudentDto> allStudents = studentService.getAllStudents(pageNumber,pageSize,sortBy,sortDir);
        return new ResponseEntity<>(allStudents,HttpStatus.OK);
    }
}
