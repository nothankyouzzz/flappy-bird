# Repository Guidelines

## Project Structure & Module Organization
- `app/src/main/java/com/flappybird/app/`: JavaFX app/bootstrap surface (`App`, `GameView`).
- `app/src/main/java/com/flappybird/core/`: Game loop and systems (`GameEngine`, `World`, collision/score/spawn/state).
- `app/src/main/java/com/flappybird/model/`: Entities and shared config (`Bird`, `PipePair`, `GameConfig`).
- `app/src/main/java/com/flappybird/input/`: Input wiring (`Command`, `InputController`).
- `app/src/main/java/com/flappybird/data/`: Persistence (`ScoreRepository`).
- `app/src/main/java/com/flappybird/render/`: Rendering facade and layers (`Renderer`, background/ground/bird/pipe/overlay renderers).
- `app/src/test/java/com/flappybird/`: JUnit 5 tests mirrored to packages (e.g., `app/AppTest`, `core/GameEngineTest`).
- `docs/`: design notes and architecture background (`docs/HLD.md`) plus the HLD-to-code roadmap (`docs/ROADMAP.md`).
- `gradle/`, `gradlew`, `gradlew.bat`: Gradle wrapper and build tooling.

## Build, Test, and Development Commands
- `./gradlew run`: Launch the JavaFX app locally (requires a GUI environment).
- `./gradlew test`: Run JUnit Jupiter tests.
- `./gradlew build`: Compile, test, and assemble the project.
- `./gradlew clean`: Remove build outputs.

Java toolchains are configured for Java 17; rely on the Gradle wrapper so CI and local builds match.

## Coding Style & Naming Conventions
- Indentation: 4 spaces, no tabs; brace style follows standard Java (K&R).
- Packages: lowercase (`com.flappybird`); classes: `PascalCase`; methods/fields: `camelCase`.
- Constants: `UPPER_SNAKE_CASE` in `GameConfig` for shared tuning values.
- No formatter or linter is configured; keep changes consistent with existing files.

## Testing Guidelines
- Framework: JUnit Jupiter (JUnit 5).
- Location: `app/src/test/java/com/flappybird/`.
- Naming: `*Test` classes with descriptive test method names.
- No coverage gate is enforced; add tests when you change core rules or physics.

## Commit & Pull Request Guidelines
- Use Conventional Commits style (example: `feat: window and background`).
- Keep commit messages concise and scoped to a single change.
- If using PRs: include a clear description, how to run or test, and screenshots for UI changes.

## Architecture Notes
- The UI layer (JavaFX) delegates input and rendering to `GameView`/`Renderer`.
- Game logic lives in `GameEngine` and `World`; keep UI and core logic separated.
- See `docs/HLD.md` for the intended module boundaries and update flow.
- Updated roadmap doc: `docs/ROADMAP.md` (keep it in sync when modules change).
