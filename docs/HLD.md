# Flappy Bird（JavaFX）高层设计（HLD）画布
> 目标：为 Java 课程大作业提供一份可实现、可答辩、可迭代的高层设计。重点体现：模块清晰、状态机明确、可扩展、可保留中间工程。

---

## 1. 项目概述

### 1.1 项目简介
- 项目名称：Flappy Bird Game（Java）
- 技术栈：Java（JDK 版本由 Toolchains 锁定），**JavaFX**（Application/Stage/Scene/Canvas），帧循环使用 **AnimationTimer**（或 Timeline），渲染使用 **GraphicsContext**
- 运行平台：Windows / macOS / Linux（桌面端）
- 游戏玩法：玩家控制小鸟跳跃躲避管道，穿越管道得分，碰撞即结束。

### 1.2 设计目标
- **可交付**：能运行、可玩、可复现评分点。
- **可答辩**：结构清晰、关键流程明确（状态机/帧循环/碰撞/计分）。
- **可扩展**：支持难度曲线、暂停、音效、皮肤等扩展。
- **易调试**：逻辑与渲染分离，资源集中管理。

### 1.3 构建与依赖管理（Gradle）
- 本项目使用 **Gradle** 管理构建与依赖（如 `run` / `test` / `build` 等任务），避免手工配置 classpath。
- JavaFX 相关模块/依赖（OpenJFX）通过 Gradle 声明与拉取，保证不同环境下运行一致。
- 使用 **Gradle Wrapper**（`./gradlew` / `gradlew.bat`）保证不同电脑与不同环境下构建工具版本一致，提交时一并包含 `gradle/wrapper/*` 与脚本文件。
- 使用 **Java Toolchains** 显式声明并锁定项目编译/运行所需的 JDK 版本（例如 Java 17/21 等），即使本机安装了多个 JDK 也能保持一致性。

---

## 2. 高层架构

### 2.1 分层架构（推荐三层）

1) **Presentation（UI 层）**
- JavaFX 窗口与场景管理（Stage/Scene）、绘制（Canvas/GraphicsContext 或 Scene Graph）、输入监听（键盘/鼠标）
2) **Game Core（核心层）**
- 游戏状态机、物理更新、管道生成、碰撞检测、计分规则

3) **Infra（基础设施层）**
- 资源加载与缓存、最高分读写、配置

> 原则：UI 只“画”和“收输入”；Core 只“算”；Infra 只“读写/加载”。

---

### 2.2 架构约束与落地方案（本项目采用）

- **依赖方向固定**：UI → Core →（依赖）Infra（接口）；Infra 不反向依赖 UI/Core。
- **输入统一走命令管道**：UI 监听键鼠事件 → InputController 映射为 Command（Jump/Pause/Restart/Start）→ Engine 入队 → 每帧 update 开头统一消费。
- **时间步进策略**：JavaFX AnimationTimer/Timeline 固定 tick（建议 60 FPS），Core 使用固定 dt（如 1/60s）进行更新，保证行为一致。
- **参数集中管理**：gravity/jumpStrength/pipeSpeed/spawnInterval/gap 等统一放入 GameConfig，便于调参与扩展难度曲线。
- **IO 与资源加载约束**：资源在启动阶段加载并缓存；最高分落盘在 Game Over（或退出）时保存，避免每帧 IO。

### 2.3 可选工程化增强（不影响基本功能）

- **State Pattern**：将 MENU/RUNNING/PAUSED/GAME_OVER 细化为状态类，减少大段 switch。
- **Renderer 解耦**：将渲染逻辑提取为 Renderer，GamePanel 只负责调用 render(world, state)。
- **Headless Core**：Core 不依赖 JavaFX UI 类型，便于单元测试与逻辑回放。
- **Hitbox 轻量抽象**：统一碰撞盒并复用对象，减少每帧 new 与 GC 抖动。

---

## 3. 模块与职责（HLD 粒度）

$1- **MainApp（extends javafx.application.Application）**
  - 创建主窗口（Stage），初始化 Scene，设置根节点与页面切换
  - 在窗口标题或 About 中展示：学号/姓名/项目 ID

- **GameView（Canvas）**
  - 持有 Canvas 与 GraphicsContext，负责承载渲染输出
  - 注册输入监听（键盘/鼠标），将事件交给 InputController
  - 每帧调用一次渲染（renderer.render(...)），不直接修改 World

- **Renderer**
  - 统一绘制顺序：背景 → 管道 → 鸟 → 地面 → HUD/提示
  - 负责图片缩放与文字绘制细节（抗锯齿、对齐、字体等）

- **InputController**
  - 将 JavaFX 键盘/鼠标事件映射为游戏命令（Command）：Jump / Pause / Restart / Start
  - 将 Command 入队交给 GameEngine（`engine.enqueueCommand(cmd)`），由 Core 在 update() 开头统一消费
$3
- **GameEngine**
  - 维护状态机（MENU/RUNNING/PAUSED/GAME_OVER）
  - 提供 update(dt) 入口，协调各系统

- **World**
  - 存放实体：Bird、PipePair 列表
  - 存放数据：score、highScore、isStarted

- **SpawnSystem**
  - 控制管道生成间隔与随机高度

- **CollisionSystem**
  - AABB 矩形碰撞：Bird vs Pipe、Bird vs Ground/Ceiling

