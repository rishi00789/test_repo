# Outdated Spring Boot Test Project

This is a test project with intentionally outdated dependencies to demonstrate the OpenRewrite MCP Server capabilities.

## Features

- **Spring Boot 2.6.15** (outdated)
- **Java 1.8** (old)
- **Old Dependencies:**
  - Guava 30.1 (should be modernized)
  - Jackson 2.12.7 (outdated)
  - Lombok 1.18.20 (old)
  - H2 1.4.200 (very old)
  - Log4j 2.14.1 (security concerns)
  - JUnit 4 (old)
  - Apache Commons Lang 3.9

## What You Can Test

1. **Java 8 to 11/17/21 Upgrade** - Modernize the project to use Java 11 or higher
2. **Spring Boot 2.6 to 3.x Upgrade** - Upgrade to Spring Boot 3.0+
3. **Dependency Updates** - Modernize libraries and fix security issues
4. **Guava Modernization** - Replace old Guava patterns with Java built-ins
5. **JUnit 4 to 5 Migration** - Upgrade from JUnit 4 to JUnit 5
6. **Javax to Jakarta** - Update javax imports to jakarta (for Spring Boot 3+)

## Project Structure

```
outdated-springboot/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── Application.java
│   │   │   ├── controller/UserController.java
│   │   │   ├── service/UserService.java
│   │   │   ├── entity/User.java
│   │   │   ├── repository/UserRepository.java
│   │   │   └── config/SecurityConfig.java
│   │   └── resources/application.properties
│   └── test/
│       └── java/com/example/UserServiceTest.java
└── README.md
```

## How to Use with OpenRewrite MCP Server

### 1. Analyze the project for upgrade candidates:
```
Use the MCP Inspector and call: analyze_project
Project path: /Users/rishi/Desktop/OpenRewrite_MCP_Server/test-projects/outdated-springboot
```

### 2. List available recipes:
```
Use the MCP Inspector and call: list_upgrade_recipes
Or search specific recipes: search_recipes query="spring boot"
```

### 3. Run a dry-run before applying changes:
```
Use the MCP Inspector and call: dry_run_recipe
Recipe: "SpringBoot_2_6_To_3_0"
Project path: /Users/rishi/Desktop/OpenRewrite_MCP_Server/test-projects/outdated-springboot
```

### 4. Apply the recipe:
```
Use the MCP Inspector and call: apply_recipe
Recipe: "SpringBoot_2_6_To_3_0"
Project path: /Users/rishi/Desktop/OpenRewrite_MCP_Server/test-projects/outdated-springboot
```

## Build and Test

To build the project manually:

```bash
cd /Users/rishi/Desktop/OpenRewrite_MCP_Server/test-projects/outdated-springboot
mvn clean package
```

## Intentional Issues to Fix

1. **Security**: Old Log4j version (2.14.1)
2. **Compatibility**: Java 1.8 with modern Spring Boot 3
3. **Dependencies**: Multiple outdated libraries
4. **Code Patterns**: Uses old Guava patterns, JUnit 4, javax imports
5. **Build System**: Maven 3.8.1

## Expected Transformations

After running the upgrade recipes, you should see:
- Java version bumped to 11+
- Spring Boot upgraded to 3.x
- Guava usages replaced with Java equivalents
- JUnit 4 migrated to JUnit 5
- javax.* imports converted to jakarta.*
- Security vulnerabilities fixed
- Dependency versions updated    
