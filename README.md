# Simple AngularJS + Spring Boot Integration Project

## Overview

This project demonstrates a basic integration between:

* **Frontend:** AngularJS (1.x)
* **Backend:** Spring Boot (Java)

The goal is to understand how a frontend application communicates with backend REST APIs.

---

## Features

* Load **Home Page** content from backend API
* Load **Contact Page** content from backend API
* Simple REST communication using HTTP GET
* Frontend served directly from Spring Boot (`static` folder)

---

## Project Structure

```
project-root/
 ├── src/main/java/...        # Spring Boot backend
 ├── src/main/resources/
 │     └── static/            # AngularJS frontend
 │           ├── index.html
 │           ├── app.js
 │           └── controller.js
 ├── pom.xml
 └── README.md
```

---

## Backend (Spring Boot)

### APIs

| Endpoint     | Method | Description          |
| ------------ | ------ | -------------------- |
| /api/home    | GET    | Returns home data    |
| /api/contact | GET    | Returns contact data |

### Sample Response

```json
{
  "title": "Home Page",
  "content": "Welcome from Spring Boot!"
}
```

---

## Frontend (AngularJS)

* Uses `$http` service to call backend APIs
* Dynamically updates UI using response data

### Example API Call

```javascript
$http.get("/api/home")
```

---

## How It Works

```
User क्लिक → AngularJS → API Call (/api/home)
        ↓
Spring Boot → Returns JSON
        ↓
AngularJS → Updates UI
```

---

## Running the Application

### 1. Start Backend

```bash
mvn spring-boot:run
```

---

### 2. Open in Browser

```
http://localhost:8080
```

---

## Key Concepts Learned

* Frontend and backend communication via REST APIs
* JSON-based data exchange
* HTTP methods and status handling
* Same-origin setup (no CORS required)
* Serving frontend from backend (`static` folder)

---

## API Communication

* Frontend sends HTTP requests
* Backend responds with JSON
* AngularJS binds data to UI
