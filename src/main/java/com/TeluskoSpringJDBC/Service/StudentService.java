package com.TeluskoSpringJDBC.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.TeluskoSpringJDBC.Model.Student;
import com.TeluskoSpringJDBC.Repository.StudentRepository;

@Service
public class StudentService {
	
	private StudentRepository repo;
	
	public StudentRepository getRepo() {
		return repo;
	}
	@Autowired // Setter Injection
	public void setRepo(StudentRepository repo) {
		this.repo = repo;
	}

	public void saveStudent(Student s) {
		System.out.println(repo.save(s));
	}
	public List<Student> getAllStudents() {
		return repo.findAllDetails();
	}
}
