# GraphQL Playground

![GraphQL Playground](docs/images/hero.png)

Learn GraphQL by reading short notes and running real queries.

> **Status:** notes in progress. The Java server and live endpoint are coming next.
>
> This is a free project on free hosting. The live server sleeps when idle, so the first request may take a minute or so. Please give it a little time.

## Try it
- **Live playground:** [_Click Here_](https://graphql-playground-1592.onrender.com/graphiql?path=/graphql)
- **Run locally:** _coming soon_

## What is GraphQL?
GraphQL is a query language for APIs, plus a runtime that answers those queries. The server publishes a typed **schema**, and the client asks for exactly the fields it needs, usually through a single endpoint.

```graphql
query {
  book(id: "1") {
    title
    author {
      name
    }
  }
}
```

The response has the same shape as the query:

```json
{
  "data": {
    "book": {
      "title": "Example Book",
      "author": { "name": "Example Author" }
    }
  }
}
```

![How a query gets resolved](docs/images/query-flow.png)

## GraphQL vs REST
![REST vs GraphQL](docs/images/rest-vs-graphql.png)

| | REST | GraphQL |
|---|---|---|
| Endpoints | Usually one per resource | Usually one |
| Response shape | Decided by the server | Chosen by the client |
| Contract | Optional (e.g. OpenAPI) | Built-in schema |
| HTTP caching | Straightforward | Needs more setup |

## Topics

### Schema and types
![Book and Author schema](docs/images/schema.png)

The schema is the contract between client and server. It defines object types, their fields and the allowed operations. Built-in scalars are `Int`, `Float`, `String`, `Boolean` and `ID`. A `!` means the value can't be null.

```graphql
type Book {
  id: ID!
  title: String!
  author: Author!
}

type Author {
  id: ID!
  name: String!
  books: [Book!]!
}
```

### Queries
![Response mirrors the query](docs/images/query-shape.png)

A query reads data. You list the fields you want, including nested ones, and the response follows the same shape.

```graphql
query {
  book(id: "1") {
    title
    author { name }
  }
}
```

### Arguments, aliases and fragments
Arguments filter or select data. Aliases rename results, so you can ask for the same field twice. Fragments let you reuse a set of fields.

```graphql
query {
  first: book(id: "1") { ...bookInfo }
  second: book(id: "2") { ...bookInfo }
}

fragment bookInfo on Book {
  id
  title
}
```

### Variables and directives
Variables keep values out of the query text and are sent separately as JSON, such as `{ "id": "1", "withAuthor": true }`. The `@include` and `@skip` directives add or drop fields based on a condition.

```graphql
query GetBook($id: ID!, $withAuthor: Boolean!) {
  book(id: $id) {
    title
    author @include(if: $withAuthor) { name }
  }
}
```

### Mutations
![Mutation flow](docs/images/mutation.png)

A mutation changes data: create, update or delete. Like a query, it lets you choose which fields come back.

```graphql
mutation {
  addBook(title: "Emma", authorId: "1") {
    id
    title
  }
}
```

### Resolvers
![Resolver tree](docs/images/resolvers.png)

A resolver is the function that provides a field's value. The server walks the query field by field, calling resolvers as it goes. In Spring for GraphQL, these are controller methods marked with annotations such as `@QueryMapping` and `@SchemaMapping`.

### Errors
A response can carry `data` and `errors` together, so one failing field doesn't have to fail the whole request. Check for `errors` even when the HTTP status is 200.

```json
{
  "data": { "book": null },
  "errors": [
    { "message": "Book not found", "path": ["book"] }
  ]
}
```

### Pagination
![Cursor pagination](docs/images/pagination.png)

Large lists are returned in pages. With cursor pagination, each item has a cursor, and you ask for the items after it. This `first`/`after` pattern is a widely used convention.

```graphql
query {
  books(first: 3, after: "c3") {
    edges { node { title } }
    pageInfo { endCursor hasNextPage }
  }
}
```

### The N+1 problem and DataLoader
![N+1 problem and DataLoader](docs/images/n-plus-one.png)

Fetching a list and then looking up each item's author separately costs one query plus one per item. A DataLoader collects those lookups and fetches them in one batch. Spring for GraphQL offers this through `@BatchMapping`.

### Subscriptions
![Subscription timeline](docs/images/subscription.png)

A subscription keeps a connection open, often over WebSocket, so the server can push updates as events happen.

```graphql
subscription {
  bookAdded {
    title
  }
}
```

### Authentication and authorization
Authentication checks who you are, usually from a token in the HTTP headers. Authorization checks what you may do, and should be enforced in the service layer or on individual resolvers.

### Security limits
Because clients choose the shape of a request, one query can be very expensive. Servers protect themselves with depth limits, complexity limits, page size caps, timeouts and rate limiting.

## Project structure
```
.
├── docs/images/     # illustrations
├── examples/        # sample queries
├── graphql-app/     # Spring Boot server (Java 21)
├── test-scripts/    # smoke tests
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## Contributing
Issues and pull requests are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License
[MIT](LICENSE)
