package projects.listofstudentsmanagamentsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import projects.listofstudentsmanagamentsystem.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
