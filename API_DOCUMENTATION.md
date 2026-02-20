# Employee REST API Documentation

## Overview
This is a professional RESTful API for managing employees with full validation and error handling.

## Base URL
```
http://localhost:8080/employee
```

## Endpoints

### 1. Get All Employees
**GET** `/employee`

**Response (200 OK):**
```json
[
  {
    "employee_id": 1,
    "first_name": "John",
    "last_name": "Doe",
    "title": "Software Engineer",
    "email": "john.doe@example.com"
  }
]
```

---

### 2. Get Employee by ID
**GET** `/employee/{id}`

**Path Parameters:**
- `id` (integer, required): Employee ID (must be positive)

**Response (200 OK):**
```json
{
  "employee_id": 1,
  "first_name": "John",
  "last_name": "Doe",
  "title": "Software Engineer",
  "email": "john.doe@example.com"
}
```

**Error Response (404 NOT FOUND):**
```json
{
  "timestamp": "2026-02-20T16:48:48.964Z",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Employee not found with id : '999'"
}
```

---

### 3. Create Employee
**POST** `/employee`

**Request Headers:**
```
Content-Type: application/json
```

**Request Body (Required):**
```json
{
  "employee_id": 1,
  "first_name": "John",
  "last_name": "Doe",
  "title": "Software Engineer",
  "email": "john.doe@example.com"
}
```

**Validation Rules:**
- `employee_id`: Required, not null
- `first_name`: Required, 2-50 characters
- `last_name`: Required, 2-50 characters
- `title`: Required, 2-100 characters
- `email`: Required, valid email format

**Response (201 CREATED):**
```json
{
  "employee_id": 1,
  "first_name": "John",
  "last_name": "Doe",
  "title": "Software Engineer",
  "email": "john.doe@example.com"
}
```

**Error Response (400 BAD REQUEST) - Validation Failed:**
```json
{
  "timestamp": "2026-02-20T16:48:48.964Z",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "first_name": "First name is required",
    "email": "Email should be valid",
    "last_name": "Last name must be between 2 and 50 characters"
  }
}
```

---

### 4. Update Employee (Full Update)
**PUT** `/employee/{id}`

**Path Parameters:**
- `id` (integer, required): Employee ID (must be positive)

**Request Headers:**
```
Content-Type: application/json
```

**Request Body (Required - All fields):**
```json
{
  "employee_id": 1,
  "first_name": "John",
  "last_name": "Smith",
  "title": "Senior Software Engineer",
  "email": "john.smith@example.com"
}
```

**Response (200 OK):**
```json
{
  "employee_id": 1,
  "first_name": "John",
  "last_name": "Smith",
  "title": "Senior Software Engineer",
  "email": "john.smith@example.com"
}
```

---

### 5. Partial Update Employee
**PATCH** `/employee/{id}`

**Path Parameters:**
- `id` (integer, required): Employee ID (must be positive)

**Request Headers:**
```
Content-Type: application/json
```

**Request Body (Optional fields):**
```json
{
  "email": "newemail@example.com"
}
```

Or update multiple fields:
```json
{
  "title": "Lead Software Engineer",
  "email": "john.lead@example.com"
}
```

**Response (200 OK):**
```json
{
  "employee_id": 1,
  "first_name": "John",
  "last_name": "Doe",
  "title": "Lead Software Engineer",
  "email": "john.lead@example.com"
}
```

---

### 6. Delete Employee
**DELETE** `/employee/{id}`

**Path Parameters:**
- `id` (integer, required): Employee ID (must be positive)

**Response (204 NO CONTENT):**
No response body

**Error Response (404 NOT FOUND):**
```json
{
  "timestamp": "2026-02-20T16:48:48.964Z",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Employee not found with id : '999'"
}
```

---

## Common Error Responses

### Validation Error (400)
When request body fails validation:
```json
{
  "timestamp": "2026-02-20T16:48:48.964Z",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "first_name": "First name is required",
    "email": "Email should be valid"
  }
}
```

### Resource Not Found (404)
When an employee with the given ID doesn't exist:
```json
{
  "timestamp": "2026-02-20T16:48:48.964Z",
  "status": 404,
  "error": "Resource Not Found",
  "message": "Employee not found with id : '123'"
}
```

### Server Error (500)
When an unexpected error occurs:
```json
{
  "timestamp": "2026-02-20T16:48:48.964Z",
  "status": 500,
  "error": "Internal Server Error",
  "message": "Error message details"
}
```

---

## Testing with cURL

### Create Employee
```bash
curl -X POST http://localhost:8080/employee \
  -H "Content-Type: application/json" \
  -d '{
    "employee_id": 1,
    "first_name": "John",
    "last_name": "Doe",
    "title": "Software Engineer",
    "email": "john.doe@example.com"
  }'
```

### Get All Employees
```bash
curl -X GET http://localhost:8080/employee
```

### Get Employee by ID
```bash
curl -X GET http://localhost:8080/employee/1
```

### Update Employee
```bash
curl -X PUT http://localhost:8080/employee/1 \
  -H "Content-Type: application/json" \
  -d '{
    "employee_id": 1,
    "first_name": "John",
    "last_name": "Smith",
    "title": "Senior Software Engineer",
    "email": "john.smith@example.com"
  }'
```

### Partial Update Employee
```bash
curl -X PATCH http://localhost:8080/employee/1 \
  -H "Content-Type: application/json" \
  -d '{
    "email": "newemail@example.com"
  }'
```

### Delete Employee
```bash
curl -X DELETE http://localhost:8080/employee/1
```

---

## Features

✅ **Input Validation**: All fields are validated with appropriate constraints
✅ **Proper HTTP Status Codes**: 200, 201, 204, 400, 404, 500
✅ **Global Exception Handling**: Consistent error responses across the API
✅ **RESTful Design**: Follows REST principles and best practices
✅ **Comprehensive Documentation**: Clear JavaDoc and API documentation
✅ **Path Variable Validation**: ID must be positive
✅ **Email Validation**: Email format is validated
✅ **String Length Validation**: Name and title fields have min/max constraints

