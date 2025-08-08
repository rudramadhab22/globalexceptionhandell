package com.ex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ex.dto.StudentDto;
import com.ex.entity.Student;
import com.ex.repo.StudentRepo;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	@Autowired
	private StudentRepo repo;

	@PostMapping
	public ResponseEntity<Object>registerStudent(@Valid StudentDto studentDto){
		
		Student student=new Student();
		student.setStudentAdress(student.getStudentAdress());
		student.setStudentName(studentDto.getName());
		repo.save(student);
		
		return new ResponseEntity<Object>(studentDto, HttpStatus.CREATED);
		
	}
	
	
}
