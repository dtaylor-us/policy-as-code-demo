# Policy-as-Code Demo (Spring Boot + OPA)

This project demonstrates **Policy-as-Code** using a Java API built with **Spring Boot** and a centralized policy engine powered by **Open Policy Agent (OPA)**.

The key idea is to **separate authorization logic from application code** so that access rules can be changed, reviewed, and tested independently — without redeploying the
application.

---

## What This Project Demonstrates

* Centralized authorization decisions using OPA
* A Spring Boot API acting as a **Policy Enforcement Point (PEP)**
* OPA acting as a **Policy Decision Point (PDP)**
* Deterministic allow/deny decisions with human-readable reasons
* Live policy changes without restarting the API

---

## High-Level Architecture

```
Client
  |
  v
Spring Boot API
  |
  v
Open Policy Agent (OPA)
  |
  v
Allow / Deny Decision (+ Reason)
```

### Responsibilities

* **Spring Boot API**

    * Handles HTTP requests
    * Loads domain data (documents, users)
    * Enforces the authorization decision
* **OPA**

    * Evaluates authorization policies written in Rego
    * Returns a single, deterministic decision

---

## Domain Model

### Users

Each request is made on behalf of a user identified by an `X-User` header.

Example users:

* `u-alice` — regular user
* `u-bob` — manager
* `u-admin` — administrator

### Documents

Documents have:

* an owner
* a department
* an ID

---

## Authorization Rules (Current Policy)

The policy enforces the following rules:

* **Admins**

    * Can perform any action
* **Owners**

    * Can read their own documents
* **Managers**

    * Can read documents in their department
    * Can delete documents in their department
* **Everyone else**

    * Is denied by default

All decisions return:

* `allow` → `true` or `false`
* `reason` → human-readable explanation

---

## Project Structure

```
opa-demo/
├── docker-compose.yml
├── policies/
│   ├── policy.rego
│   └── data.json
└── docs-api/
    ├── Dockerfile
    ├── build.gradle.kts
    ├── src/main/java/...
    └── src/main/resources/application.yml
```

---

## Prerequisites

* Docker Desktop
* Java 25 (for local development)
* Gradle (optional if using Docker only)
* curl (for testing)

---

## Running the Project

### Start everything

From the project root:

```bash
docker compose up --build
```

This starts:

* OPA on port `8181`
* Spring Boot API on port `8000`

---

## Testing the API

### Read a document (allowed)

```bash
curl -H "X-User: u-bob" http://localhost:8000/docs/doc-2
```

### Read a document (denied)

```bash
curl -H "X-User: u-alice" http://localhost:8000/docs/doc-2
```

### Delete a document (allowed)

```bash
curl -X DELETE -H "X-User: u-bob" http://localhost:8000/docs/doc-2
```

### Delete a document (denied)

```bash
curl -X DELETE -H "X-User: u-alice" http://localhost:8000/docs/doc-1
```

---

## Resetting State

Documents are stored in memory. Once deleted, they are gone until the API restarts.

To reset document state:

```bash
docker compose restart docs-api
```

---

## Why Policy-as-Code?

This approach provides:

* **Consistency** — one set of rules across services
* **Auditability** — policies can be reviewed like source code
* **Flexibility** — rules change without redeploying apps
* **Safety** — default deny with explicit allow rules
* **Separation of concerns** — business logic vs authorization logic

---

## What This Project Is Not

* A full IAM solution
* A replacement for OAuth2 or OpenID Connect
* A production-ready authorization platform

It is intentionally minimal to focus on **architecture and behavior**.

---

## Extending the Demo

Ideas for extension:

* Integrate real JWTs from an authorization server
* Add time-based or environment-based rules
* Add policy unit tests
* Introduce a second API sharing the same policy

---

## Key Takeaway

> Authorization rules belong in **policy**, not scattered across application code.

---

If you want, I can also generate:

* a **policy test suite**
* a **diagram version** of this README
* a **Keycloak / Entra integration variant**
* a **“production hardening” checklist**

Just tell me what you want next.
