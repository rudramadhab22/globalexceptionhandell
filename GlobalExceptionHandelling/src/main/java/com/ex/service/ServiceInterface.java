package com.ex.service;

import java.util.List;

import com.ex.entity.Student;

public interface ServiceInterface {
	
	public String registerStudent(Student student);
	
	public String registerStudents(List<Student>list);
	
	public Student getStudentById(Integer id);
	
	public List<Student>getAllStudent();

}
