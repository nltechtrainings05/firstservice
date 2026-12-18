package org.nltechtrainings.streamapi;

import java.util.Optional;

public class StudentService {

    public Optional<Student> findStudent(int id) {
        if(id==101){
            return Optional.of(new Student("NLTech", 25));
        }
        return Optional.empty();
    }

    public static void main(String[] args) {

        StudentService service = new StudentService();

        Optional<Student> student = service.findStudent(101);

        if(student.isPresent()){
            System.out.println(student.get().getName());
        }
    }

}
