
package com.campusconnect.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.campusconnect.entity.Student;
import com.campusconnect.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;
import java.util.HashMap;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // STUDENT REGISTRATION

    @PostMapping("/register")
    public String registerStudent(@RequestBody Student student) {

        if (studentRepository.findByEmail(student.getEmail()) != null) {
            return "Email already registered!";
        }

        student.setPassword(
            passwordEncoder.encode(student.getPassword())
        );

        studentRepository.save(student);

        return "Registration successful!";
    }


    // STUDENT LOGIN

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginStudent(
            @RequestBody Map<String, String> loginData) {

        String email = loginData.get("email");
        String password = loginData.get("password");

        Student student = studentRepository.findByEmail(email);

        if (student == null ||
            !passwordEncoder.matches(password, student.getPassword())) {

            return ResponseEntity.badRequest().body(
                Map.of("message", "Invalid email or password!")
            );
        }

        return ResponseEntity.ok(
            Map.of(
                "id", student.getId(),
                "name", student.getName(),
                "email", student.getEmail(),
                "department", student.getDepartment(),
                "semester", student.getSemester(),
                "role", "STUDENT",
                "message", "Login successful!"
            )
        );
    }
 // GET ALL REGISTERED STUDENTS

    @GetMapping
    public List<Map<String, Object>> getAllStudents() {

        List<Map<String, Object>> students = new ArrayList<>();

        for (Student student : studentRepository.findAll()) {

            Map<String, Object> data = new HashMap<>();

            data.put("id", student.getId());
            data.put("name", student.getName());
            data.put("email", student.getEmail());
            data.put("department", student.getDepartment());
            data.put("semester", student.getSemester());

            students.add(data);
        }

        return students;
    }
}
