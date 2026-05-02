<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${editMode ? 'Edit' : 'Add'} Book - Library</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">📚 Library Management System</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
        <a href="${pageContext.request.contextPath}/books" class="active">Books</a>
    </div>
</nav>

<div class="container">
    <div class="page-header">
        <h1>${editMode ? '✏️ Edit Book' : '➕ Add Book'}</h1>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">← Back to Books</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <div class="form-card">
        <form:form method="post"
                   action="${pageContext.request.contextPath}/books/${editMode ? 'edit/'.concat(book.id) : 'add'}"
                   modelAttribute="book">
            <div class="form-group">
                <label for="title">Book Title *</label>
                <form:input path="title" id="title" class="form-control" placeholder="e.g. 1984"/>
                <form:errors path="title" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="genre">Genre *</label>
                <form:input path="genre" id="genre" class="form-control" placeholder="e.g. Dystopian"/>
                <form:errors path="genre" cssClass="field-error"/>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="publishedYear">Published Year</label>
                    <form:input path="publishedYear" id="publishedYear" class="form-control" type="number" placeholder="e.g. 1949"/>
                    <form:errors path="publishedYear" cssClass="field-error"/>
                </div>

                <div class="form-group">
                    <label for="price">Price ($)</label>
                    <form:input path="price" id="price" class="form-control" type="number" step="0.01" placeholder="e.g. 9.99"/>
                    <form:errors path="price" cssClass="field-error"/>
                </div>
            </div>

            <div class="form-group">
                <label for="isbn">ISBN</label>
                <form:input path="isbn" id="isbn" class="form-control" placeholder="e.g. ISBN-0001"/>
                <form:errors path="isbn" cssClass="field-error"/>
            </div>

            <div class="form-group">
                <label for="authorId">Author *</label>
                <select name="authorId" id="authorId" class="form-control" required>
                    <option value="">-- Select Author --</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}"
                            <c:if test="${book.author != null && book.author.id == author.id}">selected</c:if>>
                            ${author.name} (${author.nationality})
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    ${editMode ? '💾 Update Book' : '✅ Add Book'}
                </button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>
