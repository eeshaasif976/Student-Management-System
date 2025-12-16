package projects.listofstudentsmanagamentsystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import projects.listofstudentsmanagamentsystem.Model.Student;
import projects.listofstudentsmanagamentsystem.Service.StudentService;
@Controller
public class StudentController {

@Autowired
private StudentService studentService;
@GetMapping("/students")
    public String getAllStudents(Model model) {
    model.addAttribute("students", studentService.getAllStudents());
    return "students";
}

@GetMapping("/students/new")
    public String createStudentForm(Model model) {
    Student student = new Student();
    model.addAttribute("student", student);
    return "create-student-form";
}

@PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Student student) {
    studentService.saveStudent(student);
    return "redirect:/students";
}

@GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Integer id, Model model) {
    model.addAttribute("student",studentService.getStudentById(id));
    return "edit-student-form";
}
@PostMapping("/students/{id}")
    public String updateStudent(@PathVariable Integer id, @ModelAttribute("student") Student student) {
    Student existingStudent=studentService.getStudentById(id);
    existingStudent.setId(student.getId());
    existingStudent.setFirstName(student.getFirstName());
    existingStudent.setLastName(student.getLastName());
    existingStudent.setEmail(student.getEmail());
    studentService.updateStudent(existingStudent);
    return "redirect:/students";
}
@GetMapping("/students/{id}")
    public String deleteStudentById(@PathVariable Integer id, Model model) {
    studentService.deleteStudentById(id);
    return "redirect:/students";

}


}
