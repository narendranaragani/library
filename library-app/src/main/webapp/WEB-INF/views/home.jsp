<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">📚 Library Management System</div>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/" class="active">Home</a>
        <a href="${pageContext.request.contextPath}/authors">Authors</a>
        <a href="${pageContext.request.contextPath}/books">Books</a>
    </div>
</nav>

<div class="container">
    <div class="hero">
        <h1>Welcome to the Library</h1>
        <p>Manage your books and authors with ease</p>
    </div>

    <div class="stats-grid">
        <div class="stat-card stat-blue">
            <div class="stat-icon">✍️</div>
            <div class="stat-number">${totalAuthors}</div>
            <div class="stat-label">Total Authors</div>
            <a href="${pageContext.request.contextPath}/authors" class="stat-link">View All →</a>
        </div>
        <div class="stat-card stat-green">
            <div class="stat-icon">📖</div>
            <div class="stat-number">${totalBooks}</div>
            <div class="stat-label">Total Books</div>
            <a href="${pageContext.request.contextPath}/books" class="stat-link">View All →</a>
        </div>
    </div>

    <div class="quick-actions">
        <h2>Quick Actions</h2>
        <div class="action-grid">
            <a href="${pageContext.request.contextPath}/authors/add" class="action-card">
                <span class="action-icon">➕</span>
                <span>Add Author</span>
            </a>
            <a href="${pageContext.request.contextPath}/books/add" class="action-card">
                <span class="action-icon">➕</span>
                <span>Add Book</span>
            </a>
            <a href="${pageContext.request.contextPath}/authors" class="action-card">
                <span class="action-icon">👤</span>
                <span>View Authors</span>
            </a>
            <a href="${pageContext.request.contextPath}/books" class="action-card">
                <span class="action-icon">📚</span>
                <span>View Books</span>
            </a>
        </div>
    </div>

    <div class="recent-section">
        <h2>All Books with Authors (INNER JOIN)</h2>
        <table class="table">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Author</th>
                    <th>Published</th>
                    <th>Price</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${recentBooks}" varStatus="status">
                    <tr>
                        <td>${status.count}</td>
                        <td><strong>${item.bookTitle}</strong></td>
                        <td><span class="badge">${item.genre}</span></td>
                        <td>${item.authorName}</td>
                        <td>${item.publishedYear}</td>
                        <td>$${item.price}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System | Built with Spring Boot &amp; JPA</p>
</footer>
</body>
</html>
