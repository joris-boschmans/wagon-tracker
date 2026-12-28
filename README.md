# wagon-tracker

A small Quarkus service that receives position messages from rail wagons.
I use it to learn Quarkus after nine years of mostly Spring Boot, and to
practise working with AI agents in a controlled way.

## What it does now
- `POST /positions` stores the latest position of a wagon
- `GET /positions/{wagonId}` returns it, or 404 if the wagon is unknown
- Reports without a wagon id or a body are rejected with a 400

Positions are kept in memory for now. PostgreSQL and Kafka come next.

## Run it
- `./mvnw quarkus:dev` starts it in development mode
- `./mvnw verify` builds it and runs all tests

## Working with an agent
`AGENTS.md` holds the rules for the AI agent that reviews my changes. It may
read and comment, but I write, test and merge the code myself.
