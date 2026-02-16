# API Documentation Guide

## Accessing Swagger UI and API Documentation

### Swagger UI (Interactive API Documentation)
Once the application is running, you can access the interactive Swagger UI at:

**URL:** http://localhost:8000/swagger-ui.html

The Swagger UI provides:
- Interactive API testing interface
- Try-it-out functionality for each endpoint
- Request/response examples
- Schema documentation
- Parameter descriptions

### OpenAPI JSON Specification
The raw OpenAPI 3.0 specification (JSON format) is available at:

**URL:** http://localhost:8000/api-docs

This can be imported into tools like:
- Postman
- Insomnia
- API testing frameworks
- Code generators

---

## API Endpoints Overview

### User Management API (`/api/users`)

All user endpoints are available at the `/api/users` base path:

#### GET /api/users
- **Description:** Get all users
- **Response:** List of all users in the system

#### GET /api/users/{userId}
- **Description:** Get a specific user by ID
- **Parameters:** 
  - `userId` (path) - User identifier (e.g., "u-alice")
- **Response:** User object
- **Example:** 
  ```bash
  curl http://localhost:8000/api/users/u-alice
  ```

#### POST /api/users
- **Description:** Create a new user
- **Request Body:** User object
- **Response:** Created user with 201 status
- **Example:**
  ```bash
  curl -X POST http://localhost:8000/api/users \
    -H "Content-Type: application/json" \
    -d '{
      "id": "u-charlie",
      "roles": ["user"],
      "department": "Engineering"
    }'
  ```

#### PUT /api/users/{userId}
- **Description:** Update an existing user
- **Parameters:** 
  - `userId` (path) - User identifier
- **Request Body:** Updated user object
- **Response:** Updated user object
- **Example:**
  ```bash
  curl -X PUT http://localhost:8000/api/users/u-alice \
    -H "Content-Type: application/json" \
    -d '{
      "id": "u-alice",
      "roles": ["user", "manager"],
      "department": "Planning"
    }'
  ```

#### DELETE /api/users/{userId}
- **Description:** Delete a user
- **Parameters:** 
  - `userId` (path) - User identifier
- **Response:** Success message
- **Example:**
  ```bash
  curl -X DELETE http://localhost:8000/api/users/u-charlie
  ```

#### GET /api/users/department/{department}
- **Description:** Get all users in a specific department
- **Parameters:** 
  - `department` (path) - Department name
- **Response:** List of users in that department
- **Example:**
  ```bash
  curl http://localhost:8000/api/users/department/Planning
  ```

---

### Document Management API (`/api/docs`)

All document endpoints require the `X-User` header for authentication and are available at the `/api/docs` base path:

#### GET /api/docs
- **Description:** Get all documents
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Response:** List of all documents
- **Example:**
  ```bash
  curl -H "X-User: u-alice" http://localhost:8000/api/docs
  ```

#### GET /api/docs/{docId}
- **Description:** Get a specific document (with OPA authorization check)
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Parameters:** 
  - `docId` (path) - Document identifier
- **Response:** Document object with authorization decision
- **Authorization:** Requires "read" permission via OPA
- **Example:**
  ```bash
  curl -H "X-User: u-bob" http://localhost:8000/api/docs/doc-2
  ```

#### POST /api/docs
- **Description:** Create a new document
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Request Body:** Document object
- **Response:** Created document with 201 status
- **Example:**
  ```bash
  curl -X POST http://localhost:8000/api/docs \
    -H "X-User: u-alice" \
    -H "Content-Type: application/json" \
    -d '{
      "id": "doc-4",
      "title": "New Document",
      "ownerId": "u-alice",
      "department": "Planning"
    }'
  ```

#### PUT /api/docs/{docId}
- **Description:** Update a document (with OPA authorization check)
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Parameters:** 
  - `docId` (path) - Document identifier
- **Request Body:** Updated document object
- **Response:** Updated document with authorization decision
- **Authorization:** Requires "update" permission via OPA
- **Example:**
  ```bash
  curl -X PUT http://localhost:8000/api/docs/doc-1 \
    -H "X-User: u-alice" \
    -H "Content-Type: application/json" \
    -d '{
      "id": "doc-1",
      "title": "Updated Title",
      "ownerId": "u-alice",
      "department": "Planning"
    }'
  ```

#### DELETE /api/docs/{docId}
- **Description:** Delete a document (with OPA authorization check)
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Parameters:** 
  - `docId` (path) - Document identifier
- **Response:** Deletion confirmation with authorization decision
- **Authorization:** Requires "delete" permission via OPA
- **Example:**
  ```bash
  curl -X DELETE \
    -H "X-User: u-admin" \
    http://localhost:8000/api/docs/doc-3
  ```

#### GET /api/docs/owner/{ownerId}
- **Description:** Get all documents owned by a specific user
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Parameters:** 
  - `ownerId` (path) - Owner user ID
- **Response:** List of documents
- **Example:**
  ```bash
  curl -H "X-User: u-alice" http://localhost:8000/api/docs/owner/u-alice
  ```

#### GET /api/docs/department/{department}
- **Description:** Get all documents in a specific department
- **Headers:** 
  - `X-User` (required) - User ID for authentication
- **Parameters:** 
  - `department` (path) - Department name
- **Response:** List of documents
- **Example:**
  ```bash
  curl -H "X-User: u-bob" http://localhost:8000/api/docs/department/Architecture
  ```

