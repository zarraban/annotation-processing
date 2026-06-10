package org.example.project.generated;

                import org.example.project.validator.IsEmailValidator;

                public class EmployeeDto {
              private java.lang.String employeeName;
  @org.example.project.annotation.IsEmail 
   private java.lang.String employeeEmail;

           public EmployeeDto(java.lang.String employeeName, java.lang.String employeeEmail){
                   this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;

           IsEmailValidator.validate(this);
           }
           }
