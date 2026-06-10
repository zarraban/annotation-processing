package org.example.project.entity;

import org.example.project.annotation.CreateDtoEntity;
import org.example.project.annotation.IsEmail;

@CreateDtoEntity
public class Person {
    private Long id;

    private String name;

    @IsEmail
    private String email;
}
