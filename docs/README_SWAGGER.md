# Quick Start Guide - API Documentation & Swagger UI

## 🚀 Accessing the API Documentation

Once your application is running, you can access the interactive API documentation:

### **Swagger UI (Interactive Documentation)**
```
http://localhost:8000/swagger-ui.html
```

### **OpenAPI JSON Specification**
```
http://localhost:8000/api-docs
```

### **H2 Database Console**
```
http://localhost:8000/h2-console
```
- JDBC URL: `jdbc:h2:mem:docsdb`
- Username: `sa`
- Password: (empty)

---

## 📋 What's Available

### 1. **User Management API** (`/api/users`)
Full CRUD operations for user management:
- `GET /api/users` - List all users
- `GET /api/users/{userId}` - Get user by ID
- `POST /api/users` - Create new user
- `PUT /api/users/{userId}` - Update user
- `DELETE /api/users/{userId}` - Delete user
- `GET /api/users/department/{department}` - Get users by department

### 2. **Document Management API** (`/api/docs`)
Full CRUD with OPA authorization:
- `GET /api/docs` - List all documents (requires X-User header)
- `GET /api/docs/{docId}` - Get document with authorization check
- `POST /api/docs` - Create new document
- `PUT /api/docs/{docId}` - Update document with authorization
- `DELETE /api/docs/{docId}` - Delete document with authorization
- `GET /api/docs/owner/{ownerId}` - Get documents by owner
- `GET /api/docs/department/{department}` - Get documents by department

---

## 🎯 How to Test with Swagger UI

1. **Start the application:**
   ```bash
   docker compose up --build
   ```

2. **Open browser and navigate to:**
   ```
   http://localhost:8000/swagger-ui.html
   ```

3. **You'll see two API sections:**
   - 📁 **Document Management** - Document CRUD with OPA authorization
   - 👥 **User Management** - User CRUD operations

4. **Test an endpoint:**
   - Click on any endpoint to expand it
   - Click the **"Try it out"** button
   - Fill in required parameters (e.g., X-User header for document endpoints)
   - Click **"Execute"**
   - View the response below

5. **Example: Read a document**
   - Find `GET /api/docs/{docId}`
   - Click "Try it out"
   - Enter `doc-1` for docId
   - Enter `u-alice` for X-User header
   - Click "Execute"
   - See the document and authorization decision

---

## 🧪 Quick Test Commands

### Test User API:
```bash
# Get all users
curl http://localhost:8000/api/users

# Get specific user
curl http://localhost:8000/api/users/u-alice

# Create a new user
curl -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{"id":"u-charlie","roles":["user"],"department":"Engineering"}'
```

### Test Document API:
```bash
# List all documents
curl -H "X-User: u-alice" http://localhost:8000/api/docs

# Read a document (with authorization)
curl -H "X-User: u-bob" http://localhost:8000/api/docs/doc-2

# Create a document
curl -X POST http://localhost:8000/api/docs \
  -H "X-User: u-alice" \
  -H "Content-Type: application/json" \
  -d '{"id":"doc-4","title":"New Doc","ownerId":"u-alice","department":"Planning"}'

# Delete a document (requires authorization)
curl -X DELETE -H "X-User: u-admin" http://localhost:8000/api/docs/doc-3
```

---

## 📦 Demo Data

### Pre-loaded Users:
- **u-alice** - Regular user, Planning department
- **u-bob** - Manager, Architecture department
- **u-admin** - Admin, Security department

### Pre-loaded Documents:
- **doc-1** - "Grid Study Notes" (owned by u-alice, Planning)
- **doc-2** - "Architecture Standards Draft" (owned by u-bob, Architecture)
- **doc-3** - "Ops Runbook" (owned by u-alice, Operations)

---

## 🔑 Key Features

✅ **Interactive Documentation** - Try out APIs directly in your browser  
✅ **Full CRUD Operations** - Complete Create, Read, Update, Delete support  
✅ **OPA Authorization** - Document operations include authorization checks  
✅ **Request/Response Examples** - See what to send and what to expect  
✅ **Schema Documentation** - Detailed entity and field descriptions  
✅ **Filtering Support** - Query by owner or department  

---

## 📚 Additional Documentation

For comprehensive API documentation, see:
- **[API_DOCUMENTATION.md](./API_DOCUMENTATION.md)** - Complete API reference with examples
- **[DATABASE_MIGRATION.md](./DATABASE_MIGRATION.md)** - Database setup and migration guide

---

## 🔧 Technologies Used

- **Spring Boot 4.0.2** - Application framework
- **Spring Data JPA** - Database access
- **Hibernate** - ORM
- **H2 Database** - In-memory database
- **Springdoc OpenAPI 2.8.4** - API documentation
- **Swagger UI** - Interactive API explorer
- **OPA (Open Policy Agent)** - Authorization policy engine

---

## ❓ Need Help?

- **Swagger UI not loading?** Check that the app is running on port 8000
- **Authorization failures?** Ensure OPA service is running and configured
- **Can't see data?** Check H2 console to verify database initialization

**Happy API Testing! 🎉**

