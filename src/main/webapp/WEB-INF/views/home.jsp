<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Author Management System</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Book & Author Management System</h1>
            <p>Manage your library collection efficiently</p>
        </header>
        
        <div class="home-cards">
            <div class="home-card">
                <div class="home-card-icon">✍️</div>
                <h3>Manage Authors</h3>
                <p>Add, edit, and view author information</p>
                <a href="<c:url value='/authors'/>" class="btn btn-primary">View Authors</a>
            </div>
            
            <div class="home-card">
                <div class="home-card-icon">📖</div>
                <h3>Manage Books</h3>
                <p>Organize your book collection</p>
                <a href="<c:url value='/books'/>" class="btn btn-success">View Books</a>
            </div>
            
            <div class="home-card">
                <div class="home-card-icon">🔗</div>
                <h3>Books with Authors</h3>
                <p>View books with author details using INNER JOIN</p>
                <a href="<c:url value='/books/with-authors'/>" class="btn btn-warning">View Combined</a>
            </div>
        </div>
        
        <div style="margin-top: 50px; text-align: center; color: #666;">
            <p>Built with Spring Boot, JPA, and JSP</p>
        </div>
    </div>
</body>
</html>
