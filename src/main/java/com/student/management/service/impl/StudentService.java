package com.student.management.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.student.management.model.Student;
import com.student.management.repo.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepo;
	
	public Student createStudent(Student studentList){
		
		Student studentData= studentRepo.save(studentList);
		return studentData;
	}
	
	public List<Student> getAll(){
		return studentRepo.findAll();
	}
	
	public Student findById(Long id) {
		Student st = studentRepo.findById(id).orElseThrow();
		return st;
	}
	
	
	
}
