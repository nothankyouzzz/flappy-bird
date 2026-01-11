# HLD-to-Code Roadmap

Purpose: map modules in docs/HLD.md to the current implementation so navigation is quick, and call out deltas to keep in mind.

## Entry points and runtime flow
- App (JavaFX Application) wires Renderer -> World -> GameEngine -> InputController -> GameView: app/src/main/java/com/flappybird/App.java
- GameView uses AnimationTimer; per tick: GameEngine.update(dt) then Renderer.render(...): app/src/main/java/com/flappybird/GameView.java

## Module map (HLD -> implementation)
### Presentation/UI
- MainApp -> App: app/src/main/java/com/flappybird/App.java
- GameView -> GameView: app/src/main/java/com/flappybird/GameView.java
- Renderer -> Renderer: app/src/main/java/com/flappybird/Renderer.java
- InputController -> InputController: app/src/main/java/com/flappybird/InputController.java
- Command -> Command enum: app/src/main/java/com/flappybird/Command.java

### Core
- GameEngine -> GameEngine: app/src/main/java/com/flappybird/GameEngine.java
- World -> World: app/src/main/java/com/flappybird/World.java
- SpawnSystem -> SpawnSystem: app/src/main/java/com/flappybird/SpawnSystem.java
- CollisionSystem -> CollisionSystem: app/src/main/java/com/flappybird/CollisionSystem.java
- ScoreSystem -> ScoreSystem: app/src/main/java/com/flappybird/ScoreSystem.java
- GameState -> GameState: app/src/main/java/com/flappybird/GameState.java
- Bird entity -> Bird: app/src/main/java/com/flappybird/Bird.java
- PipePair entity -> PipePair: app/src/main/java/com/flappybird/PipePair.java

### Infra/config
- GameConfig constants -> GameConfig: app/src/main/java/com/flappybird/GameConfig.java
- ScoreRepository persistence -> ScoreRepository: app/src/main/java/com/flappybird/ScoreRepository.java
- ResourceManager -> not implemented; Renderer uses procedural colors/shapes (no image assets yet)

## Update order in code (per frame)
- GameView AnimationTimer -> GameEngine.update(dt)
- consumeCommands (start/jump/restart/pause) -> bird physics -> scrolling -> spawn -> pipe movement
- collision check -> GAME_OVER + high score save
- score update -> remove offscreen pipes

## Deltas vs HLD to keep in mind
- GameState includes MENU and PAUSED; GameEngine uses MENU/RUNNING/PAUSED/GAME_OVER.
- Command defines JUMP/RESTART/START/PAUSE; Pause toggles RUNNING and PAUSED.
- ScoreRepository saves only when GameEngine enters GAME_OVER; no exit hook.
- ResourceManager layer is absent for now.

## Tests by module
- GameEngine: app/src/test/java/com/flappybird/GameEngineTest.java
- World: app/src/test/java/com/flappybird/WorldTest.java
- SpawnSystem: app/src/test/java/com/flappybird/SpawnSystemTest.java
- CollisionSystem: app/src/test/java/com/flappybird/CollisionSystemTest.java
- ScoreSystem: app/src/test/java/com/flappybird/ScoreSystemTest.java
- ScoreRepository: app/src/test/java/com/flappybird/ScoreRepositoryTest.java
- Bird: app/src/test/java/com/flappybird/BirdTest.java
- PipePair: app/src/test/java/com/flappybird/PipePairTest.java
- App smoke: app/src/test/java/com/flappybird/AppTest.java
