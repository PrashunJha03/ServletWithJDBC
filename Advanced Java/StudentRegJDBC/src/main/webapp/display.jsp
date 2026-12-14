<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import = "java.util.ArrayList" %>
    <%@ page import = "com.student.Student" %>
    
    <%
    ArrayList<Student> students =
    	(ArrayList<Student>) request.getAttribute("students");
    	%>
    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registered Students</title>
<style>

/* General styling */
body {
    font-family: Arial, sans-serif;
    background-color: #f4f7fc;
    margin: 0;
    padding: 40px 20px;
    color: #333;
}

/* Main heading */
h2 {
    text-align: center;
    color: #2c3e50;
    margin-bottom: 30px;
    font-size: 28px;
}

/* Table styling */
table {
    width: 85%;
    margin: 0 auto;
    border-collapse: collapse;
    background-color: white;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
    border-radius: 8px;
    overflow: hidden;
}

/* Table header */
th {
    background-color: #3498db;
    color: white;
    padding: 15px;
    text-align: center;
    font-size: 16px;
}

/* Table data */
td {
    padding: 14px;
    text-align: center;
    border-bottom: 1px solid #ddd;
    font-size: 15px;
}

/* Alternate row colors */
tr:nth-child(even) {
    background-color: #f2f6fa;
}

/* Hover effect */
tr:hover {
    background-color: #e1f0ff;
    transition: 0.3s;
}

/* Register button */
a {
    display: block;
    width: fit-content;
    margin: 30px auto;
    padding: 12px 25px;
    background-color: #27ae60;
    color: white;
    text-decoration: none;
    border-radius: 6px;
    font-weight: bold;
    transition: 0.3s;
}

a:hover {
    background-color: #219150;
    transform: translateY(-2px);
}

/* Responsive design */
@media (max-width: 600px) {
    table {
        width: 100%;
    }

    th, td {
        padding: 10px 6px;
        font-size: 12px;
    }

    h2 {
        font-size: 23px;
    }
}

</style>


</head>
<body>

	<h2>Registered Students</h2>>
	<table>
	<tr>
		<th>Name</th>
		<th>Email</th>
		<th>Mobile</th>
		<th>Course</th>
	</tr>
	
	<%
	for(Student s : students)
	{ %>
	
	<tr>
		<td><%= s.getName() %></td>
		<td><%= s.getEmail() %></td>
		<td><%= s.getMobile() %></td>
		<td><%= s.getCourse() %></td>
	</tr>
	<% 
	}
	%>
	</table>

	<br>
	
	<a href = "register.html">Register New Student</a>


</body>
</html>