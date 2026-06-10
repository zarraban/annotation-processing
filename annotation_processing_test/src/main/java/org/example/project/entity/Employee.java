package org.example.project.entity;

import org.example.project.annotation.CreateDtoEntity;
import org.example.project.annotation.IsEmail;

@CreateDtoEntity
public class Employee {

    private String employeeName;

    @IsEmail
    private String employeeEmail;
}
