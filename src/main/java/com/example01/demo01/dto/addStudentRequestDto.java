package com.example01.demo01.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Data;


@Data
//@AllArgsConstructor
//@NoArgsConstructor
public class addStudentRequestDto {

        @NotNull(message = "required filed")
        @Size(min = 3,max=100,message = "fill between 3 to 100")
        private String name;

        @Pattern( regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
                message = "Enter a Valid email"
        )
        @NotNull(message = "it is required field")
        private String email;

        @NotNull(message = "give your age")
        private int age;

}
