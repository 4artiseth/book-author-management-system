<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books List</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>📚 Books Management</h1>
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
            <a href="<c:url value='/books/new'/>" class="btn btn-primary">➕ Add New Book</a>
        </div>
        
        <h2>All Books</h2>
        
        <c:choose>
            <c:when test="${empty books}">
                <div class="empty-state">
                    <div class="empty-state-icon">📖</div>
                    <h3>No Books Found</h3>
                    <p>Start by adding your first book</p>
                    <a href="<c:url value='/books/new'/>" class="btn btn-primary">Add Book</a>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Title</th>
                            <th>ISBN</th>
                            <th>Year</th>
                            <th>Genre</th>
                            <th>Price</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${books}" var="book">
                            <tr>
                                <td>${book.id}</td>
                                <td><strong>${book.title}</strong></td>
                                <td>${book.isbn}</td>
                                <td>${book.publicationYear}</td>
                                <td>
                                    <span style="background: #667eea; color: white; padding: 5px 10px; border-radius: 5px; font-size: 12px;">
                                        ${book.genre}
                                    </span>
                                </td>
                                <td><strong>₹${book.price}</strong></td>
                                <td class="action-buttons">
                                    <a href="<c:url value='/books/${book.id}'/>" class="btn btn-success">👁️ View</a>
                                    <a href="<c:url value='/books/edit/${book.id}'/>" class="btn btn-warning">✏️ Edit</a>
                                    <a href="<c:url value='/books/delete/${book.id}'/>" 
                                       class="btn btn-danger" 
                                       onclick="return confirm('Are you sure you want to delete this book?')">🗑️ Delete</a>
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
