# DESIGN.md — TransactionGraphNode

## Architecture Overview

Standard Spring Boot layered architecture:

```
HTTP Request
    └── GraphController
            └── GraphService
                    └── GraphRepository (in-memory)
                            └── DataLoader (startup JSON load)
```

---

## Package Structure

```
com.graph
├── config/         # DataLoader — loads JSON into GraphRepository on startup
├── controller/     # GraphController — REST endpoints
├── exception/      # Custom exceptions + GlobalExceptionHandler
├── model/          # GraphNode, NodeTransaction, GraphData (JSON mapping)
├── repository/     # GraphRepository — in-memory maps
├── response/       # Response DTOs
└── service/        # GraphService — business logic
```

---

## Data Model

### GraphNode
| Field           | Type                    |
|-----------------|-------------------------|
| `id`            | String                  |
| `parentId`      | String (nullable)       |
| `name`          | String                  |
| `accountNumber` | String                  |
| `transactions`  | List\<NodeTransaction\> |

### NodeTransaction
| Field         | Type   |
|---------------|--------|
| `txnId`       | String |
| `direction`   | String (`CREDIT` / `DEBIT`) |
| `txnType`     | String (`TRANSFER`, `POS`, `ATM`, `SALARY`) |
| `amount`      | double |
| `currency`    | String |
| `timestamp`   | String |
| `description` | String |

---

## In-Memory Storage (GraphRepository)

Two maps populated at startup by `DataLoader` via `@PostConstruct`:

| Map                    | Key        | Value                  |
|------------------------|------------|------------------------|
| `nodeById`             | node `id`  | `GraphNode`            |
| `childrenByParentId`   | `parentId` | `List<GraphNode>`      |

Source: `src/main/resources/transactions-graph-nodes.json`

---

## Service Logic (GraphService)

### `getNode(id)`
1. Lookup node — throws `NodeNotFoundException` if absent
2. `calculateLevel()` — recursive traversal up parent chain; throws `CycleDetectedException` on cycle
3. `buildParentChain()` — walks parent links root-first; cycle-safe via visited set
4. Collects direct children and their transactions as `nextLevelTransactions`
5. Returns `GraphNodeResponse`

### `getFilteredTransactions(id, minAmount, maxAmount, txnType)`
1. Fetches direct children of the given node
2. Applies optional filters (`minAmount`, `maxAmount`, `txnType`) via stream
3. Returns `List<TransactionResponse>` — one entry per child node

---

## Response DTOs

| DTO                  | Purpose                                              |
|----------------------|------------------------------------------------------|
| `GraphNodeResponse`  | Full node detail: level, isRoot, isLeaf, parentChain, children, transactions, nextLevelTransactions |
| `ChildNodeResponse`  | Slim node: id, parentId, name, accountNumber         |
| `TransactionResponse`| nodeId, nodeName + filtered transactions list        |
| `LevelAggregate`     | (reserved) level-based aggregation                  |
| `ChildTreeResponse`  | (reserved) subtree representation                   |
| `ErrorResponse`      | `code` + `message` for error responses              |

---

## API Endpoints

Base path: `/api/graph`

| Method | Path                          | Handler                        |
|--------|-------------------------------|--------------------------------|
| GET    | `/nodes/{id}`                 | `getNode`                      |
| GET    | `/{id}/children-transactions` | `getFilteredTransactions`      |

### Query Params — `/{id}/children-transactions`
| Param       | Type   | Required |
|-------------|--------|----------|
| `minAmount` | Double | No       |
| `maxAmount` | Double | No       |
| `txnType`   | String | No       |

---

## Error Handling

| Exception               | HTTP Status | Code              |
|-------------------------|-------------|-------------------|
| `NodeNotFoundException` | 404         | `NODE_NOT_FOUND`  |
| `CycleDetectedException`| 400         | `CYCLE_DETECTED`  |

Handled centrally by `GlobalExceptionHandler` (`@RestControllerAdvice`).

---

## Key Design Decisions

- **In-memory store** — no database; data loaded once at startup from JSON. Suitable for read-only graph traversal.
- **Cycle detection** — both `calculateLevel` and `buildParentChain` use a `visited` set to guard against circular `parentId` references.
- **Level = depth from root** — root node (no valid parent) is level 0; each hop up adds 1.
- **No pagination** — all child transactions returned in a single response; acceptable given static in-memory dataset.
