<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${book.title} - Library</title>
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
        <h1>📖 ${book.title}</h1>
        <div>
            <a href="${pageContext.request.contextPath}/books/edit/${book.id}" class="btn btn-warning">Edit</a>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">← Back</a>
        </div>
    </div>

    <div class="detail-card">
        <div class="detail-row">
            <span class="detail-label">ID:</span>
            <span class="detail-value">${book.id}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Title:</span>
            <span class="detail-value">${book.title}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Genre:</span>
            <span class="detail-value"><span class="badge">${book.genre}</span></span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Published Year:</span>
            <span class="detail-value">${book.publishedYear}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">ISBN:</span>
            <span class="detail-value">${book.isbn}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Price:</span>
            <span class="detail-value">$${book.price}</span>
        </div>
        <div class="detail-row">
            <span class="detail-label">Author:</span>
            <span class="detail-value">
                <a href="${pageContext.request.contextPath}/authors/view/${book.author.id}">${book.author.name}</a>
                (${book.author.nationality})
            </span>
        </div>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>
