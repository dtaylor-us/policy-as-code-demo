## Slide 1 — Title

### Policy-as-Code

**Centralizing Authorization Decisions**

**Speaker notes (20–30s):**

> This talk is about separating *who can do what* from application code.
> Not a new framework, not a replacement for OAuth — but a way to make authorization consistent, auditable, and changeable without redeploying services.

---

## Slide 2 — The Problem

### Authorization Logic Is Everywhere

* Hardcoded in controllers
* Repeated across services
* Difficult to audit
* Risky to change

**Speaker notes (30s):**

> In most systems, authorization logic is scattered.
> Each team re-implements the same rules slightly differently.
> That makes changes risky and audits painful — especially at scale.

---

## Slide 3 — The Idea

### Policy-as-Code

* Authorization rules live **outside** application code
* Services ask a **policy engine**
* Policy returns **allow / deny**
* Apps enforce, policies decide

**Speaker notes (30s):**

> Policy-as-Code flips the model.
> Apps don’t decide access — they *ask* for a decision.
> That decision is made by a central policy engine using rules written as code.

---

## Slide 4 — Architecture

### Separation of Responsibilities

```
Client
  ↓
Application (Policy Enforcement)
  ↓
Policy Engine (Decision)
```

* App = *enforcement*
* Policy engine = *decision*

**Speaker notes (30s):**

> This cleanly separates concerns.
> The app knows *what action is happening*.
> The policy engine knows *whether it should be allowed*.
> Neither needs to know how the other is implemented.

---

## Slide 5 — Why This Matters

### Architectural Benefits

* One source of truth
* Consistent decisions across services
* Safer changes (no redeploy)
* Easier audits
* Supports ABAC, RBAC, contextual rules

**Speaker notes (30s):**

> This isn’t just about security — it’s about operability.
> You can change rules centrally, test them, version them, and reason about them independently from app code.

---

## Slide 6 — What You’ll See Next

### Demo Overview

* Spring Boot API
* Central policy engine
* Request initially denied
* Policy changed live
* Same request allowed — no app restart

**Speaker notes (30s):**

> The demo is intentionally simple.
> Watch how the behavior changes without touching the application.
> That’s the key takeaway.

---

## Slide 7 — One Takeaway

### Key Point

> **Authorization rules belong in policy, not scattered across services.**

**Speaker notes (20s):**

> You don’t need this everywhere.
> But once systems get large, distributed, or regulated — this becomes extremely valuable.