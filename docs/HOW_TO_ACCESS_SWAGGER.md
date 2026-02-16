# 📖 How to Access Swagger UI & API Documentation

## 🎯 Quick Access Links

Once your application is running on **port 8000**, use these URLs:

```
┌─────────────────────────────────────────────────────────────┐
│                                                               │
│  🌐 SWAGGER UI (Interactive API Documentation)               │
│                                                               │
│     http://localhost:8000/swagger-ui.html                    │
│                                                               │
│  📄 OpenAPI Specification (JSON)                             │
│                                                               │
│     http://localhost:8000/api-docs                           │
│                                                               │
│  🗄️  H2 Database Console                                     │
│                                                               │
│     http://localhost:8000/h2-console                         │
│                                                               │
└─────────────────────────────────────────────────────────────┘
```

---

## 🚀 Getting Started

### Step 1: Start the Application

```bash
# Using Docker (recommended)
docker compose up --build

# OR using Maven
./mvnw spring-boot:run
```

Wait for the application to fully start. You should see:
```
Started DocsApiApplication in X.XXX seconds
```

### Step 2: Open Swagger UI

Open your web browser and navigate to:
```
http://localhost:8000/swagger-ui.html
```

### Step 3: Explore the APIs

You will see **two main API groups**:

```
┌─────────────────────────────────────────────────────────────┐
│                                                               │
│  📁 Document Management                                       │
│     APIs for managing documents with OPA authorization        │
│                                                               │
│     • GET    /api/docs                                        │
│     • GET    /api/docs/{docId}                                │
│     • POST   /api/docs                                        │
│     • PUT    /api/docs/{docId}                                │
│     • DELETE /api/docs/{docId}                                │
│     • GET    /api/docs/owner/{ownerId}                        │
│     • GET    /api/docs/department/{department}                │
│                                                               │
│  👥 User Management                                           │
│     APIs for managing users in the system                     │
│                                                               │
│     • GET    /api/users                                       │
│     • GET    /api/users/{userId}                              │
│     • POST   /api/users                                       │
│     • PUT    /api/users/{userId}                              │
│     • DELETE /api/users/{userId}                              │
│     • GET    /api/users/department/{department}               │
│                                                               │
└─────────────────────────────────────────────────────────────┘
```

---

## 🧪 Testing Your First API Call

### Example 1: Get All Users (No Auth Required)

1. Click on **"User Management"** to expand
2. Click on **"GET /api/users"**
3. Click the **"Try it out"** button
4. Click **"Execute"**
5. See the response with all users:

```json
[
  {
    "id": "u-alice",
    "roles": ["user"],
    "department": "Planning"
  },
  {
    "id": "u-bob",
    "roles": ["manager"],
    "department": "Architecture"
  },
  {
    "id": "u-admin",
    "roles": ["admin"],
    "department": "Security"
  }
]
```

### Example 2: Get Documents (Requires X-User Header)

1. Click on **"Document Management"** to expand
2. Click on **"GET /api/docs"**
3. Click the **"Try it out"** button
4. In the **"X-User"** field, enter: `u-alice`
5. Click **"Execute"**
6. See the list of documents

### Example 3: Read a Document with Authorization

1. Find **"GET /api/docs/{docId}"**
2. Click **"Try it out"**
3. Enter `doc-1` in the **docId** field
4. Enter `u-alice` in the **X-User** field
5. Click **"Execute"**
6. See the document AND authorization decision:

```json
{
  "doc": {
    "id": "doc-1",
    "title": "Grid Study Notes",
    "ownerId": "u-alice",
    "department": "Planning"
  },
  "authz": {
    "allow": true,
    "reason": "ALLOW: user is document owner"
  }
}
```

---

## 🔑 Authentication Requirements

### User API Endpoints
**No authentication required** - Can be called directly

### Document API Endpoints
**Requires X-User header** - Must specify which user is making the request

Available test users:
- `u-alice` - Regular user, Planning department
- `u-bob` - Manager, Architecture department
- `u-admin` - Admin, Security department

---

## 📝 Creating New Resources

### Create a New User

1. Find **"POST /api/users"**
2. Click **"Try it out"**
3. Modify the request body:
```json
{
  "id": "u-charlie",
  "roles": ["user"],
  "department": "Engineering"
}
```
4. Click **"Execute"**
5. You'll get a **201 Created** response

### Create a New Document

1. Find **"POST /api/docs"**
2. Click **"Try it out"**
3. Enter `u-alice` in the **X-User** field
4. Modify the request body:
```json
{
  "id": "doc-5",
  "title": "My New Document",
  "ownerId": "u-alice",
  "department": "Planning"
}
```
5. Click **"Execute"**
6. You'll get a **201 Created** response

