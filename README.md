# LiveRank

A modular real-time leaderboard application built with Jetpack Compose, Kotlin Coroutines, Flow, MVVM, and Clean Architecture.

---

## Architecture

MVVM + Clean Architecture

Modules

- app
- feature-leaderboard
- domain
- data
- core
- core-model
- score-engine
- leaderboard-engine

---

## Features

- Real-time leaderboard
- Random score generation
- Automatic ranking
- Tie handling
- Rank movement animation
- StateFlow-based reactive UI
- Modular architecture
- Unit tested business logic

---

## Tech Stack

- Kotlin
- Jetpack Compose
- Coroutines
- Flow
- StateFlow
- Hilt
- MVVM
- Clean Architecture

---

## Project Structure

Score Engine
↓
Leaderboard Engine
↓
Repository
↓
Use Cases
↓
ViewModel
↓
Compose UI

---

## How to Run

1. Clone the repository.

2. Open in Android Studio.

3. Sync Gradle.

4. Run the app.

Minimum SDK: 24

Target SDK: Latest

---

## Responsibilities

### Score Engine

- Generates score updates
- Uses Flow
- UI independent

### Leaderboard Engine

- Processes score updates
- Calculates rankings
- Publishes leaderboard state

### Domain

- Repository
- Use Cases

### Feature

- ViewModel
- Compose UI

---

## Testing

Unit Tests

- RankingCalculatorTest
- DefaultLeaderboardEngineTest

---

## Performance

- Immutable UI state
- StateFlow
- LazyColumn
- Stable keys
- Minimal recomposition
- Lifecycle-aware coroutines

---

## Trade-offs

- Simplicity prioritized over advanced ranking algorithms.
- Full ranking recalculation after each score update is acceptable for this assignment but would be replaced by incremental ranking in production.

---

## Future Improvements

- WebSocket backend
- Incremental ranking
- Paging
- Offline cache
- Analytics
- Anti-cheat
- CI/CD
- Performance benchmarking

---

## Author

Rahul Sharma
Senior Android Developer