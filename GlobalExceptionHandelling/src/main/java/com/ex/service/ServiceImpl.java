package com.ex.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ex.entity.Student;
import com.ex.exception.StudentNotFound;
import com.ex.repo.StudentRepo;
@Service
public class ServiceImpl implements ServiceInterface {
	@Autowired
	private StudentRepo repo;

	@Override
	public String registerStudent(Student student) {
		
		return "Student Registered with "+repo.save(student).getStudentId();
	}

	@Override
	public String registerStudents(List<Student> list) {
		// TODO Auto-generated method stub
		return"Students registered with the following ids: "+ repo.saveAll(list);
	}

	@Override
	public Student getStudentById(Integer id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElseThrow(()->new StudentNotFound("student not found"));
	}

	@Override
	public List<Student> getAllStudent() {
		
		return repo.findAll();
	}

}
