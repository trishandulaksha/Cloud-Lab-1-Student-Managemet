package com.cloudlab.cloud_lab_springapp.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StudentRequest(

    @NotBlank(message = "Full name is required")
    @Size(max = 120)
    String fullName,

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 150)
    String email,

    @NotBlank(message = "Course is required")
    @Size(max = 100)
    String course,

    @NotNull(message = "Year of study is required")
    @Min(value = 1, message = "Minimum year is 1")
    @Max(value = 6, message = "Maximum year is 6")
    Integer yearOfStudy

) {
}
