package com.TeluskoSpringJDBC.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.TeluskoSpringJDBC.Model.Student;

@Component
public class StudentRepository {

	private JdbcTemplate jdbc;
	
	public JdbcTemplate getJdbc() {
		return jdbc;
	}
	@Autowired // Setter Injection
	public void setJdbc(JdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	public String save(Student s) {
		String sql = "insert into student (id, name, number) values(?, ?, ?)";
		
		int rows = jdbc.update(sql, s.getRollNo(), s.getName(), s.getNumber()); // updateQuery() method is shorted as update()
		return rows == 1 ? "Data Inserted Successfully" : "Error";
	}

	public List<Student> findAllDetails(){
		String sql = "select * from student";
		
		return jdbc.query(sql, (rs, row) -> { // Here we pass String, RowMapper<T> as parameter to the query() method, where RowMapper will extract the data from the ResultSet.
			Student s = new Student();
			s.setRollNo(rs.getInt("id")); // We can specify wither the column name 
			s.setName(rs.getString(2)); // Or the column number
			s.setNumber(rs.getLong("number"));
			System.out.println(row);
			return s;
		});
	}

}
