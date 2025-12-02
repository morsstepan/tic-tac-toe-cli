# Tic-Tac-Toe CLI

A test driven implementation of the classic Tic-Tac-Toe game for the command line, written in Java 21.

## Main focus

- Separation of concerns
- Test-driven development
- Readable and maintainable Java code
- Zero external dependencies

Although the problem domain is small, I treated it like a real project.
For each user story, I created a branch, wrote tests first, and then implemented the functionality, then merged it back to the main branch.

## Requirements

- **Java**: JDK 21 or higher
- **Build System**: Gradle (wrapper included)
- **OS**: macOS (primary), Linux

## How to Run

### Using Gradle Wrapper

You can run the application directly using the Gradle wrapper:

```bash
./gradlew run --console=plain
```

### Using the included Script

```bash
./run_game.sh
````

### Building a JAR

To build a standalone executable JAR:

```bash
./gradlew jar
```

The JAR file will be created in `build/libs/`. You can then run it with:

```bash
java -jar build/libs/tic-tac-toe-cli.jar
```

## Testing

I tried to follow a TDD approach while building this project.
Unit tests are written, plus one integration test that checks the full game flow.

### Run All Tests

```bash
./gradlew test
```

### Test Coverage

```bash
./gradlew jacocoTestReport
```

The report will be available at `build/reports/jacoco/test/html/index.html`.

### Code Quality

To check for code style violations (Checkstyle):

```bash
./gradlew violations
```

## Architecture & Design Notes 

Before starting, I considered implementing this in Go (I usually develop CLI tools in this language),
but since I had little experience with TDD in this ecosystem, I went with Java so I can better demonstrate TDD and code quality patterns.

I aimed to keep the implementation as simple as possible, while ensuring a clean separation of concerns. 
It has also been a while since I built a console app in Java, so I decided to focus on the core principles without adding unnecessary complexity.

Throughout the process, I was tempted (many times!) to add dependencies like Lombok to reduce boilerplating (it can be pain 😄), 
but I decided to keep it pure Java to keep the setup as simple as possible.

The application is structured into the following packages:

- `domain`: Core business entities (`Board`, `Mark`, `Position`)
- `service`: Game logic and orchestration (`GameService`, `WinChecker`, `StatsTracker`)
- `ui`: Console interaction (`ConsoleUI`, `ConsoleBoardBuilder`)
- `game`: Main game loop control (`GameLoop`, `GameRunner`)

## Future Improvements

If I were to continue working on this project, here are some things I would add:

- **Mode vs. Opponent**: Implement an algorithm for a single-player mode.
- **Configurable Rules**: Allow players to choose board size (e.g., 4x4, 5x5) and winning conditions.
- **Better UI**: Enhance the console UI with colors (using ANSI escape codes) or build a proper GUI.

## Author

Developed by Stepan, @morsstepan on Github.

Implemented as part of the Amplimind coding challenge.
