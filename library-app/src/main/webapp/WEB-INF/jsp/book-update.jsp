<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management - Update Book</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
</head>
<body>
    <header>
        <div class="container">
            <div id="branding">
                <h1>Library Management System</h1>
            </div>
            <nav>
                <ul>
                    <li><a href="/books">Home</a></li>
                    <li><a href="/books/new">Add Book</a></li>
                </ul>
            </nav>
        </div>
    </header>

    <div class="container table-container">
        <h2>Update Book Details</h2>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <form action="/books/update/${book.id}" method="post">
            <div class="form-group">
                <label for="title">Title:</label>
                <input type="text" id="title" name="title" value="${book.title}" required>
            </div>
            <div class="form-group">
                <label for="genre">Genre:</label>
                <input type="text" id="genre" name="genre" value="${book.genre}" required>
            </div>
            <div class="form-group">
                <label for="author">Author:</label>
                <select id="author" name="author" required>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}" <c:if test="${author.id == book.author.id}">selected</c:if> >${author.name}</option>
                    </c:forEach>
                </select>
            </div>
            <button type="submit" class="btn">Update Book</button>
        </form>
    </div>
</body>
</html>