- **ScoreSystem**
  - 通过“穿过管道中心线”计分（避免重复计分）
  - 更新最高分（并触发落盘）

### 3.3 基础设施模块
- **ResourceManager**
  - 加载并缓存 BufferedImage（启动一次加载）
  - 管理资源路径与容错（资源缺失给默认占位）

- **ScoreRepository**
  - 最高分持久化：txt / properties / json（任选其一）
  - 提供 load()/save(highScore)
  - 保存时机建议：**游戏结束（GAME_OVER）或程序退出时**，避免每帧写文件造成卡顿


---

## 4. 游戏主循环（Frame Loop）

$1- 推荐使用 JavaFX **AnimationTimer**（适合按真实时间差 dt 更新）：
  - 每帧回调 `handle(now)`：计算 `dt = (now - lastNow) / 1e9`
  - 调用 `engine.update(dt)`，随后 `renderer.render(world, state, graphicsContext)`
- 备选：使用 **Timeline**（固定帧率，dt 固定为 1/60s），实现更简单、表现更一致
- 线程约束：更新与渲染都在 JavaFX Application Thread 上执行，tick 内避免阻塞 IO（如读写文件/加载大资源）
$3 update(dt) 典型顺序
1. 命令消费（Jump/Pause/Restart/Start）
2. 物理更新（重力、速度、位置）
3. 管道移动与生成（SpawnSystem）
4. 碰撞检测（CollisionSystem）
5. 计分更新（ScoreSystem）
6. 状态切换（GAME_OVER 等）

---

## 5. 状态机设计

### 5.1 状态定义
- **MENU**：展示标题与开始提示
- **RUNNING**：游戏进行中
- **PAUSED**：暂停（停止更新位置，只允许恢复/重开）
- **GAME_OVER**：展示结束与分数

### 5.2 状态转移
- MENU → RUNNING：玩家第一次跳跃/点击开始
- RUNNING → PAUSED：按 P
- PAUSED → RUNNING：再按 P
- RUNNING → GAME_OVER：碰撞发生
- GAME_OVER → MENU/RUNNING：按 R 重置或点击重开

---

## 6. 数据与规则（高层）

### 6.0 坐标系与尺寸约定
- 坐标系：以 Canvas 左上角为 (0,0)，x 向右、y 向下，单位为像素。
- 尺寸：窗口/面板采用固定分辨率（如 480×640，可在 GameConfig 中配置）。
- 缩放：若图片需要缩放，缩放后的宽高应同步用于 hitbox（避免“图像与碰撞盒不一致”）。

### 6.1 物理规则
- Bird：
  - `velocityY += gravity * dt`
  - `y += velocityY * dt`
  - jump：`velocityY = -jumpStrength`

### 6.2 管道规则
- PipePair：上管/下管 + gap
- 管道水平匀速移动
- 当 PipePair 超出屏幕左侧：移除

### 6.3 计分规则
- Bird 通过 PipePair 的 x 中线且未计分 → score++
- 记录最高分并持久化

---

## 7. 关键接口（HLD 级别）

- `GameEngine.enqueueCommand(Command cmd)`
- `GameEngine.update(double dt)`
- `World.reset()`
- `SpawnSystem.update(double dt, World w)`
- `CollisionSystem.check(World w) -> boolean`
- `ScoreSystem.update(World w)`
- `InputController.mapKeyOrMouseEvent(...) -> Command`（映射规则）
- `ResourceManager.getImage(String key)`
- `ScoreRepository.load()` / `ScoreRepository.save(int highScore)`（保存时机：Game Over 或退出）
## 8. 里程碑与中间工程（强烈建议保留）

### 8.0 版本管理（Git + Tag）
- 本项目**显式使用 Git 进行版本管理**，每完成一个可运行里程碑即提交并打版本标签（tag）。
- 采用语义化或课程友好的标签命名（任选其一，保持一致）：
  - 语义化：`v0.1`、`v0.2`、`v1.0`…
  - 里程碑式：`v0-window`、`v1-bird`、`v2-scroll`、`v3-pipes`、`v4-collision`、`v5-score`
- 要求：**每个 tag 对应一个“可运行、可演示”的版本**，便于答辩时展示项目演进与中间成果。
- 基本操作示例（写在报告/答辩口述均可）：
  - `git tag v3-pipes` → 标注管道生成与移动版本
  - `git push --tags` → 推送标签（若使用远程仓库）



- **v0**：窗口与背景绘制
- **v1**：鸟 + 跳跃 + 重力
- **v2**：地面/背景滚动
- **v3**：管道生成与移动
- **v4**：碰撞 + Game Over + 重开
- **v5**：计分 + 最高分落盘
- **v6（可选加分）**：难度曲线/暂停/音效/皮肤

> 每个版本都能跑，按版本提交/打 tag，答辩时直接展示演进。

---

## 9. 可扩展点（为答辩准备）

- 难度曲线：随分数提升管道速度/缩小 gap/缩短生成间隔
- 暂停：状态机 + UI overlay
- 音效：jump/hit/score
- 多皮肤：资源 key 切换
- 排行榜：本地 topN 保存

---

## 10. 风险与应对

- JavaFX 渲染与帧率：避免每帧创建大量对象；渲染集中在 Renderer/Canvas，减少 GC 抖动以保持稳定帧率

