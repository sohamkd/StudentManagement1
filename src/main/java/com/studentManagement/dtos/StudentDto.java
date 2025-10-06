package com.studentManagement.dtos;

import jakarta.persistence.Id;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentDto {

    private String stud_id;

    @Size(min = 3,max = 25,message = "Name must be at least 3 characters")
    private String name;

    private int age;
}
