# LeetCode Java Solutions

This project is configured for developing, testing, and optimising LeetCode solutions using Java 21 and JUnit 5.

## Prerequisites

Your current environment is missing some required tools. Please install the following:

1.  **JDK 21**:
    *   Download and install [JDK 21](https://www.oracle.com/java/technologies/downloads/#java21) (or OpenJDK 21).
    *   Ensure `JAVA_HOME` is set and `bin` folder is in your `PATH`.
    *   Verify with: `java -version` and `javac -version`.

2.  **Maven**:
    *   Download [Apache Maven](https://maven.apache.org/download.cgi).
    *   Extract and add the `bin` folder to your `PATH`.
    *   Verify with: `mvn -version`.

## Project Structure

- `src/main/java/leetcode`: Place your solution classes here.
- `src/test/java/leetcode`: Write unit tests here to debug and benchmark your code.

## How to Run

### 1. Create a Solution
Copy `src/main/java/leetcode/SolutionTemplate.java` to a new file, e.g., `SolutionTwoSum.java`.

### 2. Test Locally
Run the `main` method in your solution class for quick debugging.

### 3. Run Unit Tests
Execute tests to verify edge cases and correctness:
```bash
mvn test
```

## Optimisation
Use the `SolutionTest` to run your code against large inputs and measure verification time using JUnit's execution time reporting.
