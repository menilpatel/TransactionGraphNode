# TransactionGraphNode

A Spring Boot REST API for navigating a hierarchical graph of account nodes and their financial transactions.

## Tech Stack

- Java 17
- Spring Boot 3.5.x
- Lombok
- Maven

## Data Model

Each **GraphNode** represents a bank account with:

- `id`, `parentId` — defines the tree hierarchy
- `accountNumber`, `name`
- `transactions` — list of `NodeTransaction` (txnId, direction, txnType, amount, currency, timestamp)

Transaction types: `TRANSFER`, `POS`, `ATM`, `SALARY`  
Directions: `CREDIT`, `DEBIT`

The graph data is loaded from `src/main/resources/transactions-graph-nodes.json` at startup.

## API Endpoints

Base path: `/api/graph`

| Method | Endpoint                      | Description                                                                                      |
| ------ | ----------------------------- | ------------------------------------------------------------------------------------------------ |
| GET    | `/nodes/{id}`                 | Get a node with its level, parent chain, children, own transactions, and next-level transactions |
| GET    | `/{id}/children-transactions` | Get filtered transactions from direct children of a node                                         |

### Query Parameters for `/{id}/children-transactions`

| Param       | Type   | Description                                              |
| ----------- | ------ | -------------------------------------------------------- |
| `minAmount` | Double | Filter transactions with amount ≥ value                  |
| `maxAmount` | Double | Filter transactions with amount ≤ value                  |
| `txnType`   | String | Filter by type (e.g. `TRANSFER`, `POS`, `ATM`, `SALARY`) |

### Example Requests

```
GET /api/graph/nodes/N1
GET /api/graph/N2/children-transactions?minAmount=1500&txnType=POS
```

## Error Handling

| Error                       | HTTP Status |
| --------------------------- | ----------- |
| Node not found              | 404         |
| Cycle detected in hierarchy | 400         |

## Running the Application

```bash
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080` by default.
