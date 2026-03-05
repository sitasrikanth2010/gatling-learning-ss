# Gatling Performance Testing - Learning Journal

This repository contains my personal notes, example simulations, and troubleshooting logs while learning and using **Gatling** for performance testing.

This repository is intended to help document key concepts, examples, and solutions while learning Gatling with Scala. Organized by topics for easy future reference.

## 📚 Contents

| File/Folder        | Description |
|--------------------|-------------|
| `concepts/`        | Gatling core concepts explained (feeders, checks, sessions, etc.) |
| `examples/`        | Sample simulation scripts (GET, POST, feeders, etc.) |
| `troubleshooting.md` | Errors encountered and how I fixed them |
| `performance-tips.md` | Industry best practices, tuning advice, and checklists |

## 🛠️ Environment Setup

- Java 11
- IntelliJ IDEA / VSCode
- Gradle-based Gatling setup
- Gatling version: 3.x
- Scala simulations (or Java, based on use case)

# Gatling Learning Index

## Concepts
- [Feeder Basics](concepts/feeders.md)
- [Session Management](concepts/sessions.md)

## Examples
- [Login API Test](examples/login_test.md)
- [Order Placement Load Test](examples/order_test.md)


## 🔁 Common Commands

```bash
# Run simulation (Gradle)
./gradlew gatlingRun-Simulations.BasicSimulation

# Generate report
# Reports are automatically generated under build/reports/gatling/

