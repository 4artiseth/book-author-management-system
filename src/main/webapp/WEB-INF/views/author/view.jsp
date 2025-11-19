<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Author Details</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>✍️ Author Details</h1>
        </header>
        
        <nav>
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/authors'/>">👥 Authors</a>
            <a href="<c:url value='/books'/>">📚 Books</a>
        </nav>
        
        <div class="card">
            <div class="card-header">
                ${author.name}
            </div>
            <div class="card-body">
                <div class="details-row">
                    <div class="details-label">ID:</div>
                    <div class="details-value">${author.id}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Name:</div>
                    <div class="details-value"><strong>${author.name}</strong></div>
                </div>
                <div class="details-row">
                    <div class="details-label">Email:</div>
                    <div class="details-value">${author.email}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Nationality:</div>
                    <div class="details-value">${author.nationality}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Biography:</div>
                    <div class="details-value">
                        <c:choose>
                            <c:when test="${not empty author.bio}">
                                ${author.bio}
                            </c:when>
                            <c:otherwise>
                                <em>No biography available</em>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
            <div class="card-footer">
                <div class="action-buttons">
                    <a href="<c:url value='/authors/edit/${author.id}'/>" class="btn btn-warning">✏️ Edit</a>
                    <a href="<c:url value='/authors/delete/${author.id}'/>" 
                       class="btn btn-danger"
                       onclick="return confirm('Are you sure you want to delete this author?')">🗑️ Delete</a>
                    <a href="<c:url value='/authors'/>" class="btn btn-secondary">⬅️ Back to List</a>
                </div>
            </div>
        </div>
        
        <!-- Books by this Author -->
        <h2 style="margin-top: 30px;">📚 Books by ${author.name}</h2>
        
        <c:choose>
            <c:when test="${empty author.books}">
                <div class="alert alert-info">
                    This author has no books in the system yet.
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
                        <c:forEach items="${author.books}" var="book">
                            <tr>
                                <td>${book.id}</td>
                                <td><strong>${book.title}</strong></td>
                                <td>${book.isbn}</td>
                                <td>${book.publicationYear}</td>
                                <td>${book.genre}</td>
                                <td>₹${book.price}</td>
                                <td class="action-buttons">
                                    <a href="<c:url value='/books/${book.id}'/>" class="btn btn-success">👁️ View</a>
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
