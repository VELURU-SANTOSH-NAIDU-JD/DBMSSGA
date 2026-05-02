<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${book.id == null ? 'Add Book' : 'Edit Book'}</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css' />" />
</head>
<body>
    <div class="container form-container">
        <h2>${book.id == null ? 'Add New Book' : 'Edit Book'}</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>

        <form action="${book.id == null ? '/add' : '/edit/'.concat(book.id)}" method="post" class="custom-form">
            <div class="form-group">
                <label for="title">Title</label>
                <input type="text" id="title" name="title" value="${book.title}" required />
            </div>

            <div class="form-group">
                <label for="isbn">ISBN</label>
                <input type="text" id="isbn" name="isbn" value="${book.isbn}" required />
            </div>

            <div class="form-group">
                <label for="author">Author</label>
                <select id="author" name="author.id" required>
                    <option value="">Select Author...</option>
                    <c:forEach var="author" items="${authors}">
                        <option value="${author.id}" ${author.id == book.author.id ? 'selected' : ''}>
                            ${author.name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">${book.id == null ? 'Save Book' : 'Update Book'}</button>
                <a href="<c:url value='/' />" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>
