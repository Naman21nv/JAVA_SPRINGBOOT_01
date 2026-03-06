# Spring Java Demo Project

This repository is a small Spring (Boot-style) demo that shows component scanning, dependency injection, and basic bean wiring using simple model, service, and repository classes.

## Overview

- Package root: `org.example`
- Entry point: `src/main/java/org/example/App.java`
- Model classes: `src/main/java/org/example/model` (Computer, Laptop, Desktop, Alien)
- Service: `src/main/java/org/example/service/LaptopService.java`
- Repository: `src/main/java/org/example/Repository/LaptopRepository.java`

This project intentionally uses simple println-based implementations to demonstrate how Spring creates and injects beans.

## Requirements

- Java JDK 11 or newer (JDK 17 recommended)
- Maven 3.6+

Verify your environment:

```powershell
java -version
mvn -v
```

## Build

From the project root (where `pom.xml` lives) run:

```powershell
mvn -e -X package
```

The flags `-e -X` produce verbose output and a full stacktrace on errors and are useful for debugging build or runtime problems.

After a successful build the runnable JAR is at:

```
target/Spring_JAVA_BASED_CONFIGURATION-1.0-SNAPSHOT.jar
```

Run it with:

```powershell
java -jar target/Spring_JAVA_BASED_CONFIGURATION-1.0-SNAPSHOT.jar
```

(or `mvn spring-boot:run` if the Spring Boot plugin is configured in the `pom.xml`.)

## What the code demonstrates

- Component scanning: `@SpringBootApplication` on `App` enables scanning of `org.example` and its subpackages.
- Beans: model classes are marked `@Component`, `@Primary` is used on `Desktop` to prefer it when autowiring by type.
- Dependency injection: `LaptopService` uses `@Autowired` (field injection) to get a `LaptopRepository`; `Alien` shows setter injection with `@Autowired` and uses `@Value("21")` to inject a literal property.
- Repository pattern: `LaptopRepository` is annotated `@Repository` and prints a placeholder message on `save`.

## Common errors & troubleshooting

### NoSuchBeanDefinitionException for `Laptop` or `Computer`

Typical message:

```
No qualifying bean of type 'org.example.Laptop' available: expected at least 1 bean which qualifies as autowire candidate.
```

Causes and fixes:

- The bean class is not annotated with `@Component`, `@Service`, or `@Repository`, or it lives outside the package scanned by Spring. Make sure the class is in `org.example` or a subpackage.
- You are trying to `@Autowired` into a class that Spring did not create (for example, you used `new SomeClass()` yourself). Make the consumer a Spring bean or obtain dependencies from `ApplicationContext`.
- Multiple beans of the same type exist and Spring can't decide which one to inject. Use `@Primary` (as `Desktop` does), or `@Qualifier` to name the bean you want.

### `@Autowired` showing red in IDE

- Your IDE might not have the correct classpath or annotation processors configured. Ensure your IDE uses the project's Maven settings and the correct JDK.
- Run `mvn clean package` and refresh the IDE's Maven project configuration.

### Maven build issues

- Run `mvn -e -X package` to see detailed failure stacktraces.
- Ensure the `pom.xml` has the correct groupId/artifactId and that the Java source/target versions match your local JDK.

## Removing nested Git repositories (safe instructions)

You asked to ensure there is no Git anywhere. The safest approach is to inspect for any `.git` directories first and remove only accidental nested repositories. DO NOT run `git init` anywhere if you don't want to initialize a repo.

In PowerShell, list `.git` folders under the project root:

```powershell
Get-ChildItem -Path . -Recurse -Force -Directory -Filter .git
```

If you find nested `.git` folders (for example `some/subdir/.git`), inspect them with Explorer or `Get-ChildItem` before deleting. To remove all nested `.git` directories (use only if you're sure):

```powershell
Get-ChildItem -Path . -Recurse -Force -Directory -Filter .git | Remove-Item -Recurse -Force
```

This will leave the project files but remove the Git metadata directories. Be careful: this deletes git history for those nested repos.

## Notes & best practices

- Prefer constructor injection over field injection for testability and clearer dependencies.
- Externalize configuration such as `@Value("21")` to `application.properties` and reference with `${...}` placeholders.
- Use `@Qualifier` or named beans when multiple beans of the same type exist and `@Primary` is not desired.

## Next steps I can help with

- Convert field injection to constructor injection across the project.
- Externalize `@Value` to `application.properties` and add Spring config.
- Remove nested `.git` directories for you after your approval.

---

This README and the inserted comments are documentation-only changes and should not affect runtime behavior. If you want, I can also update the code to follow best practices (constructor injection) or remove nested `.git` directories after your confirmation.
