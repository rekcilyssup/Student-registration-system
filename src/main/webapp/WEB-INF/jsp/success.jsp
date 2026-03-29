<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Registration Success</title>
    <style>
        body { font-family: 'Segoe UI', Arial, sans-serif; display: flex; align-items: center; justify-content: center; height: 100vh; background-color: #f4f7f6; margin: 0; }
        .success-box { background-color: white; padding: 50px; border-radius: 8px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); text-align: center; }
        h1 { color: #28a745; margin-bottom: 20px; }
        p { color: #555; font-size: 18px; margin-bottom: 30px; }
        .btn { padding: 10px 20px; background-color: #007bff; color: white; border-radius: 4px; text-decoration: none; margin: 0 10px; }
        .btn-list { background-color: #6c757d; }
        .btn:hover { opacity: 0.9; }
    </style>
</head>
<body>

<div class="success-box">
    <h1>Registration Successful!</h1>
    <p>The student record has been securely added to the database.</p>
    <div class="actions">
        <a href="../../index.jsp" class="btn">Add Another Student</a>
        <a href="../../students" class="btn btn-list">View Students List</a>
    </div>
</div>

</body>
</html>
