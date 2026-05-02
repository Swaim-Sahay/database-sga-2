<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management - Books</title>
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
        <h2>List of Books</h2>

        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">${successMessage}</div>
        </c:if>
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-danger">${errorMessage}</div>
        </c:if>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Author Name</th>
                    <th>Author Email</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="book" items="${books}">
                    <tr>
                        <td>${book.id}</td>
                        <td>${book.title}</td>
                        <td>${book.genre}</td>
                        <td>${book.author.name}</td>
                        <td>${book.author.email}</td>
                        <td>
                            <a href="/books/edit/${book.id}" class="btn">Edit</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>
