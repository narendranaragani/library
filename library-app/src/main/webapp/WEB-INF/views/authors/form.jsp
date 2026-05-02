<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${editMode ? 'Edit' : 'Add'} Author - Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">📚 Library Management System</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/authors" class="active">Authors</a>
        <a href="${pageContext.request.contextPath}/books">Books</a>
    </div>
</nav>

<div class="container">
    <div class="page-header">
        <h1>${editMode ? '✏️ Edit Author' : '➕ Add Author'}</h1>
        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">← Back to Authors</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="form-card">
        <form:form method="post"
                   action="${pageContext.request.contextPath}/authors/${editMode ? 'edit/'.concat(author.id) : 'add'}"
                   modelAttribute="author">
            <div class="form-group">
                <label for="name">Full Name *</label>
                <form:input path="name" id="name" class="form-control" placeholder="e.g. George Orwell"/>
                <form:errors path="name" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="nationality">Nationality *</label>
                <form:input path="nationality" id="nationality" class="form-control" placeholder="e.g. British"/>
                <form:errors path="nationality" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="birthYear">Birth Year</label>
                <form:input path="birthYear" id="birthYear" class="form-control" type="number" placeholder="e.g. 1903"/>
                <form:errors path="birthYear" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="bio">Biography</label>
                <form:textarea path="bio" id="bio" class="form-control" rows="4"
                               placeholder="Short biography of the author..."/>
                <form:errors path="bio" cssClass="field-error"/>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    ${editMode ? '💾 Update Author' : '✅ Add Author'}
                </button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>
