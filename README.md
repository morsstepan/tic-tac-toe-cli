# Tic-Tac-Toe Console Application

A high-quality, test-driven implementation of the classic Tic-Tac-Toe game for two players using a console interface.

## Project Overview

This project demonstrates clean architecture principles, comprehensive testing strategies, and professional-grade Java development practices. The application provides an interactive CLI experience where two players can compete in multiple rounds with persistent win tracking.

### Key Characteristics
- **Language**: Java 21
- **Build Tool**: Gradle
- **Testing Framework**: JUnit 5 (Jupiter)
- **Architecture Pattern**: Layered Architecture with Domain-Driven Design
- **Code Quality Focus**: Clean code, SOLID principles, comprehensive test coverage

---

## Architecture

The project follows a **layered architecture** pattern with clear separation of concerns:

```
src/main/java/com/amplimind/challenge/tictactoe/
├── App.java                          # Application entry point
├── domain/                           # Domain layer (core business logic)
│   ├── Board.java                    # Game board state management
│   ├── GameState.java                # Game state enumeration
│   ├── Move.java                     # Player move representation
│   └── Player.java                   # Player representation
├── service/                          # Business logic / service layer
│   ├── GameService.java              # Game orchestration
│   ├── GameLoop.java                 # Main game loop logic
│   ├── WinChecker.java               # Win condition detection
│   └── StatsTracker.java             # Player statistics management
├── ui/                               # User interface / presentation layer
│   ├── ConsoleUI.java                # Console rendering and formatting
│   └── InputParser.java              # User input processing and validation
└── exception/                        # Custom exceptions
    ├── InvalidMoveException.java
    └── GameException.java
```

### Layer Responsibilities

1. **Domain Layer** (`domain/`)
   - Contains immutable or value objects representing core business entities
   - No dependencies on external frameworks or layers
   - Highly testable, focused on "what"

2. **Service Layer** (`service/`)
   - Implements business logic and game rules
   - Orchestrates domain objects
   - No UI concerns
   - Fully testable with unit tests

3. **UI Layer** (`ui/`)
   - Handles all console I/O and user interaction
   - Formats output for display
   - Validates and sanitizes user input
   - Integration tested with service layer

4. **Application Layer**
   - Entry point that wires everything together
   - Manages the main game loop
   - Coordinates between layers

---

## Testing Strategy

We employ a **three-tier testing pyramid** to ensure quality at multiple levels:

### 1. Unit Tests (Base of Pyramid - Majority)
**Location**: `src/test/java/com/amplimind/challenge/tictactoe/`

**Scope**: Test individual classes in isolation
- Domain objects (Board, Player, Move, GameState)
- Service logic (GameService, WinChecker, StatsTracker)
- Utility functions and validation

**Characteristics**:
- Fast execution
- No external dependencies
- High test coverage (target: 90%+)
- Test one thing per test method

**Example focus areas**:
- Board state management
- Move validation
- Win detection algorithms
- Draw detection
- Stats calculation

### 2. Integration Tests (Middle of Pyramid)
**Location**: `src/test/java/com/amplimind/challenge/tictactoe/integration/`

**Scope**: Test interactions between service and UI layers
- Game flow with input/output
- Multi-round gameplay scenarios
- State transitions across rounds
- Input validation and error handling

**Characteristics**:
- Slightly slower than unit tests
- May use mock UI components or test double patterns
- Verify layer cooperation

### 3. End-to-End Tests (Top of Pyramid - Small Set)
**Location**: `src/test/java/com/amplimind/challenge/tictactoe/e2e/`

**Scope**: Test complete game scenarios from user perspective
- Full game from start to finish
- Multiple rounds with state persistence
- User story validation

**Characteristics**:
- May be slower
- Closest to real user interaction
- Verify complete workflows

---

## User Stories Implementation Map

