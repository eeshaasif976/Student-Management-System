package projects.listofstudentsmanagamentsystem;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import projects.listofstudentsmanagamentsystem.Model.Student;
import projects.listofstudentsmanagamentsystem.Repository.StudentRepository;

@SpringBootApplication
public class ListOfStudentsManagamentSystemApplication  {

    public static void main(String[] args) {
        SpringApplication.run(ListOfStudentsManagamentSystemApplication.class, args);
    }
//    implements CommandLineRunner
//    private final StudentRepository studentRepository;
//
//    public ListOfStudentsManagamentSystemApplication(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        Student student1 = new Student("Amir", "Hameed", "amirHameed@gmail.com");
//        studentRepository.save(student1);
//
//        Student student2 = new Student("Haya", "Hameed", "hayaHameed@gmail.com");
//        studentRepository.save(student2);
//    }
}
