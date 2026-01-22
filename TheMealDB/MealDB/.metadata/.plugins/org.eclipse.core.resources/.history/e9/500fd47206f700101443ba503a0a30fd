<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>${category} Meals</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 20px;
        }

        h1 {
            text-align: center;
            margin-bottom: 25px;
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
            height: 160px;
            object-fit: cover;
            border-radius: 6px;
        }

        a {
            display: block;
            margin-top: 10px;
            font-weight: bold;
            text-decoration: none;
            color: #2c3e50;
        }

        a:hover {
            color: #e74c3c;
        }

        .back {
            display: block;
            margin-top: 30px;
            text-align: center;
        }
    </style>
</head>

<body>

<h1>${category} Meals</h1>

<c:if test="${empty meal}">
    <p style="text-align:center;">No meals found for this category.</p>
</c:if>

<div class="grid">
    <c:forEach var="m" items="${meal}">
        <div class="card">
            <img src="${m.strMealThumb}" alt="${m.strMeal}">
            <a href="/meal/${m.idMeal}">
                ${m.strMeal}
            </a>
        </div>
    </c:forEach>
</div>

<a class="back" href="/all">⬅ Back to Categories</a>

</body>
</html>
