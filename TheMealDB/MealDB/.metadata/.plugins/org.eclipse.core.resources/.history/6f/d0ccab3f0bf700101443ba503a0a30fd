<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>TheMealDB Explorer</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
        }

        .container {
            max-width: 900px;
            margin: 40px auto;
            background: #fff;
            padding: 30px;
            border-radius: 10px;
        }

        h1 {
            margin-bottom: 10px;
        }

        .card {
            border: 1px solid #ddd;
            padding: 20px;
            border-radius: 8px;
            margin-top: 20px;
        }

        input {
            padding: 10px;
            width: 250px;
        }

        button {
            padding: 10px 15px;
            background: #3498db;
            color: white;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        a {
            color: #3498db;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>🍽️ TheMealDB Explorer</h1>
	<br><br>


    <div class="card">
        <h3>🔍 Search Meal</h3>
        <form action="/search" method="get">
            <input type="text" name="name" placeholder="Enter meal name" required><br><br>
            <button type="submit">Search</button>
        </form>

    </div>
	
	<div class="card">
	<p style="margin-top:10px;">
	            <a href="/all">Browse Categories →</a>
	        </p>
	    </div>

  
    <div class="card">
        <h3>🎲 Random Recipe</h3>
        <a href="/random">
            <button>Feeling hungry?</button>
        </a>
    </div>

</div>

</body>
</html>
