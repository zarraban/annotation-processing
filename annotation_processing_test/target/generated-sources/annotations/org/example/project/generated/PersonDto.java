package org.example.project.generated;

                import org.example.project.validator.IsEmailValidator;

                public class PersonDto {
              private java.lang.Long id;
   private java.lang.String name;
  @org.example.project.annotation.IsEmail 
   private java.lang.String email;

           public PersonDto(java.lang.Long id, java.lang.String name, java.lang.String email){
                   this.id = id;
        this.name = name;
        this.email = email;

           IsEmailValidator.validate(this);
           }
           }
