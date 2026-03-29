# Student Registration API Documentation

This document outlines the API endpoints for the Student Registration System. 

**Base URL:** `http://localhost:8080/Student-Registration-System/student`  
*(Note: The exact context path may vary based on your Tomcat deployment settings.)*

---

## Endpoints

### 1. List All Students
Retrieve a list of all registered students.

*   **URL:** `/student`
*   **Method:** `GET`
*   **Response Content Type:** `application/json`
*   **Success Response:**
    *   **Code:** 200 OK
    *   **Content:**
        ```json
        [
          {
            "id": 1,
            "firstName": "John",
            "lastName": "Doe",
            "email": "john.doe@example.com",
            "course": "Computer Science",
            "enrollmentDate": "2023-10-01"
          },
          ...
        ]
        ```

### 2. Register a New Student
Submit a new student registration.

*   **URL:** `/student`
*   **Method:** `POST`
*   **Request Content Type:** `application/x-www-form-urlencoded` or `application/json` 
*   **Request Parameters (Form Data):**
    *   `first_name`: (String) Student's first name
    *   `last_name`: (String) Student's last name
    *   `email`: (String) Unique email address
    *   `course`: (String) Enrolled course name
*   **Success Response:**
    *   **Code:** 201 Created (or 302 Redirect if using form submission)
    *   **Content:**
        ```json
        {
          "message": "Student registered successfully",
          "id": 123
        }
        ```

### 3. Update a Student
Update an existing student's details.

*   **URL:** `/student?id={id}`
*   **Method:** `PUT`
*   **Request Content Type:** `application/x-www-form-urlencoded`
*   **Request Parameters:**
    *   `id`: (Integer) The unique ID of the student to update
    *   `first_name`: (String) Updated first name
    *   `last_name`: (String) Updated last name
    *   `email`: (String) Updated email address
    *   `course`: (String) Updated course name
*   **Success Response:**
    *   **Code:** 200 OK
    *   **Content:**
        ```json
        {
          "status": "success",
          "message": "Student updated successfully"
        }
        ```

### 4. Delete a Student
Remove a student from the system.

*   **URL:** `/student?id={id}`
*   **Method:** `DELETE`
*   **Request Parameters:**
    *   `id`: (Integer) The unique ID of the student to delete
*   **Success Response:**
    *   **Code:** 200 OK
    *   **Content:**
        ```json
        {
          "status": "success",
          "message": "Student deleted successfully"
        }
        ```

---

## Frontend Integration Tips
Since you are building the frontend separately:
1.  **CORS:** Ensure your Java backend handles Cross-Origin Resource Sharing (CORS) if your frontend is hosted on a different port (e.g., React on `3000`).
2.  **JSON Handling:** The current backend returns JSPs. You will need to update the `StudentServlet` to use a library like **Jackson** or **Gson** to return JSON strings instead of using `RequestDispatcher`.
3.  **Authentication:** If you add a login system, consider using JWT or Session-based cookies.
