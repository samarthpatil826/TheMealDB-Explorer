<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<html>
<head>
    <title>Random Meal</title>
</head>
<body>

<h1>${meal.strMeal}</h1>

<img src="${meal.strMealThumb}" width="300"/>

<p><b>Category:</b> ${meal.strCategory}</p>
<p><b>Area:</b> ${meal.strArea}</p>

<h3>Instructions</h3>
<p>${meal.strInstructions}</p>

<a href="${meal.strYoutube}" target="_blank">Watch on YouTube</a>

</body>
</html>
