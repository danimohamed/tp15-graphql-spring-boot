# TP 15 — Service GraphQL avec Spring Boot

API bancaire **GraphQL** avec **Spring for GraphQL** (`spring-boot-starter-graphql`),
schéma `schema.graphqls`, resolvers `@QueryMapping` / `@MutationMapping` et persistance JPA (H2).

## Application Startup

![Application Startup](screenshots/01-execution.png)

## Requêtes et mutations GraphQL

![GraphQL](screenshots/02-graphql-queries.png)

## Schéma

```graphql
type Query {
    comptes: [Compte!]!
    compte(id: ID!): Compte
    comptesByType(type: TypeCompte!): [Compte!]!
    soldeTotal: Float!
}

type Mutation {
    addCompte(solde: Float!, type: TypeCompte): Compte!
    updateSolde(id: ID!, solde: Float!): Compte
    deleteCompte(id: ID!): Boolean!
}
```

## Exemple d'appel

```bash
curl -X POST http://localhost:9092/graphql \
  -H "Content-Type: application/json" \
  -d '{"query":"{ comptes { id solde type } soldeTotal }"}'
```

## Exécution

```bash
mvn clean package
java -jar target/ms-banque-graphql.jar     # http://localhost:9092/graphql
```

> Le schéma doit être placé dans `src/main/resources/graphql/` (`classpath:graphql/**/`),
> sinon Spring Boot n'active pas `GraphQlAutoConfiguration`.

Stack : Spring Boot 3.2.5 · Spring for GraphQL 1.2.6 · graphql-java 21.4 · Spring Data JPA · H2.
