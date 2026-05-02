<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Authors - Library</title>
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
        <h1>✍️ Authors</h1>
        <a href="${pageContext.request.contextPath}/authors/add" class="btn btn-primary">+ Add Author</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <table class="table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Nationality</th>
                <th>Birth Year</th>
                <th>Bio</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="author" items="${authors}">
                <tr>
                    <td>${author.id}</td>
                    <td><strong>${author.name}</strong></td>
                    <td>${author.nationality}</td>
                    <td>${author.birthYear}</td>
                    <td class="bio-cell">${author.bio}</td>
                    <td class="actions">
                        <a href="${pageContext.request.contextPath}/authors/view/${author.id}" class="btn btn-sm btn-info">View</a>
                        <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" class="btn btn-sm btn-warning">Edit</a>
                        <form action="${pageContext.request.contextPath}/authors/delete/${author.id}" method="post" style="display:inline;"
                              onsubmit="return confirm('Delete this author?');">
                            <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty authors}">
                <tr><td colspan="6" class="empty-state">No authors found. <a href="${pageContext.request.contextPath}/authors/add">Add one!</a></td></tr>
            </c:if>
        </tbody>
    </table>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>
