# java-maven-junit-archetype

## Why

A clean starting point for plain-Java projects, with current versions and nothing else:

- Java 25 (LTS)
- JUnit Jupiter 6
- `App.java` + `AppTest.java`

Use it for katas, spikes, workshops, or any plain-Java project.

## Prerequisites

- JDK 25+
- Maven 3.9+

## Usage

### 1. Generate a project

The archetype is published on Maven Central. From the directory where the new project should go:

```bash
mvn archetype:generate \
  -DarchetypeGroupId=io.github.goncalopt \
  -DarchetypeArtifactId=java-maven-junit-archetype \
  -DarchetypeVersion=1.0.0 \
  -DgroupId=com.example \
  -DartifactId=demo \
  -Dpackage=com.example.demo \
  -DinteractiveMode=false
```

Optional: `-DjavaVersion=<n>` (default `25`).

### 2. Build and run

```bash
cd demo
mvn verify
java -cp target/classes com.example.demo.App
```

## Generated project

```
demo/
├── pom.xml
└── src
    ├── main/java/com/example/demo/App.java
    └── test/java/com/example/demo/AppTest.java
```

## Using a local build

To try unreleased changes, install the archetype into your local repository (`~/.m2`):

```bash
git clone https://github.com/GoncaloPT/java-maven-junit-archtype.git
cd java-maven-junit-archtype
mvn install
```

`mvn install` also runs an integration test that generates and builds a sample project.
Then generate with `-DarchetypeVersion=1.0.0-SNAPSHOT`, or interactively with `mvn archetype:generate -DarchetypeCatalog=local`.

## Releasing

Push a tag `v<version>`; the `Release` workflow sets the version from the tag, signs, and publishes to Maven Central.

```bash
git tag v1.0.0
git push origin v1.0.0
```

Required repository secrets: `MAVEN_CENTRAL_USERNAME`, `MAVEN_CENTRAL_PASSWORD` (Central Portal user token), `GPG_PRIVATE_KEY` (ASCII-armored), `GPG_PASSPHRASE`.

## License

MIT
