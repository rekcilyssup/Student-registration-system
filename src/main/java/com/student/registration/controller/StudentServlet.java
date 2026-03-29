package com.student.registration.controller;

import com.student.registration.dao.StudentDAO;
import com.student.registration.model.Student;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Main Controller Servlet for Student management.
 * Dispatches requests based on action attribute.
 */
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;

    @Override
    public void init() {
        // Instantiate the DAO on servlet initialization
        studentDAO = new StudentDAO();
    }

    /**
     * Handles GET requests: View list of all students.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String requestPath = request.getServletPath();

        try {
            // Default action: List all students
            listStudents(request, response);
        } catch (SQLException e) {
            System.err.println("Error encountered while processing GET request: " + e.getLocalizedMessage());
            throw new ServletException(e);
        }
    }

    /**
     * Handles POST requests: Register a new student.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            registerStudent(request, response);
        } catch (SQLException e) {
            System.err.println("Error encountered while processing POST request: " + e.getLocalizedMessage());
            throw new ServletException(e);
        }
    }

    /**
     * Handles PUT requests: Update student information.
     */
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            updateStudent(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    /**
     * Handles DELETE requests: Delete a student record.
     */
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            deleteStudent(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    /**
     * Controller Action: List all students and forward to student-list.jsp.
     */
    private void listStudents(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException, ServletException {
        List<Student> listStudent = studentDAO.getAllStudents();
        request.setAttribute("listStudent", listStudent);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/student-list.jsp");
        dispatcher.forward(request, response);
    }

    /**
     * Controller Action: Capture student form and add it to the database.
     */
    private void registerStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        Student newStudent = new Student(firstName, lastName, email, course);
        studentDAO.addStudent(newStudent);

        // Redirect to success page to prevent duplicate submissions (POST-Redirect-GET)
        response.sendRedirect(request.getContextPath() + "/WEB-INF/jsp/success.jsp");
    }

    /**
     * Controller Action: Update an existing student record.
     */
    private void updateStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String firstName = request.getParameter("first_name");
        String lastName = request.getParameter("last_name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");

        Student student = new Student(id, firstName, lastName, email, course, null);
        studentDAO.updateStudent(student);
        
        // Return simple confirmation (or status 200)
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write("{\"status\": \"success\", \"message\": \"Student updated successfully\"}");
    }

    /**
     * Controller Action: Delete a student record.
     */
    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        studentDAO.deleteStudent(id);
        
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().write("{\"status\": \"success\", \"message\": \"Student deleted successfully\"}");
    }
}
