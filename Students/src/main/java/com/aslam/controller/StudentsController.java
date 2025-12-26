package com.aslam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.aslam.entity.Student;
import com.aslam.repo.StudentsRepo;

@RestController
@RequestMapping("/students")
public class StudentsController {

	@Autowired
	StudentsRepo repo;

	// Get All Students: localhost:8080/students
	@GetMapping
	public List<Student> getAllStudents() {
		List<Student> students = repo.findAll();
		return students;
	}

	// Get Students based on rollNo: localhost:8080/students/1
	@GetMapping("/{id}")
	public Student getStudents(@PathVariable int id) {

		Student student = repo.findById(id).get();
		return student;

	}

	// Create Students: localhost:8080/students/add
	@PostMapping("/add")
	@ResponseStatus(code = HttpStatus.CREATED)
	public void createStudent(@RequestBody Student student) {
		repo.save(student);
	}

	// Update the student details: localhost:8080/students/update/1
	@PutMapping("/update/{id}")
	public Student updateStudents(@PathVariable int id, @RequestBody Student updatedStudent) {
		Student student = repo.findById(id).get();
		student.setName(updatedStudent.getName());
		student.setPercentage(updatedStudent.getPercentage());
		return repo.save(student);
	}

	@DeleteMapping("/delete/{id}")
	public void removeStudent(@PathVariable int id) {

		Student student = repo.findById(id).get();
		repo.delete(student);

	}

}
