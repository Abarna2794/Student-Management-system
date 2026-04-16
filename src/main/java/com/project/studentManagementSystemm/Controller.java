package com.project.studentManagementSystemm;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/students")
@CrossOrigin
public class Controller {
    @Autowired
    private Repo repo;
    @PostMapping
    public Student CreateStudent(@RequestBody @Valid Student student){
        return repo.save(student);
    }

    @GetMapping
            public List<Student> getStudent(@RequestParam int page,@RequestParam int size){
        Page<Student> studentPage= repo.findAll(PageRequest.of(page, size));
        return studentPage.getContent();
    }
@GetMapping("/{id}")
public Student getStudentByid(@PathVariable int id){
    Student student=repo.findById(id).orElse(null);
    if (student==null) {
        throw new RuntimeException("student not found");
    }
        return student ;

}

    @PutMapping("/{id}")
    public Student UpdateStudent(@PathVariable int id,@RequestBody Student newStudent){
        Student student=repo.findById(id).orElse(null);
    if (student!=null){
        student.setName(newStudent.getName());
        student.setAge(newStudent.getAge());
        student.setCourse(newStudent.getCourse());
        student.setEmail(newStudent.getEmail());
        return repo.save(student);

    }
    return null;
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){
        repo.deleteById(id);
        return "Deleted successfully";
    }
    @GetMapping("/search")
    public List<Student> searchStudent(@RequestParam String name){
        return repo.findByNameContaining(name);

    }
    @GetMapping("/sort")
    public List<Student>sortByName()
    {
        return repo.findAll(Sort.by("name").ascending());
    }
}
