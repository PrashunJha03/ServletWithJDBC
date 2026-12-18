package com.student;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/registration")
public class RegisterServlet extends HttpServlet {

    StudentDAO dao;

    @Override
    public void init() throws ServletException {
        try {
            dao = new StudentDAO();
        } 
        catch (ClassNotFoundException | SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
                          throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String course = req.getParameter("course");
        String mobile = req.getParameter("mobile");

        Student s = new Student(name, email, course, mobile);

        try {
            boolean status = dao.insertStudent(s);

            if (status) {
                req.setAttribute("msg",
                    "Student Registered Successfully!!");

                req.getRequestDispatcher("success.jsp")
                   .forward(req, resp);
            } 
            else {
                resp.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to register Student"
                );
            }
        } 
        catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
                         throws ServletException, IOException {

        try {
            List<Student> students = dao.getAllStudents();

            req.setAttribute("studentList", students);

            RequestDispatcher rd = req.getRequestDispatcher("/viewStudents.jsp");
            rd.forward(req, resp);

        } 
        catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
