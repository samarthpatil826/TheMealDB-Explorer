<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>


<html>
<head>
    <title>Meal Categories</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 20px;
        }

        h1 {
            text-align: center;
            margin-bottom: 30px;
        }

        .grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
            gap: 20px;
        }

        .card {
            background: white;
            border-radius: 8px;
            padding: 15px;
            text-align: center;
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
            transition: transform 0.2s;
        }

        .card:hover {
            transform: scale(1.03);
        }

        img {
            width: 100%;
            height: 140px;
            object-fit: contain;
        }

        a {
            text-decoration: none;
            color: #2c3e50;
            font-weight: bold;
            display: block;
            margin-top: 10px;
        }

        .back {
            display: block;
            margin-top: 30px;
            text-align: center;
        }
    </style>
</head>

<body>

<h1>Browse Categories</h1>

<c:if test="${empty categories}">
    <p style="text-align:center;">No categories found.</p>
</c:if>

<div class="grid">
    <c:forEach var="cat" items="${categories}">
        <div class="card">
            <img src="${cat.strCategoryThumb}" alt="${cat.strCategory}">
            <a href="/category/${cat.strCategory}">
                ${cat.strCategory}
            </a>
        </div>
    </c:forEach>
</div>

<a class="back" href="/home">⬅ Back to Home</a>

</body>
</html>
