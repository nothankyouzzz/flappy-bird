# Flappy Bird (JavaFX)

Flappy Bird clone for my Java class final lab. Runs on JavaFX with an AnimationTimer loop, Canvas rendering, and a headless-friendly core that stays easy to test.

## Highlights
- JavaFX front-end with Canvas/GraphicsContext rendering
- Fixed-step friendly game loop (AnimationTimer) with state machine (MENU/RUNNING/PAUSED/GAME_OVER)
- Clean separation: render/input shells over core systems and models
- Persistence for high score, JUnit 5 coverage for core logic

## Play / Build
```bash
# Launch the game (GUI required)
./gradlew run

# Run tests
./gradlew test

# Full build
./gradlew build
```
- Requirements: JDK 17+ (toolchains via Gradle), JavaFX pulled by Gradle. No global Gradle needed (wrapper included).

## Controls
- Space / Up / W: jump
- Left click: start + jump
- Esc: pause/resume
- R: restart from menu or game over

## Documentation
- `docs/HLD.md`: high-level design canvas—states, loop order, and module boundaries.
- `docs/ROADMAP.md`: HLD-to-code map showing where each module lives and notable deltas.
- Start with HLD to understand the intended architecture, then use ROADMAP to jump to implementations and tests.

## Contributing
- Use the Gradle wrapper for builds; toolchains keep JDK versions consistent.
- Commit style: Conventional Commits (e.g., `feat: add difficulty curve`, `fix: pause input glitch`).
- When core boundaries change, keep docs/HLD.md and docs/ROADMAP.md updated.
