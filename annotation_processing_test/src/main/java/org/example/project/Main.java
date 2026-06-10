package org.example.project;


import org.example.project.generated.EmployeeDto;
import org.example.project.generated.PersonDto;

public class Main {
    public static void main(String[] args) {

        System.out.println("Creating PersonDto with correct email! ");
        PersonDto personDto = new PersonDto(1L, "TestName", "test@gmail.com");

        System.out.println("Creating EmployeeDto with correct email! ");
        EmployeeDto employeeDto = new EmployeeDto("Name", "emp@gmail.com");


        System.out.println("Creating PersonDto with incorrect email! ");
        PersonDto personDtoIncorrect = new PersonDto(1L, "TestName", "@gmail.com");




    }
}