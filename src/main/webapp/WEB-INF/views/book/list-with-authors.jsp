<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Books with Authors (INNER JOIN)</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>🔗 Books with Authors (INNER JOIN)</h1>
        </header>
        
        <nav>
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/authors'/>">👥 Authors</a>
            <a href="<c:url value='/books'/>">📚 Books</a>
            <a href="<c:url value='/books/with-authors'/>">🔗 Books with Authors</a>
        </nav>
        
        <div class="alert alert-info">
            <strong>ℹ️ Custom Query in Action:</strong> This page displays data from a custom INNER JOIN query 
            that combines Book and Author entities using JPQL.
        </div>
        
        <h2>Books with Author Details</h2>
        
        <c:choose>
            <c:when test="${empty booksWithAuthors}">
                <div class="empty-state">
                    <div class="empty-state-icon">📚</div>
                    <h3>No Books Found</h3>
                    <p>The INNER JOIN query returned no results</p>
                </div>
            </c:when>
            <c:otherwise>
                <table>
                    <thead>
                        <tr>
                            <th>Book ID</th>
                            <th>Book Title</th>
                            <th>ISBN</th>
                            <th>Year</th>
                            <th>Genre</th>
                            <th>Price</th>
                            <th>Author Name</th>
                            <th>Author Email</th>
                            <th>Nationality</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${booksWithAuthors}" var="bookAuthor">
                            <tr>
                                <td>${bookAuthor.bookId}</td>
                                <td><strong>${bookAuthor.bookTitle}</strong></td>
                                <td>${bookAuthor.isbn}</td>
                                <td>${bookAuthor.publicationYear}</td>
                                <td>
                                    <span style="background: #667eea; color: white; padding: 5px 10px; border-radius: 5px; font-size: 12px;">
                                        ${bookAuthor.genre}
                                    </span>
                                </td>
                                <td><strong>₹${bookAuthor.price}</strong></td>
                                <td>
                                    <a href="<c:url value='/authors/${bookAuthor.authorId}'/>" 
                                       style="color: #667eea; text-decoration: none; font-weight: 600;">
                                        ${bookAuthor.authorName}
                                    </a>
                                </td>
                                <td>${bookAuthor.authorEmail}</td>
                                <td>${bookAuthor.authorNationality}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                
                <div style="margin-top: 20px; padding: 15px; background: #f8f9fa; border-radius: 10px;">
                    <strong>📊 Query Information:</strong>
                    <p style="margin-top: 10px; color: #666;">
                        Total Results: <strong style="color: #667eea;">${booksWithAuthors.size()}</strong> books retrieved using INNER JOIN
                    </p>
                    <p style="margin-top: 5px; color: #666; font-family: monospace; font-size: 14px;">
                        JPQL Query: SELECT new BookAuthorDTO(...) FROM Book b INNER JOIN b.author a
                    </p>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
