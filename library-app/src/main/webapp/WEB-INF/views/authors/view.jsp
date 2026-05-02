<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${author.name} - Library</title>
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
        <h1>✍️ ${author.name}</h1>
        <div>
            <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" class="btn btn-warning">Edit</a>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">← Back</a>
        </div>
    </div>

    <div class="detail-card">
        <div class="detail-row">
            <span class="detail-label">ID:</span>
            <span class="detail-value">${author.id}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Name:</span>
            <span class="detail-value">${author.name}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Nationality:</span>
            <span class="detail-value">${author.nationality}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Birth Year:</span>
            <span class="detail-value">${author.birthYear}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Biography:</span>
            <span class="detail-value">${author.bio}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Books:</span>
            <span class="detail-value">${author.books.size()} book(s)</span>
        </div>
    </div>

    <c:if test="${not empty author.books}">
        <h2>Books by ${author.name}</h2>
        <table class="table">
            <thead>
                <tr><th>Title</th><th>Genre</th><th>Published</th><th>Price</th><th>Actions</th></tr>
            </thead>
            <tbody>
                <c:forEach var="book" items="${author.books}">
                    <tr>
                        <td>${book.title}</td>
                        <td><span class="badge">${book.genre}</span></td>
                        <td>${book.publishedYear}</td>
                        <td>$${book.price}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/books/edit/${book.id}" class="btn btn-sm btn-warning">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>
