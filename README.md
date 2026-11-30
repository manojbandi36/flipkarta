# Maven DevOps Practice

A deliberately small Java project for practising the Maven build lifecycle.

## Requirements

- JDK 17 or newer
- Apache Maven 3.8+

## Run locally

```bash
mvn --version
java -version
mvn clean
mvn test
mvn package
```

Run the packaged application:

```bash
java -cp target/classes com.practice.App
```

Expected output:

```text
Hello from Maven!
```

## Maven commands to practise

| Command | What it does |
|---|---|
| `mvn validate` | Checks that the project is valid |
| `mvn compile` | Compiles application source files |
| `mvn test` | Runs the unit tests |
| `mvn package` | Creates the JAR in `target/` |
| `mvn clean` | Deletes generated build output |
| `mvn clean package` | Cleans and builds the JAR |
| `mvn clean package -DskipTests` | Builds without running tests |

The generated JAR will be:

`target/maven-devops-practice-1.0.0.jar`

This project is intentionally kept simple: no Spring Boot, database, Docker, or external services.
