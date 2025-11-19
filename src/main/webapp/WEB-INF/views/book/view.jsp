<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Details</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>📖 Book Details</h1>
        </header>
        
        <nav>
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/authors'/>">👥 Authors</a>
            <a href="<c:url value='/books'/>">📚 Books</a>
        </nav>
        
        <div class="card">
            <div class="card-header">
                ${book.title}
            </div>
            <div class="card-body">
                <div class="details-row">
                    <div class="details-label">ID:</div>
                    <div class="details-value">${book.id}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Title:</div>
                    <div class="details-value"><strong>${book.title}</strong></div>
                </div>
                <div class="details-row">
                    <div class="details-label">ISBN:</div>
                    <div class="details-value">${book.isbn}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Publication Year:</div>
                    <div class="details-value">${book.publicationYear}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Price:</div>
                    <div class="details-value"><strong style="color: #28a745; font-size: 1.3em;">₹${book.price}</strong></div>
                </div>
                <div class="details-row">
                    <div class="details-label">Genre:</div>
                    <div class="details-value">
                        <span style="background: #667eea; color: white; padding: 5px 15px; border-radius: 5px;">
                            ${book.genre}
                        </span>
                    </div>
                </div>
                <div class="details-row">
                    <div class="details-label">Author:</div>
                    <div class="details-value">
                        <a href="<c:url value='/authors/${book.author.id}'/>" style="color: #667eea; text-decoration: none; font-weight: 600;">
                            ${book.author.name}
                        </a>
                    </div>
                </div>
            </div>
            <div class="card-footer">
                <div class="action-buttons">
                    <a href="<c:url value='/books/edit/${book.id}'/>" class="btn btn-warning">✏️ Edit</a>
                    <a href="<c:url value='/books/delete/${book.id}'/>" 
                       class="btn btn-danger"
                       onclick="return confirm('Are you sure you want to delete this book?')">🗑️ Delete</a>
                    <a href="<c:url value='/books'/>" class="btn btn-secondary">⬅️ Back to List</a>
                </div>
            </div>
        </div>
        
        <!-- Author Information -->
        <h2 style="margin-top: 30px;">✍️ Author Information</h2>
        <div class="card">
            <div class="card-body">
                <div class="details-row">
                    <div class="details-label">Name:</div>
                    <div class="details-value">
                        <a href="<c:url value='/authors/${book.author.id}'/>" style="color: #667eea; text-decoration: none; font-weight: 600;">
                            ${book.author.name}
                        </a>
                    </div>
                </div>
                <div class="details-row">
                    <div class="details-label">Email:</div>
                    <div class="details-value">${book.author.email}</div>
                </div>
                <div class="details-row">
                    <div class="details-label">Nationality:</div>
                    <div class="details-value">${book.author.nationality}</div>
                </div>
                <c:if test="${not empty book.author.bio}">
                    <div class="details-row">
                        <div class="details-label">Biography:</div>
                        <div class="details-value">${book.author.bio}</div>
                    </div>
                </c:if>
            </div>
        </div>
    </div>
</body>
</html>
