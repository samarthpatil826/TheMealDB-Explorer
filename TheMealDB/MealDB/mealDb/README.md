# TheMealDB Explorer
    A full-stack web application that explores meals and recipes using TheMealDB API.


## Features

* Search meals by name
* Browse meals by category
* View detailed recipe information
* Get a random meal suggestion
* Embedded YouTube recipe videos
* Server-side caching using Caffeine
* Responsive UI using JSP + CSS


## Tech Stack

### Backend
* Java 17
* Spring Boot
* Spring MVC
* RestTemplate
* Caffeine Cache

### Frontend
* JSP
* JSTL
* HTML5
* CSS3

### API
* TheMealDB Public API


## Architecture

The application follows a layered architecture:

Browser -> Controller -> Service -> Client -> External API

- Controller handles HTTP requests and views
- Service layer contains business logic and caching
- Client layer communicates with TheMealDB API
- UI is rendered using JSP views


## Internal API Endpoints

| Endpoint             | Description         |
|----------------------|---------------------|
| /home                | Home page           |
| /search?name=chicken | Search meal by name |
| /meal/{id}           | Get meal details    |
| /categories          | List all categories |
| /category/{name}     | Meals by category   |
| /random              | Random meal         |



## Caching Details
    Caching reduces repeated calls to TheMealDB API and improves response time.

* Cache Provider: Caffeine
* Max Size: 100 entries
* Expiry: 10 minutes after write


## How to Run the Project

### Requirements
- Java 17+
- Maven
- Internet connection

### Steps
1. Clone the repository
2. Open the project in Eclipse / IntelliJ
3. Run `MealDbApplication.java`
4. Open browser: http://localhost:8080/home


## Configuration
Application configuration is defined in `application.properties`:

* Server Port: 8080
* View Resolver: JSP
* TheMealDB Base URL
* Caffeine Cache configuration


## Error Handling

* Graceful error pages using `error.jsp`
* Handles invalid requests and empty responses
