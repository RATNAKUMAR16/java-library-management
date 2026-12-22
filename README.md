# Java Library Management

An in-memory Java book catalog with validated checkout and return state transitions.

## Objective
Practice domain objects, maps, and state validation.

## Technologies Used
Java 17+ standard library.

## Requirements
JDK 17+.

## Working Principle
A book ID is unique. An available book can be checked out; an issued book can be returned. Data is in-memory only.

## Implementation
`src/Catalog.java` holds catalog operations; `tests/SmokeTest.java` verifies transitions.

## Execution Instructions
`javac -d out src/*.java tests/SmokeTest.java && java -ea -cp out SmokeTest`.

## Circuit Diagram
Not applicable: software application.

## Results and Output
Tests use synthetic book records and do not claim a live catalog.

## Applications
Library workflow and Java collection exercises.

## Future Improvements
Add borrower, due date, and persistence support.
