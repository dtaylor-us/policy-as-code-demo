# Database Migration Summary

## Overview
Successfully migrated the docs-api project from in-memory data structures to a Hibernate-backed H2 database with Spring Data JPA.

## Changes Made

### 1. Dependencies Added (pom.xml)
- `spring-boot-starter-data-jpa` - Spring Data JPA support
- `h2` (runtime) - H2 in-memory database

### 2. Entity Conversion
Converted Java records to JPA entities:

**User.java**
- Changed from `record` to JPA `@Entity` class
- Added `@Id` annotation for primary key
- Added `@ElementCollection` for roles list (stored in separate table)
- Added getters and setters

**Doc.java**
- Changed from `record` to JPA `@Entity` class
- Added `@Id` annotation for primary key
- Added standard getters and setters

### 3. Repository Layer (Spring Data JPA)

**UserRepository.java**
- Extends `JpaRepository<User, String>`
- Custom query: `findByDepartment(String department)`

**DocRepository.java**
- Extends `JpaRepository<Doc, String>`
- Custom queries:
  - `findByOwnerId(String ownerId)`
  - `findByDepartment(String department)`

### 4. Service Layer

**UserService.java**
- `getUserById(String id)` - Get user or throw exception
- `createUser(User user)` - Create new user
- `updateUser(String id, User user)` - Update existing user
- `deleteUser(String id)` - Delete user
- `getAllUsers()` - Get all users
- `getUsersByDepartment(String department)` - Filter by department
- All methods are transactional

**DocService.java**
- `getDocById(String id)` - Get document or throw exception
- `createDoc(Doc doc)` - Create new document
- `updateDoc(String id, Doc doc)` - Update existing document
- `deleteDoc(String id)` - Delete document
- `getAllDocs()` - Get all documents
- `getDocsByOwnerId(String ownerId)` - Filter by owner
- `getDocsByDepartment(String department)` - Filter by department
- All methods are transactional

### 5. Controller Updates (DocsController.java)
Updated to use new services instead of DemoData:
- Injected `DocService` and `UserService`
- Added new endpoints:
  - `GET /docs` - List all documents
  - `POST /docs` - Create document
  - `PUT /docs/{docId}` - Update document
- Updated existing endpoints:
  - `GET /docs/{docId}` - Read document (with authz)
  - `DELETE /docs/{docId}` - Delete document (with authz)

### 6. Data Initialization (DataInitializer.java)
Replaced in-memory DemoData with database initialization:
- Loads demo users on startup
- Loads demo documents on startup
- Uses `@PostConstruct` to run after bean creation
- Only initializes if database is empty

### 7. Database Configuration (application.properties)
Added H2 database configuration:
```properties
spring.datasource.url=jdbc:h2:mem:docsdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

## Database Schema

### users table
- id (VARCHAR) - Primary Key
- department (VARCHAR)

### user_roles table (collection table)
- user_id (VARCHAR) - Foreign Key to users
- role (VARCHAR)

### docs table
- id (VARCHAR) - Primary Key
- title (VARCHAR)
- owner_id (VARCHAR)
- department (VARCHAR)

## Testing the Changes

### Start the application:
```bash
docker compose up --build
```

### Test existing endpoints:
```bash
# Read a document
curl -H "X-User: u-bob" http://localhost:8000/docs/doc-2

# Delete a document
curl -X DELETE -H "X-User: u-bob" http://localhost:8000/docs/doc-2
```

### Test new endpoints:
```bash
# List all documents
curl -H "X-User: u-alice" http://localhost:8000/docs

# Create a new document
curl -X POST -H "X-User: u-alice" -H "Content-Type: application/json" \
  -d '{"id":"doc-4","title":"New Doc","ownerId":"u-alice","department":"Planning"}' \
  http://localhost:8000/docs

# Update a document
curl -X PUT -H "X-User: u-alice" -H "Content-Type: application/json" \
  -d '{"id":"doc-1","title":"Updated Title","ownerId":"u-alice","department":"Planning"}' \
  http://localhost:8000/docs/doc-1
```

### Access H2 Console (for debugging):
Navigate to: http://localhost:8000/h2-console
- JDBC URL: `jdbc:h2:mem:docsdb`
- Username: `sa`
- Password: (leave empty)

## Benefits

1. **Persistence**: Data is now managed by a proper database (H2 in-memory)
2. **CRUD Operations**: Full create, read, update, delete support
3. **Scalability**: Easy to switch to PostgreSQL, MySQL, etc. by changing configuration
4. **Transactions**: Automatic transaction management with `@Transactional`
5. **Query Support**: Spring Data JPA provides powerful query methods
6. **Production Ready**: Standard enterprise pattern with repository and service layers

## Migration Path to Production Database

To use PostgreSQL instead of H2:
1. Add PostgreSQL dependency to pom.xml
2. Update application.properties with PostgreSQL connection
3. No code changes needed - Spring Data JPA handles the rest

```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/docsdb
spring.datasource.username=postgres
spring.datasource.password=yourpassword
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

