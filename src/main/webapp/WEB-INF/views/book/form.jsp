<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>${isEdit ? 'Edit' : 'Add'} Book</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>${isEdit ? '✏️ Edit Book' : '➕ Add New Book'}</h1>
        </header>
        
        <nav>
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/authors'/>">👥 Authors</a>
            <a href="<c:url value='/books'/>">📚 Books</a>
        </nav>
        
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>
        
        <form:form method="post" 
                   action="${isEdit ? '/books/'.concat(book.id) : '/books'}" 
                   modelAttribute="book">
            
            <div class="form-group">
                <label for="title">Title: *</label>
                <form:input path="title" id="title" placeholder="Enter book title" required="true"/>
                <form:errors path="title" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="isbn">ISBN: *</label>
                <form:input path="isbn" id="isbn" placeholder="978-0-123456-78-9" required="true"/>
                <form:errors path="isbn" cssClass="error"/>
                <small style="color: #666;">Format: 978-X-XXXXX-XX-X</small>
            </div>
            
            <div class="form-group">
                <label for="publicationYear">Publication Year: *</label>
                <form:input path="publicationYear" type="number" id="publicationYear" 
                           min="1000" max="2025" placeholder="2024" required="true"/>
                <form:errors path="publicationYear" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="price">Price (₹): *</label>
                <form:input path="price" type="number" step="0.01" id="price" 
                           min="0.01" placeholder="299.99" required="true"/>
                <form:errors path="price" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="genre">Genre: *</label>
                <form:select path="genre" id="genre" required="true">
                    <option value="">Select Genre</option>
                    <option value="Fiction">Fiction</option>
                    <option value="Non-Fiction">Non-Fiction</option>
                    <option value="Fantasy">Fantasy</option>
                    <option value="Science Fiction">Science Fiction</option>
                    <option value="Mystery">Mystery</option>
                    <option value="Thriller">Thriller</option>
                    <option value="Romance">Romance</option>
                    <option value="Horror">Horror</option>
                    <option value="Biography">Biography</option>
                    <option value="History">History</option>
                    <option value="Self-Help">Self-Help</option>
                    <option value="Poetry">Poetry</option>
                </form:select>
                <form:errors path="genre" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="authorId">Author: *</label>
                <select name="authorId" id="authorId" required>
                    <option value="">Select Author</option>
                    <c:forEach items="${authors}" var="author">
                        <option value="${author.id}" 
                                ${isEdit && book.author.id == author.id ? 'selected' : ''}>
                            ${author.name} (${author.nationality})
                        </option>
                    </c:forEach>
                </select>
                <c:if test="${empty authors}">
                    <small style="color: #dc3545;">No authors available. Please <a href="<c:url value='/authors/new'/>">add an author</a> first.</small>
                </c:if>
            </div>
            
            <div class="action-buttons">
                <button type="submit" class="btn btn-primary" ${empty authors ? 'disabled' : ''}>
                    ${isEdit ? '💾 Update Book' : '➕ Create Book'}
                </button>
                <a href="<c:url value='/books'/>" class="btn btn-secondary">❌ Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
