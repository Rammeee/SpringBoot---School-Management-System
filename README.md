# School Management System

A simple Java Maven application for managing school staff and student roles.

## Project Overview

- Java 17 application
- Built with Maven
- Contains models for `Teacher`, `Staff`, `AdminStaff`, `Intern`, and `Principal`
- Entry point: `com.day2proj2.App`

## Requirements

- Java 17 SDK
- Apache Maven 3.x

## Build

From the project root, run:

```bash
mvn clean package
```

## Run

Run the application using Maven:

```bash
mvn exec:java -Dexec.mainClass="com.day2proj2.App"
```

Or run the compiled classes directly:

```bash
java -cp target/classes com.day2proj2.App
```

## Test

Run unit tests with:

```bash
mvn test
```

## Recommended Project Structure

```
├── pom.xml
├── src
│   ├── main
│   │   └── java/com/day2proj2
│   │       ├── App.java
│   │       ├── models
│   │       └── service
│   └── test
│       └── java/com/day2proj2
└── target
```

## Notes

- Ignore generated build artifacts and IDE files using `.gitignore`
- If you are using an IDE, import the project as a Maven project
- `Spring-Boot-Proj2-School-Management-System` appears to be a duplicate nested copy of the same source tree; keep the root `pom.xml` and `src/` tree as the main working project unless you intentionally manage a nested module.
