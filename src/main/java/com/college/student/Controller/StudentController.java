
package com.college.student.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.college.student.model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    List<Student> students = new ArrayList<>();

    public StudentController() {

        students.add(new Student(101, "Rahul", 21, "Male",
                "CSE", "rahul@gmail.com", 85.5));

        students.add(new Student(102, "Priya", 20, "Female",
                "ECE", "priya@gmail.com", 92.0));

        students.add(new Student(103, "Arjun", 22, "Male",
                "CSE", "arjun@gmail.com", 78.5));

        students.add(new Student(104, "Sneha", 21, "Female",
                "IT", "sneha@gmail.com", 88.0));
    }

    // 1. GET - Display all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // 2. GET - Search student by ID
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found";
    }

    // 3. GET - Search students by department
    @GetMapping("/department")
    public List<Student> getByDepartment(@RequestParam String name) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    // 4. GET - Search students by name
    @GetMapping("/search")
    public List<Student> searchByName(@RequestParam String name) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    // 5. GET - Filter students by minimum marks
    @GetMapping("/filter")
    public List<Student> filterByMarks(@RequestParam double minMarks) {

        List<Student> result = new ArrayList<>();

        for (Student s : students) {
            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    // 6. POST - Add new student
    @PostMapping
    public String addStudent(@RequestBody Student student) {

        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }

    // 7. PUT - Update student details
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                                @RequestBody Student newStudent) {

        for (Student s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(newStudent.getStudentName());
                s.setAge(newStudent.getAge());
                s.setGender(newStudent.getGender());
                s.setDepartment(newStudent.getDepartment());
                s.setEmail(newStudent.getEmail());
                s.setMarks(newStudent.getMarks());

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    // 8. DELETE - Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        boolean removed = students.removeIf(
                s -> s.getStudentId() == id
        );

        if (removed) {
            return "Student deleted successfully";
        }

        return "Student not found";
    }
}
