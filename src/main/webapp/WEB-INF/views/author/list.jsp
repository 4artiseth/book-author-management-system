<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Authors List</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>✍️ Authors Management</h1>
        </header>
        
        <nav>
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/authors'/>">👥 Authors</a>
            <a href="<c:url value='/books'/>">📚 Books</a>
            <a href="<c:url value='/books/with-authors'/>">🔗 Books with Authors</a>
        </nav>
        
        <!-- Success/Error Messages -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>
        
        <div style="margin-bottom: 20px;">
            <a href="<c:url value='/authors/new'/>" class="btn btn-primary">➕ Add New Author</a>
        </div>
        
        <h2>All Authors</h2>
        
        <c:choose>
            <c:when test="${empty authors}">
                <div class="empty-state">
                    <div class="empty-state-icon">📝</div>
                    <h3>No Authors Found</h3>
                    <p>Start by adding your first author</p>
                    <a href="<c:url value='/authors/new'/>" class="btn btn-primary">Add Author</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Nationality</th>
                            <th>Bio</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${authors}" var="author">
                            <tr>
                                <td>${author.id}</td>
                                <td><strong>${author.name}</strong></td>
                                <td>${author.email}</td>
                                <td>${author.nationality}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${author.bio.length() > 50}">
                                            ${author.bio.substring(0, 50)}...
                                        </c:when>
                                        <c:otherwise>
                                            ${author.bio}
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td class="action-buttons">
                                    <a href="<c:url value='/authors/${author.id}'/>" class="btn btn-success">👁️ View</a>
                                    <a href="<c:url value='/authors/edit/${author.id}'/>" class="btn btn-warning">✏️ Edit</a>
                                    <a href="<c:url value='/authors/delete/${author.id}'/>" 
                                       class="btn btn-danger" 
                                       onclick="return confirm('Are you sure you want to delete this author?')">🗑️ Delete</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
