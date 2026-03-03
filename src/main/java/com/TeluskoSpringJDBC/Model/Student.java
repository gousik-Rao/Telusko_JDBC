package com.TeluskoSpringJDBC.Model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component @Scope("prototype")
public class Student {
	
	private int id;
	private String name;
	private long number;
	
	public int getRollNo() {
		return id;
	}
	public void setRollNo(int rollNo) {
		this.id = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getNumber() {
		return number;
	}
	public void setNumber(long marks) {
		this.number = marks;
	}
	
	
	@Override
	public String toString() {
		return "Student [rollNo=" + id + ", name=" + name + ", marks=" + number + "]";
	}
}
