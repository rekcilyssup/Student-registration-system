<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student List</title>
    <style>
        body { font-family: 'Segoe UI', Arial, sans-serif; padding: 40px; background-color: #f8f9fa; }
        .table-container { max-width: 900px; margin: 0 auto; background: white; padding: 25px; border-radius: 8px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
        h1 { text-align: center; color: #343a40; margin-bottom: 30px; }
        table { width: 100%; border-collapse: collapse; margin-bottom: 25px; }
        th, td { border: 1px solid #dee2e6; padding: 12px; text-align: left; }
        th { background-color: #007bff; color: white; font-weight: bold; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .btn { padding: 8px 15px; background-color: #28a745; color: white; border-radius: 4px; text-decoration: none; display: inline-block; }
        .btn:hover { background-color: #218838; }
        .no-records { text-align: center; color: #6c757d; font-style: italic; }
    </style>
</head>
<body>

<div class="table-container">
    <h1>Registered Students</h1>

    <table border="1">
        <thead>
            <tr>
                <th>ID</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Email</th>
                <th>Course</th>
                <th>Enrollment Date</th>
            </tr>
        </thead>
        <tbody>
            <!-- Iterate over the list study from the servlet -->
            <c:forEach var="student" items="${listStudent}">
                <tr>
                    <td><c:out value="${student.id}" /></td>
                    <td><c:out value="${student.firstName}" /></td>
                    <td><c:out value="${student.lastName}" /></td>
                    <td><c:out value="${student.email}" /></td>
                    <td><c:out value="${student.course}" /></td>
                    <td><c:out value="${student.enrollmentDate}" /></td>
                </tr>
            </c:forEach>

            <c:if test="${empty listStudent}">
                <tr>
                    <td colspan="6" class="no-records">No student records found in the database.</td>
                </tr>
            </c:if>
        </tbody>
    </table>

    <div style="text-align: center;">
        <a href="index.jsp" class="btn">Register New Student</a>
    </div>
</div>

</body>
</html>
