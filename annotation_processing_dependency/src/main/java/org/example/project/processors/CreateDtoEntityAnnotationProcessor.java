package org.example.project.processors;


import org.example.project.annotation.CreateDtoEntity;
import org.example.project.annotation.IsEmail;

import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.RoundEnvironment;
import javax.annotation.processing.SupportedAnnotationTypes;
import javax.annotation.processing.SupportedSourceVersion;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.TypeElement;
import javax.tools.Diagnostic;
import javax.tools.JavaFileObject;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


@SupportedAnnotationTypes({"org.example.project.annotation.CreateDtoEntity"})
@SupportedSourceVersion(SourceVersion.RELEASE_21)
public class CreateDtoEntityAnnotationProcessor extends AbstractProcessor {
    @Override
    public boolean process(Set<? extends TypeElement> annotations, RoundEnvironment roundEnv) {
        for (Element element : roundEnv.getElementsAnnotatedWith(CreateDtoEntity.class)) {

            if(element.getKind() != ElementKind.CLASS){
                continue;
            }
            List<String> fieldDeclarations = new ArrayList<>();

            List<String> constructorParams = new ArrayList<>();
            List<String> constructorAssignments = new ArrayList<>();

            String className = element.getSimpleName().toString();

            String dtoClassName = className+"Dto";

            for (Element e : element.getEnclosedElements()) {
                if(e.getKind() == ElementKind.FIELD){
                    String fieldName = e.getSimpleName().toString();
                    String fieldType = e.asType().toString();

                    String runtimeEmailAnnotation ="";

                    if(e.getAnnotation(IsEmail.class)!=null){
                        runtimeEmailAnnotation = "  @org.example.project.annotation.IsEmail \n";
                    }

                    fieldDeclarations.add(runtimeEmailAnnotation + "   private " + fieldType + " " + fieldName + ";");

                    constructorParams.add(fieldType + " " + fieldName);
                    constructorAssignments.add("        this." + fieldName + " = " + fieldName + ";");

                }
            }

            String joinedFields = String.join("\n", fieldDeclarations);
            String joinedConstructorParams = String.join(", ", constructorParams);
            String joinedConstructorAssignments = String.join("\n", constructorAssignments);


            String classContent = """
                    package org.example.project.generated;
                    
                                    import org.example.project.validator.IsEmailValidator;
                            
                                    public class %s {
                               %s
                               
                               public %s(%s){
                               %s
                               
                               IsEmailValidator.validate(this);
                               }
                               }
                    """.formatted(dtoClassName, joinedFields, dtoClassName, joinedConstructorParams, joinedConstructorAssignments);

            try{
                JavaFileObject createFile = processingEnv.getFiler().createSourceFile("org.example.project.generated."+dtoClassName);

                try(PrintWriter writer = new PrintWriter(createFile.openWriter())){
                    writer.print(classContent);
                }
            } catch (IOException e){
                processingEnv.getMessager().printMessage(Diagnostic.Kind.ERROR, e.getMessage());
            }
        }
        return true;
    }
}