---

## 🎨 Swagger UI Features

### What You Can Do:

✅ **View all endpoints** - See every API operation available  
✅ **Try it out** - Execute API calls directly from the browser  
✅ **See examples** - View request and response examples  
✅ **Check schemas** - Understand data structures  
✅ **Test authorization** - Try different users and see OPA decisions  
✅ **Copy curl commands** - Get curl examples for command line  
✅ **View responses** - See actual HTTP responses  

### UI Sections:

```
┌────────────────────────────────────────────────────┐
│ Docs API - OPA Authorization Demo  v1.0.0         │  ← API Info
├────────────────────────────────────────────────────┤
│ Servers                                            │
│   http://localhost:8000                            │  ← Server URL
├────────────────────────────────────────────────────┤
│ Document Management                                 │
│   ▼ GET /api/docs                                  │  ← Expandable
│   ▼ GET /api/docs/{docId}                          │     endpoints
│   ...                                              │
├────────────────────────────────────────────────────┤
│ User Management                                     │
│   ▼ GET /api/users                                 │
│   ▼ GET /api/users/{userId}                        │
│   ...                                              │
├────────────────────────────────────────────────────┤
│ Schemas                                            │  ← Data models
│   Doc                                              │
│   User                                             │
└────────────────────────────────────────────────────┘
```

---

## 🔍 Viewing Data Models

Scroll to the bottom of Swagger UI to see **Schemas**:

### User Schema
```
User {
  id*         string    Unique identifier (e.g., "u-alice")
  roles*      [string]  List of roles (e.g., ["user", "manager"])
  department* string    Department (e.g., "Planning")
}
```

### Doc Schema
```
Doc {
  id*         string    Unique identifier (e.g., "doc-1")
  title*      string    Title (e.g., "Grid Study Notes")
  ownerId*    string    Owner ID (e.g., "u-alice")
  department* string    Department (e.g., "Planning")
}
```

---

## 💡 Pro Tips

### 1. Use the Search Bar
Type keywords to quickly find endpoints (e.g., "department", "delete")

### 2. Copy curl Commands
After executing a request, scroll down to see the **curl** command

### 3. Test Authorization
Try accessing the same document with different users:
- `u-alice` accessing `doc-1` (owned by alice) ✅
- `u-bob` accessing `doc-1` (owned by alice) ❌ might be denied
- `u-admin` accessing `doc-1` (admin) ✅ likely allowed

### 4. Check Response Codes
- **200** - Success
- **201** - Created
- **401** - Unauthorized (bad user)
- **403** - Forbidden (OPA denied)
- **404** - Not Found

### 5. Export OpenAPI Spec
Visit http://localhost:8000/api-docs to download the spec for use in:
- Postman
- Code generators
- API testing tools

---

## 🗄️ Database Console Access

To view the actual database data:

1. Navigate to: http://localhost:8000/h2-console
2. Use these settings:
   - **JDBC URL:** `jdbc:h2:mem:docsdb`
   - **Username:** `sa`
   - **Password:** (leave empty)
3. Click **Connect**
4. Run SQL queries to see the data:
   ```sql
   SELECT * FROM USERS;
   SELECT * FROM DOCS;
   SELECT * FROM USER_ROLES;
   ```

---

## ❓ Troubleshooting

### Problem: Swagger UI won't load

**Solutions:**
- ✅ Verify app is running: Check terminal for errors
- ✅ Check port: Is it actually running on 8000?
- ✅ Try refresh: Clear browser cache and reload
- ✅ Check URL: Must be `/swagger-ui.html` (with .html)

### Problem: Authorization always fails

**Solutions:**
- ✅ Check OPA service is running
- ✅ Verify X-User header is set correctly
- ✅ Try using `u-admin` (admin usually has more permissions)
- ✅ Check OPA logs for policy evaluation

### Problem: 404 Not Found

**Solutions:**
- ✅ Check the endpoint path: Should start with `/api/`
- ✅ Verify the resource exists: Try GET first
- ✅ Check for typos in IDs

---

## 📚 Additional Resources

For more detailed information, see:

- **[API_DOCUMENTATION.md](./API_DOCUMENTATION.md)** - Complete API reference
- **[API_IMPLEMENTATION_SUMMARY.md](./API_IMPLEMENTATION_SUMMARY.md)** - Technical implementation details
- **[README_SWAGGER.md](./README_SWAGGER.md)** - Quick start guide
- **[DATABASE_MIGRATION.md](./DATABASE_MIGRATION.md)** - Database setup

---

## 🎉 You're Ready!

**Access Swagger UI now:**
```
http://localhost:8000/swagger-ui.html
```

Start exploring and testing the API! 🚀

