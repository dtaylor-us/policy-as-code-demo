# 📖 Documentation Index

## 🚀 Quick Start

**Want to test the API right now?**

1. Start the app: `docker compose up --build`
2. Open: **http://localhost:8000/swagger-ui.html**
3. Start testing!

---

## 📚 Documentation Files

### 🎯 For API Users

#### [HOW_TO_ACCESS_SWAGGER.md](./HOW_TO_ACCESS_SWAGGER.md) ⭐ START HERE
**Visual guide with step-by-step instructions**
- How to access Swagger UI
- Testing your first API call
- Screenshots and examples
- Troubleshooting tips
- **Best for: First-time users**

#### [README_SWAGGER.md](./README_SWAGGER.md) 
**Quick reference guide**
- Direct links to all tools
- Quick test commands
- Demo data reference
- Key features overview
- **Best for: Quick lookups**

#### [API_DOCUMENTATION.md](./API_DOCUMENTATION.md)
**Complete API reference**
- All endpoints documented
- Request/response examples
- curl command examples
- Authentication details
- **Best for: Comprehensive reference**

---

### 🔧 For Developers

#### [API_IMPLEMENTATION_SUMMARY.md](./API_IMPLEMENTATION_SUMMARY.md)
**Technical implementation details**
- What was implemented
- Files created/modified
- Code structure
- OpenAPI annotations
- **Best for: Understanding the implementation**

#### [DATABASE_MIGRATION.md](./DATABASE_MIGRATION.md)
**Database setup and migration**
- Hibernate/JPA configuration
- Entity definitions
- Repository layer
- Service layer
- **Best for: Database and backend understanding**

---

## 🌐 Access Points

### Swagger UI (Interactive API Documentation)
```
http://localhost:8000/swagger-ui.html
```
**Best for:** Testing APIs interactively in your browser

### OpenAPI Specification (JSON)
```
http://localhost:8000/api-docs
```
**Best for:** Importing into Postman, code generators, etc.

### H2 Database Console
```
http://localhost:8000/h2-console
```
**Best for:** Viewing database contents
- JDBC URL: `jdbc:h2:mem:docsdb`
- Username: `sa`
- Password: (empty)

---

## 🎯 API Endpoints Summary

### User Management API
**Base Path:** `/api/users`  
**Authentication:** None required

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/users | List all users |
| GET | /api/users/{userId} | Get user by ID |
| POST | /api/users | Create user |
| PUT | /api/users/{userId} | Update user |
| DELETE | /api/users/{userId} | Delete user |
| GET | /api/users/department/{dept} | Get users by department |

### Document Management API  
**Base Path:** `/api/docs`  
**Authentication:** X-User header required

| Method | Endpoint | Description | OPA Check |
|--------|----------|-------------|-----------|
| GET | /api/docs | List all documents | No |
| GET | /api/docs/{docId} | Get document | Yes (read) |
| POST | /api/docs | Create document | No |
| PUT | /api/docs/{docId} | Update document | Yes (update) |
| DELETE | /api/docs/{docId} | Delete document | Yes (delete) |
| GET | /api/docs/owner/{ownerId} | Get docs by owner | No |
| GET | /api/docs/department/{dept} | Get docs by department | No |

---

## 👥 Demo Users

| User ID | Roles | Department | Use Case |
|---------|-------|------------|----------|
| u-alice | user | Planning | Regular user, owns doc-1 & doc-3 |
| u-bob | manager | Architecture | Manager, owns doc-2 |
| u-admin | admin | Security | Admin with elevated permissions |

---

## 📄 Demo Documents

| Doc ID | Title | Owner | Department |
|--------|-------|-------|------------|
| doc-1 | Grid Study Notes | u-alice | Planning |
| doc-2 | Architecture Standards Draft | u-bob | Architecture |
| doc-3 | Ops Runbook | u-alice | Operations |

---

## 🧪 Quick Test Commands

### Test User API
```bash
# Get all users
curl http://localhost:8000/api/users

# Get specific user
curl http://localhost:8000/api/users/u-alice

# Create user
curl -X POST http://localhost:8000/api/users \
  -H "Content-Type: application/json" \
  -d '{"id":"u-test","roles":["user"],"department":"Test"}'
```

### Test Document API
```bash
# List all docs
curl -H "X-User: u-alice" http://localhost:8000/api/docs

# Read doc (with authorization)
curl -H "X-User: u-bob" http://localhost:8000/api/docs/doc-2

# Create doc
curl -X POST http://localhost:8000/api/docs \
  -H "X-User: u-alice" \
  -H "Content-Type: application/json" \
  -d '{"id":"doc-4","title":"New Doc","ownerId":"u-alice","department":"Planning"}'
```

---

## 🔑 Key Features

