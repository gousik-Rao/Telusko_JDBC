package com.TeluskoSpringJDBC;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.TeluskoSpringJDBC.Model.Student;
import com.TeluskoSpringJDBC.Service.StudentService;

@SpringBootApplication
public class JdbcExApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(JdbcExApplication.class, args);
		
		Student s = context.getBean(Student.class);
		s.setRollNo(9);
		s.setName("Clint Burton");
		s.setNumber(6854903599L);
		
		StudentService service = context.getBean(StudentService.class);
//		service.saveStudent(s);
		
		List<Student> students = service.getAllStudents();
		System.out.println(students);
	}

}
