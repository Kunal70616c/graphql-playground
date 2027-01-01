# GraphQL Playground

Learn GraphQL by reading short notes and running real queries.

> **Status:** notes in progress. The Java server and live endpoint are coming next.
>
> This is a free project on free hosting. The live server sleeps when idle, so the first request may take a minute or so. Please give it a little time.

## Try it
- **Live playground:** _coming soon_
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

## GraphQL vs REST
| | REST | GraphQL |
|---|---|---|
| Endpoints | Usually one per resource | Usually one |
| Response shape | Decided by the server | Chosen by the client |
| Contract | Optional (e.g. OpenAPI) | Built-in schema |
| HTTP caching | Straightforward | Needs more setup |

## Topics
- [ ] Schema and types
- [ ] Queries
- [ ] Arguments, aliases and fragments
- [ ] Variables and directives
- [ ] Mutations
- [ ] Resolvers
- [ ] Errors
- [ ] Pagination
- [ ] The N+1 problem and DataLoader
- [ ] Subscriptions
- [ ] Authentication and authorization
- [ ] Security: depth and complexity limits, rate limiting

<!-- Add your graphics like this:
![How a GraphQL query works](docs/images/query-flow.png)
-->

## Planned structure
```
.
├── README.md
├── docs/          # one file per topic
│   └── images/    # query graphics
├── examples/      # sample queries (.graphql)
└── src/           # Spring Boot server (Java)
```

## Contributing
Issues and pull requests are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md).

## License
[MIT](LICENSE)
