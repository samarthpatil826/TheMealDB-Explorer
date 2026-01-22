<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<html>
<head>
    <title>
        <c:choose>
            <c:when test="${not empty meal}">
                ${meal.strMeal}
            </c:when>
            <c:otherwise>
                Meal Not Found
            </c:otherwise>
        </c:choose>
    </title>
</head>

<body>

<c:if test="${empty meal}">
    <h2>Meal not found</h2>
    <a href="/home">⬅ Back to Home</a>
</c:if>

<c:if test="${not empty meal}">

<style>
    body { font-family: Arial; background:#f8f9fa; padding:20px; }
    .container { max-width:900px; margin:auto; background:#fff; padding:20px; border-radius:8px; }
    img { width:100%; max-height:400px; object-fit:cover; border-radius:8px; }
    ul { columns:2; }
</style>

<div class="container">

    <img src="${meal.strMealThumb}" alt="${meal.strMeal}">

    <h1>${meal.strMeal}</h1>

    <p>
        <b>Category:</b> ${meal.strCategory} |
        <b>Area:</b> ${meal.strArea}
    </p>

    <h2>Ingredients</h2>
    <ul>
        <c:if test="${not empty meal.strIngredient1}"><li>${meal.strIngredient1} - ${meal.strMeasure1}</li></c:if>
        <c:if test="${not empty meal.strIngredient2}"><li>${meal.strIngredient2} - ${meal.strMeasure2}</li></c:if>
        <c:if test="${not empty meal.strIngredient3}"><li>${meal.strIngredient3} - ${meal.strMeasure3}</li></c:if>
        <c:if test="${not empty meal.strIngredient4}"><li>${meal.strIngredient4} - ${meal.strMeasure4}</li></c:if>
        <c:if test="${not empty meal.strIngredient5}"><li>${meal.strIngredient5} - ${meal.strMeasure5}</li></c:if>
        <c:if test="${not empty meal.strIngredient6}"><li>${meal.strIngredient6} - ${meal.strMeasure6}</li></c:if>
        <c:if test="${not empty meal.strIngredient7}"><li>${meal.strIngredient7} - ${meal.strMeasure7}</li></c:if>
        <c:if test="${not empty meal.strIngredient8}"><li>${meal.strIngredient8} - ${meal.strMeasure8}</li></c:if>
        <c:if test="${not empty meal.strIngredient9}"><li>${meal.strIngredient9} - ${meal.strMeasure9}</li></c:if>
        <c:if test="${not empty meal.strIngredient10}"><li>${meal.strIngredient10} - ${meal.strMeasure10}</li></c:if>
        <!-- repeat till 20 if needed -->
    </ul>

    <h2>Instructions</h2>
    <p>${meal.strInstructions}</p>

    <c:if test="${not empty meal.strYoutube}">
        <h2>Video</h2>
        <iframe width="100%" height="400"
            src="https://www.youtube.com/embed/${fn:substringAfter(meal.strYoutube,'v=')}"
            allowfullscreen>
        </iframe>
    </c:if>

    <br><a href="/home">⬅ Back to Home</a>

</div>
</c:if>

</body>
</html>