| Story | Domain | Service | UI | Testing Focus |
|-------|--------|---------|----|----|
| 1 - Grid Display | Board | - | ConsoleUI | Board representation, grid printing |
| 2 - Place Mark | Board, Move | GameService | InputParser, ConsoleUI | Input validation, move placement |
| 3 - Alternating Turns & Win | Board, Player, GameState | GameService, WinChecker | ConsoleUI | Win detection, draw detection, alternation |
| 4 - Stats Tracking | - | StatsTracker | ConsoleUI | Stats persistence, accumulation |
| 5 - Exit Game | - | GameService | InputParser | Graceful shutdown, stats save |

---

## Development Approach

### Test-Driven Development (TDD)
Each feature follows this cycle:
1. **Red**: Write failing test
2. **Green**: Implement minimal code to pass
3. **Refactor**: Improve while tests stay green

### Code Quality Standards
- **SOLID Principles**: Single responsibility, Open/closed, Liskov substitution, Interface segregation, Dependency inversion
- **Clean Code**: Meaningful names, small methods, DRY (Don't Repeat Yourself)
- **Comments**: Only where "why" is non-obvious
- **Immutability**: Favor immutable objects in domain layer

### Git Workflow
- Feature branch: `task/xx-01-implement-grid`
- Each commit represents a logical change
- Clear, descriptive commit messages

---

## Running the Application

### Prerequisites
- Java 21+
- Gradle (included via wrapper)

### Build
```bash
./gradlew build
```

### Run
```bash
./gradlew run
```

### Run Tests
```bash
./gradlew test
```

### View Test Report
```bash
./gradlew test
# Open: build/reports/tests/test/index.html
```

---

## Design Decisions & Rationale

### Why This Architecture?
- **Separation of Concerns**: Each layer has a clear, single responsibility
- **Testability**: Dependencies flow downward; domain layer has zero external dependencies
- **Maintainability**: Easy to locate and modify features
- **Scalability**: Could easily extend to network multiplayer, persistence, etc.

### Why JUnit 5?
- Modern, flexible testing framework
- Parameterized tests support
- Better assertion messages
- Widely adopted in industry

### No Lombok Initially
We avoid Lombok to:
- Keep code explicit and readable during review
- Reduce hidden magic (senior developers value clarity)
- Standard Java approach everyone understands

*Lombok can be added later for performance optimization if needed*

### No External Persistence
The challenge doesn't require data persistence across application restarts, so:
- In-memory stats tracking is sufficient
- No database complexity
- Focus on core game logic

---

## Classes Overview

### Core Domain
- **Board**: Manages 3x3 grid state, cell access
- **Player**: Represents X or O player
- **Move**: Immutable representation of a player move (row, col)
- **GameState**: Enum tracking game progress (IN_PROGRESS, X_WON, O_WON, DRAW)

### Services
- **GameService**: Orchestrates turns, detects win/draw, manages rounds
- **WinChecker**: Pure function to detect winning conditions
- **StatsTracker**: Accumulates and retrieves win statistics

### UI
- **ConsoleUI**: Renders board, messages, stats in formatted text
- **InputParser**: Parses and validates user input (Row:Column format)

### Exceptions
- **InvalidMoveException**: Thrown when move is invalid
- **GameException**: Base exception for game-related errors

---

## Quality Metrics Target

- **Test Coverage**: 85%+ (checked via Gradle or IDE)
- **Tests**: 30+ unit tests + integration tests
- **Build Time**: < 5 seconds
- **Zero Warnings**: All code follows standards with no compiler warnings

---

## Future Enhancements (Not in Scope)

These are noted for architectural flexibility:
- Difficulty levels (AI opponent)
- Network multiplayer
- Persistent stats (database)
- Web UI (Spring Boot MVC)
- REST API

The layered architecture makes these straightforward to add without touching core logic.

---

## How to Review This Project

1. **Test Quality**: Examine `src/test/` for comprehensive coverage and meaningful assertions
2. **Code Structure**: Review `src/main/java/` for clear separation of concerns
3. **Git History**: Check commits for logical, incremental changes
4. **Error Handling**: Look for graceful error scenarios and user-friendly messages
5. **Documentation**: This README and inline code comments explain the "why"

---

## Author Notes

This implementation prioritizes **code quality and maintainability** over feature breadth. Every line of code was written with testability and readability in mind, following SOLID principles and clean code practices expected from senior developers.

