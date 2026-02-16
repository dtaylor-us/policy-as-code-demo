```mermaid
flowchart LR

  subgraph Client
    U[Client]
  end

  subgraph DocsAPI["Docs API - Spring Boot"]
    C[DocsController]
    A[AuthzService]
    R[Doc Repository]
  end

  subgraph OPA["Open Policy Agent"]
    E[Policy Evaluator]
    P[policy.rego]
    D[data.json]
  end

  U -->|HTTP request| C
  C -->|Load document| R
  C -->|Authorize action| A
  A -->|POST authz request| E
  E --> P
  E --> D
  E -->|Decision allow/deny| A
  A -->|Allow or deny| C
  C -->|HTTP response| U

```