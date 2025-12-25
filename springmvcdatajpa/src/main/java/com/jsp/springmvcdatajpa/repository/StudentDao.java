package com.jsp.springmvcdatajpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.springmvcdatajpa.model.Student;

public interface StudentDao extends JpaRepository<Student, String>{

}
