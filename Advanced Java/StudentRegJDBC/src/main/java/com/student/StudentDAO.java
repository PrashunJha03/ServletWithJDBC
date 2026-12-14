package com.student;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.student.Student;

public class StudentDAO{
	Connection con;
	
	public StudentDAO() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student","root","cdacacts");
		
	}
	
	public boolean insertStudent(Student s) throws SQLException
	{
		boolean status = false;
		
		String sql = "Insert into student(name, email, course, mobile)" + "values (?, ?, ?, ?)";
	
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, s.getName());
		ps.setString(2, s.getEmail());
		ps.setString(3, s.getCourse());
		ps.setString(4, s.getMobile());
		
		int rows = ps.executeUpdate();
		
		if(rows > 0) {
			status = true;
		}
		
		return status;	
	}
	
	public List<Student> getAllStudents() throws SQLException
	{
		List<Student> students = new ArrayList<Student>();
		
		String sql = "Select * from student";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ResultSet rs = ps.executeQuery();
		while (rs.next())
		{
			Student s = new Student (
					rs.getString("name"),
					rs.getString("email"),
					rs.getString("course"),
					rs.getString("mobile")
					);
			
			students.add(s);
		}
		return students;
		
	}
		
	
}


