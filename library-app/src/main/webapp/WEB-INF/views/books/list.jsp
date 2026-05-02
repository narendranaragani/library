<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Books - Library</title>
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
        <h1>📖 Books</h1>
        <a href="${pageContext.request.contextPath}/books/add" class="btn btn-primary">+ Add Book</a>
    </div>

    <c:if test="${not empty successMessage}">
        <div class="alert alert-success">${successMessage}</div>
    </c:if>
    <c:if test="${not empty errorMessage}">
        <div class="alert alert-error">${errorMessage}</div>
    </c:if>

    <p class="result-note">Showing results from <strong>INNER JOIN</strong> between Books and Authors tables.</p>

    <table class="table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Genre</th>
                <th>Published</th>
                <th>ISBN</th>
                <th>Price</th>
                <th>Author</th>
                <th>Nationality</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="item" items="${books}">
                <tr>
                    <td>${item.bookId}</td>
                    <td><strong>${item.bookTitle}</strong></td>
                    <td><span class="badge">${item.genre}</span></td>
                    <td>${item.publishedYear}</td>
                    <td><small>${item.isbn}</small></td>
                    <td>$${item.price}</td>
                    <td>${item.authorName}</td>
                    <td>${item.nationality}</td>
                    <td class="actions">
                        <a href="${pageContext.request.contextPath}/books/view/${item.bookId}" class="btn btn-sm btn-info">View</a>
                        <a href="${pageContext.request.contextPath}/books/edit/${item.bookId}" class="btn btn-sm btn-warning">Edit</a>
                        <form action="${pageContext.request.contextPath}/books/delete/${item.bookId}" method="post" style="display:inline;"
                              onsubmit="return confirm('Delete this book?');">
                            <button type="submit" class="btn btn-sm btn-danger">Delete</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty books}">
                <tr><td colspan="9" class="empty-state">No books found. <a href="${pageContext.request.contextPath}/books/add">Add one!</a></td></tr>
            </c:if>
        </tbody>
    </table>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>
