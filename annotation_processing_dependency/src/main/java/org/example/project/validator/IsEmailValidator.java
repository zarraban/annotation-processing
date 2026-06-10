package org.example.project.validator;


import org.example.project.annotation.IsEmail;

import java.lang.reflect.Field;
import java.util.regex.Pattern;

public class IsEmailValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    public static void validate(Object object){

        if(object == null){
            return;
        }

        Class<?> objClass = object.getClass();

        Field[] classFields = objClass.getDeclaredFields();

        for (Field classField : classFields) {
            if(classField.isAnnotationPresent(IsEmail.class)){
                try{
                    classField.setAccessible(true);
                    Object val = classField.get(object);

                    if(val!=null){
                        String emailToTest = val.toString();

                        if(!EMAIL_PATTERN.matcher(emailToTest).matches()){
                            throw new IllegalArgumentException(
                                    String.format("Field '%s' ini class '%s' has incorrect email format: %s",
                                            classField.getName(), objClass.getSimpleName(), emailToTest)
                            );
                        }
                    }
                } catch (IllegalAccessException e){
                    throw new RuntimeException("Error while accessing via reflection API!");
                }
            }
        }
    }
}
