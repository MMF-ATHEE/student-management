
package com.ousl.student_management.controller;

import com.ousl.student_management.dto.StudentRequestDTO;
import com.ousl.student_management.dto.StudentResponseDTO;
import com.ousl.student_management.entity.Student;
import com.ousl.student_management.service.StudentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Create a new student
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(
            @Valid @RequestBody StudentRequestDTO request) {

        Student student = new Student(
                request.name(),
                request.email(),
                request.course()
        );

        Student savedStudent = studentService.saveStudent(student);

        return new ResponseEntity<>(
                convertToResponseDTO(savedStudent),
                HttpStatus.CREATED
        );
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudents() {

        List<StudentResponseDTO> students = studentService.getAllStudents()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();

        return ResponseEntity.ok(students);
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(
            @PathVariable Long id) {

        return studentService.getStudentById(id)
                .map(this::convertToResponseDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO request) {

        Student studentDetails = new Student(
                request.name(),
                request.email(),
                request.course()
        );

        Student updatedStudent =
                studentService.updateStudent(id, studentDetails);

        return ResponseEntity.ok(
                convertToResponseDTO(updatedStudent)
        );
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    // Convert Student entity into response DTO
    private StudentResponseDTO convertToResponseDTO(Student student) {

        return new StudentResponseDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getCourse()
        );
    }
}
