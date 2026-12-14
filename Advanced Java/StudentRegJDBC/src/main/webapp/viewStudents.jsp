<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import = "java.util.List"  %>
    <%@ page import = "com.student.Student" %>
<!DOCTYPE html>
<html>
<head>
<title>View Students</title>
<style>
body {
font-family: Arial;
background-color: #f2f2f2;
}
.container {
width: 85%;
margin: 40px auto;
background: white;
padding: 25px;
border-radius: 8px;
}
h2 {
text-align: center;
}
table {
width: 100%;
border-collapse: collapse;
}
th, td {
border: 1px solid #ddd;
padding: 12px;
text-align: center;
}
th {
background-color: #007bff;
color: white;
}
a {
display: inline-block;
margin-top: 20px;
}
</style>
</head>
<body>
<div class="container">
<h2>Registered Students</h2>
<%
List<Student> students =
(List<Student>) request.getAttribute("studentList");
%>
<table>
<tr>
<th>Name</th>
<th>Email</th>
<th>Course</th>
<th>Mobile</th>
</tr>
<%
if (students != null && !students.isEmpty()) {
for (Student s : students) {
%>
<tr>
<td><%= s.getName() %></td>
<td><%= s.getEmail() %></td>
<td><%= s.getCourse() %></td>
<td><%= s.getMobile() %></td>
</tr>
<%
}
} else {
%>
<tr>
<td colspan="5">
No student records found
</td>
</tr>
<%
}
%>
</table>
<a href="register.html">
Back to Registration
</a>
</div>
</body>
</html>