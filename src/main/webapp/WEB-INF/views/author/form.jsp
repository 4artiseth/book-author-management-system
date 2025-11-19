<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>${isEdit ? 'Edit' : 'Add'} Author</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <header>
            <h1>${isEdit ? '✏️ Edit Author' : '➕ Add New Author'}</h1>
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
                   action="${isEdit ? '/authors/'.concat(author.id) : '/authors'}" 
                   modelAttribute="author">
            
            <div class="form-group">
                <label for="name">Name: *</label>
                <form:input path="name" id="name" placeholder="Enter author name" required="true"/>
                <form:errors path="name" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="email">Email: *</label>
                <form:input path="email" type="email" id="email" placeholder="author@example.com" required="true"/>
                <form:errors path="email" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="nationality">Nationality: *</label>
                <form:input path="nationality" id="nationality" placeholder="e.g., American, British" required="true"/>
                <form:errors path="nationality" cssClass="error"/>
            </div>
            
            <div class="form-group">
                <label for="bio">Bio:</label>
                <form:textarea path="bio" id="bio" 
                              placeholder="Brief biography of the author" 
                              rows="5"/>
                <form:errors path="bio" cssClass="error"/>
            </div>
            
            <div class="action-buttons">
                <button type="submit" class="btn btn-primary">
                    ${isEdit ? '💾 Update Author' : '➕ Create Author'}
                </button>
                <a href="<c:url value='/authors'/>" class="btn btn-secondary">❌ Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
