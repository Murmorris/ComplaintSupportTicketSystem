# Postman API Testing Guide

This guide describes how to test the **Complaint & Support Ticket System** API using Postman.

## 1. Prerequisites & Setup

- **Base URL**: `http://localhost:8080`
- **Headers**: Add `Content-Type: application/json` to all `POST` and `PUT` requests.

### Postman Environment (Recommended)
Create an environment in Postman with the following variable:
- `baseUrl`: `http://localhost:8080`

---

## 2. API Workflow (Step-by-Step Testing)

For a complete test, follow this order:

### Step 1: Seed Administrative Data
Populate the database with Rwanda's administrative structure (Provinces, Districts, etc.).
- **URL**: `{{baseUrl}}/api/admin/seed/locations`
- **Method**: `POST`
- **Body**: None
- **Expected**: `200 OK` with "Administrative data seeding triggered."

### Step 2: Create a User
Create a user who will submit complaints.
- **URL**: `{{baseUrl}}/api/users`
- **Method**: `POST`
- **Body**:
  ```json
  {
    "username": "johndoe",
    "email": "john@example.com",
    "password": "securepassword123"
  }
  ```

### Step 3: Create a Category
Create a category for tickets (e.g., "Electricity", "Water").
- **URL**: `{{baseUrl}}/api/categories`
- **Method**: `POST`
- **Body**:
  ```json
  {
    "name": "Infrastructure",
    "description": "Issues related to roads and bridges"
  }
  ```

### Step 4: Submit a Support Ticket
- **URL**: `{{baseUrl}}/api/tickets`
- **Method**: `POST`
- **Body**:
  ```json
  {
    "title": "Broken Bridge in Village X",
    "description": "The main bridge connecting Village X and Y is broken.",
    "status": "OPEN",
    "priority": "HIGH",
    "creator": { "userId": 1 },
    "category": { "categoryId": 1 },
    "location": { "locationId": 1 }
  }
  ```

### Step 5: Add a Comment to the Ticket
- **URL**: `{{baseUrl}}/api/comments`
- **Method**: `POST`
- **Body**:
  ```json
  {
    "content": "Our team is investigating the bridge issue.",
    "ticket": { "ticketId": 1 },
    "author": { "userId": 1 }
  }
  ```

---

## 3. Reference: All Endpoints

### Tickets (`/api/tickets`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/tickets` | Get all tickets (Paginated) |
| `GET` | `/api/tickets/{id}` | Get ticket by ID |
| `GET` | `/api/tickets/user/{userId}` | Get tickets by user |
| `GET` | `/api/tickets/status/{status}` | Filter by status (OPEN, CLOSED, etc.) |
| `PUT` | `/api/tickets/{id}` | Update ticket details |
| `DELETE` | `/api/tickets/{id}` | Delete a ticket |

### Users (`/api/users`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/users` | List all users |
| `GET` | `/api/users/search/province?name=Kigali` | Search users by Province name |
| `GET` | `/api/users/search/district?code=101` | Search users by District code |

### Categories (`/api/categories`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/categories` | List all categories |
| `DELETE` | `/api/categories/{id}` | Remove a category |

### Comments (`/api/comments`)
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/comments/ticket/{ticketId}` | Get all comments for a specific ticket |
