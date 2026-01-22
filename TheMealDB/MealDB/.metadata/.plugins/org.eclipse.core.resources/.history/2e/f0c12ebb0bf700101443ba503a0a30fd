<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Search Results</title>
    <style>
        body {
            font-family: Arial, sans-serif;
        }
        .meal-card {
            border: 1px solid #ddd;
            padding: 15px;
            margin: 15px 0;
            display: flex;
            gap: 15px;
        }
        img {
            width: 150px;
            height: auto;
        }
        a {
            text-decoration: none;
            color: #2c3e50;
            font-size: 18px;
        }
        a:hover {
            color: #e74c3c;
        }
    </style>
</head>

<body>

<h1>Search Results</h1>


<c:if test="${empty meals}">
    <p>No meals found.</p>
</c:if>

<c:forEach var="meal" items="${meals}">
    <div class="meal-card">
        <img src="${meal.strMealThumb}" alt="${meal.strMeal}">
        <div>
            <a href="/meal/${meal.idMeal}">
                ${meal.strMeal}
            </a>
            <p><b>Category:</b> ${meal.strCategory}</p>
            <p><b>Area:</b> ${meal.strArea}</p>
        </div>
    </div>
</c:forEach>

<br>
<a href="/home">⬅ Back to Home</a>

</body>
</html>