✅ **Interactive Swagger UI** - Test APIs in your browser  
✅ **Full CRUD Operations** - Complete Create, Read, Update, Delete  
✅ **OPA Authorization** - Policy-based access control  
✅ **Request/Response Examples** - See what to send and expect  
✅ **Schema Documentation** - Detailed entity descriptions  
✅ **Department & Owner Filtering** - Query by attributes  
✅ **H2 Database Console** - View data directly  
✅ **OpenAPI 3.0 Spec** - Standard API documentation  

---

## 📁 Project Structure

```
docs-api/
├── src/main/java/us/dtaylor/docsapi/
│   ├── DocsApiApplication.java          # Main application
│   ├── config/
│   │   └── OpenApiConfig.java           # OpenAPI/Swagger config
│   ├── controller/
│   │   ├── DocsController.java          # Document API endpoints
│   │   ├── UserController.java          # User API endpoints
│   │   └── ApiExceptionHandler.java     # Error handling
│   ├── service/
│   │   ├── DocService.java              # Document business logic
│   │   ├── UserService.java             # User business logic
│   │   └── AuthzService.java            # OPA authorization
│   ├── repository/
│   │   ├── DocRepository.java           # Document data access
│   │   ├── UserRepository.java          # User data access
│   │   └── DataInitializer.java         # Demo data loader
│   ├── model/
│   │   ├── Doc.java                     # Document entity
│   │   └── User.java                    # User entity
│   ├── dto/
│   │   ├── OpaDecision.java             # Authorization decision
│   │   └── OpaResponse.java             # OPA response wrapper
│   └── exception/
│       ├── ForbiddenException.java      # 403 errors
│       ├── NotFoundException.java       # 404 errors
│       └── UnauthorizedException.java   # 401 errors
├── src/main/resources/
│   └── application.properties           # Configuration
├── pom.xml                              # Maven dependencies
├── Dockerfile                           # Container build
├── API_DOCUMENTATION.md                 # Complete API reference
├── API_IMPLEMENTATION_SUMMARY.md        # Implementation details
├── DATABASE_MIGRATION.md                # Database guide
├── HOW_TO_ACCESS_SWAGGER.md            # Swagger UI guide
├── README_SWAGGER.md                    # Quick start
└── DOCUMENTATION_INDEX.md               # This file
```

---

## 🛠️ Technologies Used

- **Spring Boot 4.0.2** - Application framework
- **Spring Data JPA** - Database access layer
- **Hibernate** - ORM (Object-Relational Mapping)
- **H2 Database** - In-memory database
- **Springdoc OpenAPI 2.8.4** - API documentation
- **Swagger UI** - Interactive API explorer
- **OPA** - Open Policy Agent for authorization
- **Maven** - Build tool
- **Docker** - Containerization

---

## 📖 Learning Path

### 1. First Time User
Start here → [HOW_TO_ACCESS_SWAGGER.md](./HOW_TO_ACCESS_SWAGGER.md)

### 2. Want Quick Commands
Go to → [README_SWAGGER.md](./README_SWAGGER.md)

### 3. Need Complete Reference
Read → [API_DOCUMENTATION.md](./API_DOCUMENTATION.md)

### 4. Understanding Implementation
Study → [API_IMPLEMENTATION_SUMMARY.md](./API_IMPLEMENTATION_SUMMARY.md)

### 5. Database Details
See → [DATABASE_MIGRATION.md](./DATABASE_MIGRATION.md)

---

## ❓ Common Questions

### How do I access Swagger UI?
Open http://localhost:8000/swagger-ui.html in your browser

### Do I need authentication?
- User API: No authentication needed
- Document API: Yes, requires X-User header

### How do I test authorization?
Try accessing the same document with different users (u-alice, u-bob, u-admin)

### Can I use Postman?
Yes! Import the OpenAPI spec from http://localhost:8000/api-docs

### Where's the database?
It's in-memory (H2). Access console at http://localhost:8000/h2-console

### How do I add new users?
Use POST /api/users or add them in DataInitializer.java

---

## 🎯 Next Steps

1. ✅ Start the application
2. ✅ Open Swagger UI
3. ✅ Test the User API (no auth required)
4. ✅ Test the Document API (with X-User header)
5. ✅ Try different users to see OPA authorization
6. ✅ Create new users and documents
7. ✅ View database in H2 console
8. ✅ Export OpenAPI spec for other tools

---

## 💡 Pro Tips

- **Bookmark Swagger UI** for quick access
- **Use u-admin** when testing to avoid permission issues
- **Check H2 Console** to see actual database state
- **Copy curl commands** from Swagger UI responses
- **Test authorization** with different user combinations

---

## 🎉 Summary

You now have:
- ✅ Full REST API for Users and Documents
- ✅ Interactive Swagger UI documentation
- ✅ OPA authorization integration
- ✅ Comprehensive documentation
- ✅ Working demo with test data
- ✅ Database console access

**Access Swagger UI:** http://localhost:8000/swagger-ui.html

Happy API Testing! 🚀