---

## Demo Users

The system comes pre-loaded with these demo users:

| User ID    | Roles      | Department   | Description                    |
|------------|------------|--------------|--------------------------------|
| `u-alice`  | `user`     | Planning     | Regular user in Planning dept  |
| `u-bob`    | `manager`  | Architecture | Manager in Architecture dept   |
| `u-admin`  | `admin`    | Security     | Admin with elevated privileges |

---

## Demo Documents

The system comes pre-loaded with these demo documents:

| Doc ID   | Title                          | Owner     | Department   |
|----------|--------------------------------|-----------|--------------|
| `doc-1`  | Grid Notes                | `u-alice` | Planning     |
| `doc-2`  | Architecture Standards Draft   | `u-bob`   | Architecture |
| `doc-3`  | Ops Runbook                    | `u-alice` | Operations   |

---

## Using Swagger UI

### Step-by-Step Guide:

1. **Start the Application:**
   ```bash
   docker compose up --build
   ```
   or
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Open Swagger UI in Browser:**
   Navigate to: http://localhost:8000/swagger-ui.html

3. **Test User Endpoints:**
   - Click on "User Management" section
   - Click "GET /api/users" to expand
   - Click "Try it out" button
   - Click "Execute" button
   - View the response

4. **Test Document Endpoints (with X-User header):**
   - Click on "Document Management" section
   - Click "GET /api/docs" to expand
   - Click "Try it out" button
   - Enter a user ID in the "X-User" field (e.g., "u-alice")
   - Click "Execute" button
   - View the response with authorization details

5. **Create a New Document:**
   - Find "POST /api/docs" endpoint
   - Click "Try it out"
   - Enter "u-alice" in the X-User header field
   - Modify the request body JSON:
     ```json
     {
       "id": "doc-5",
       "title": "My New Document",
       "ownerId": "u-alice",
       "department": "Planning"
     }
     ```
   - Click "Execute"
   - Observe the 201 Created response

6. **Test Authorization (OPA):**
   - Try reading doc-2 as different users:
     - As "u-bob" (owner): Should succeed
     - As "u-alice" (different dept): May be denied depending on OPA policy
     - As "u-admin" (admin role): Should succeed

---

## Additional Debugging Tools

### H2 Console (Database Viewer)
Access the H2 database console at:

**URL:** http://localhost:8000/h2-console

**Connection Settings:**
- JDBC URL: `jdbc:h2:mem:docsdb`
- Username: `sa`
- Password: (leave empty)

This allows you to:
- View all database tables
- Execute SQL queries
- Inspect stored data

---

## Response Examples

### Successful Document Read Response
```json
{
  "doc": {
    "id": "doc-2",
    "title": "Architecture Standards Draft",
    "ownerId": "u-bob",
    "department": "Architecture"
  },
  "authz": {
    "allow": true,
    "reason": "ALLOW: user is document owner"
  }
}
```

### Authorization Denied Response
```json
{
  "timestamp": "2026-02-16T00:30:45.123",
  "status": 403,
  "error": "Forbidden",
  "message": "DENY: insufficient permissions",
  "path": "/api/docs/doc-2"
}
```

---

## API Testing with curl

### Quick Test Commands

```bash
# List all users
curl http://localhost:8000/api/users

# List all documents (as Alice)
curl -H "X-User: u-alice" http://localhost:8000/api/docs

# Read document 1 (as Alice, who owns it)
curl -H "X-User: u-alice" http://localhost:8000/api/docs/doc-1

# Try to read document 2 (as Alice, might be denied)
curl -H "X-User: u-alice" http://localhost:8000/api/docs/doc-2

# Read document 2 (as Bob, who owns it)
curl -H "X-User: u-bob" http://localhost:8000/api/docs/doc-2

# Create a new document
curl -X POST http://localhost:8000/api/docs \
  -H "X-User: u-alice" \
  -H "Content-Type: application/json" \
  -d '{
    "id": "doc-10",
    "title": "Test Document",
    "ownerId": "u-alice",
    "department": "Planning"
  }'

# Update a document
curl -X PUT http://localhost:8000/api/docs/doc-10 \
  -H "X-User: u-alice" \
  -H "Content-Type: application/json" \
  -d '{
    "id": "doc-10",
    "title": "Updated Test Document",
    "ownerId": "u-alice",
    "department": "Planning"
  }'

# Delete a document (as admin)
curl -X DELETE \
  -H "X-User: u-admin" \
  http://localhost:8000/api/docs/doc-10
```

---

## Troubleshooting

### Swagger UI not loading?
- Ensure the application is running: Check logs for startup errors
- Verify the URL: http://localhost:8000/swagger-ui.html
- Check port: Default is 8000, verify in application.properties

### Authorization failures?
- Ensure OPA service is running
- Check OPA connection in logs
- Verify `opa.base-url` in application.properties

### H2 Console not accessible?
- Verify `spring.h2.console.enabled=true` in application.properties
- Check URL: http://localhost:8000/h2-console

---

## Summary

✅ **Swagger UI:** http://localhost:8000/swagger-ui.html  
✅ **OpenAPI Docs:** http://localhost:8000/api-docs  
✅ **H2 Console:** http://localhost:8000/h2-console  
✅ **API Base Path:** http://localhost:8000/api/  

The Swagger UI provides the most user-friendly way to explore and test the API!

