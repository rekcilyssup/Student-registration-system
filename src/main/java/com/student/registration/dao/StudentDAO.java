package com.student.registration.dao;

import com.student.registration.model.Student;
import com.student.registration.util.DBConnectionManager;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object (DAO) for Student entity management.
 * Contains all the necessary Raw JDBC operations for the 'students' table.
 */
public class StudentDAO {

    // Predefined SQL queries as static constants
    private static final String INSERT_STUDENT_SQL = "INSERT INTO students (first_name, last_name, email, course) VALUES (?, ?, ?, ?) ";
    private static final String SELECT_ALL_STUDENTS_SQL = "SELECT * FROM students";
    private static final String UPDATE_STUDENT_SQL = "UPDATE students SET first_name = ?, last_name = ?, email = ?, course = ? WHERE id = ?";
    private static final String DELETE_STUDENT_SQL = "DELETE FROM students WHERE id = ?";

    private final DBConnectionManager dbManager;

    public StudentDAO() {
        this.dbManager = DBConnectionManager.getInstance();
    }

    /**
     * Persists a student record into the database using a PreparedStatement.
     */
    public void addStudent(Student student) throws SQLException {
        try (Connection connection = dbManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_STUDENT_SQL)) {

            preparedStatement.setString(1, student.getFirstName());
            preparedStatement.setString(2, student.getLastName());
            preparedStatement.setString(3, student.getEmail());
            preparedStatement.setString(4, student.getCourse());

            System.out.println("Executing Query: " + preparedStatement);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error while adding student: " + e.getSQLState());
            throw e;
        }
    }

    /**
     * Fetches all students from the database and returns them as a List of POJOs.
     */
    public List<Student> getAllStudents() throws SQLException {
        List<Student> studentList = new ArrayList<>();

        try (Connection connection = dbManager.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_STUDENTS_SQL);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String firstName = resultSet.getString("first_name");
                String lastName = resultSet.getString("last_name");
                String email = resultSet.getString("email");
                String course = resultSet.getString("course");
                Date enrollmentDate = resultSet.getDate("enrollment_date");

                Student student = new Student(id, firstName, lastName, email, course, enrollmentDate);
                studentList.add(student);
            }
        } catch (SQLException e) {
            System.err.println("Error while fetching all students: " + e.getMessage());
            throw e;
        }

        return studentList;
    }

    /**
     * Updates an existing student record in the database.
     */
    public boolean updateStudent(Student student) throws SQLException {
        boolean rowUpdated;
        try (Connection connection = dbManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(UPDATE_STUDENT_SQL)) {
            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getCourse());
            statement.setInt(5, student.getId());

            rowUpdated = statement.executeUpdate() > 0;
        }
        return rowUpdated;
    }

    /**
     * Deletes a student record from the database by ID.
     */
    public boolean deleteStudent(int id) throws SQLException {
        boolean rowDeleted;
        try (Connection connection = dbManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(DELETE_STUDENT_SQL)) {
            statement.setInt(1, id);
            rowDeleted = statement.executeUpdate() > 0;
        }
        return rowDeleted;
    }
}
