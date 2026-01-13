# Flappy Bird (JavaFX)

Small Flappy Bird clone built with JavaFX. AnimationTimer drives the game loop; rendering uses a Canvas/GraphicsContext surface, while core logic stays headless-friendly and testable.

## Requirements
- JDK 17+ (Java toolchains configured via Gradle)
- Gradle wrapper bundled (`./gradlew`); no global Gradle needed
- JavaFX is resolved by Gradle dependencies

## Quick start
- Run the game: `./gradlew run`
- Run tests: `./gradlew test`
- Build all: `./gradlew build`
- Clean build outputs: `./gradlew clean`

## Controls
- Space / Up / W: jump
- Left click: start + jump
- Esc: pause/resume
- R: restart from the menu or after game over

## Project structure
- app/src/main/java/com/flappybird/app/: JavaFX entry (App, GameView)
- app/src/main/java/com/flappybird/render/: Renderer facade and layers (background, ground, pipes, bird, overlay)
- app/src/main/java/com/flappybird/input/: Input wiring (InputController, Command)
- app/src/main/java/com/flappybird/core/: Game loop and systems (GameEngine, World, Spawn/Collision/Score systems, GameState)
- app/src/main/java/com/flappybird/model/: Entities/config (Bird, PipePair, GameConfig)
- app/src/main/java/com/flappybird/data/: Persistence (ScoreRepository)
- app/src/test/java/com/flappybird/: JUnit 5 tests mirroring main packages
- docs/: High-level design and roadmap (docs/HLD.md, docs/ROADMAP.md)

## Documentation
- `docs/HLD.md`: high-level design canvas—states, loop order, and module boundaries.
- `docs/ROADMAP.md`: HLD-to-code map showing where each module lives and notable deltas.
- Start with HLD to understand the intended architecture, then use ROADMAP to jump to implementations and tests.

## Game flow
- JavaFX AnimationTimer ticks call `GameEngine.update(dt)` then `Renderer.render(...)`.
- Update order: consume queued commands -> bird physics -> scrolling and spawn/move pipes -> collision -> score/high score save on game over -> remove offscreen pipes.
- States: MENU -> RUNNING -> PAUSED -> GAME_OVER. Press R to restart; Esc toggles pause; mouse click or first jump starts the run.

## Contributing
- Use the Gradle wrapper for builds; toolchains keep JDK versions consistent.
- Commit style: Conventional Commits (e.g., `feat: add difficulty curve`, `fix: pause input glitch`).
- When core boundaries change, keep docs/HLD.md and docs/ROADMAP.md updated.
