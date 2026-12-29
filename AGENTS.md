# wagon-tracker

A small Quarkus service that receives position messages from rail wagons.
Java 21, Quarkus, Maven. Learning project of one developer.

## Commands
- Build and run all tests: `./mvnw verify`
- Run in development mode: `./mvnw quarkus:dev`

## Rules for changes
- Every change in behaviour comes with a test that would fail without it.
- Run `./mvnw verify` before saying a change is done. If it fails, say so.
- Keep changes small: one purpose per change.
- Do not add a dependency without asking first.
- Every endpoint logs one INFO line when it receives a request, with the id. An endpoint that changes data logs a second one with the outcome. Do not log full request bodies.

## What you may not do
- Do not commit, push or merge. The developer does that.
- Do not change files under `.github/` or this file without being asked.
- Do not weaken or delete a test to make the build pass.

## When reviewing a change
Report in this order: bugs, missing tests, unclear names, anything risky.
Say plainly when you find nothing. Do not invent problems.