package com.ex.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ex.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
