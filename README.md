&#x20;\<div align="center">

# Reversi

**A Java implementation of the classic two-player strategy game.**

\


\</div>

---

## Overview

A digital recreation of the classic *Reversi* (Othello) board game, developed in Java using `java.awt`.

The project explores object-oriented programming, 2D grid management, directional move validation, and event-driven input handling through a custom-rendered game interface.

## Features

- **8×8 Game Board** — Standard Reversi layout with Black and White starting pieces.
- **Move Validation** — Checks all eight directions to identify valid moves and captured pieces.
- **Disk Flipping** — Automatically flips opponent pieces when they are flanked.
- **Mouse Controls** — Place pieces by clicking valid board positions.
- **Live Scoreboard** — Displays current player, piece counts, and game progress.
- **Game Over Detection** — Recognizes when no further moves are possible and announces the winner or a tie.
- **Custom Rendering** — AWT canvas with double-buffered rendering for smooth updates.

## Gameplay

\<div align="center">

\<img width="851" height="874" alt="Screenshot 2026-12-13 at 6 43 34 PM" src="https://github.com/user-attachments/assets/bd92e934-7919-4505-87cb-84dc1e2e9564" />

\<img width="842" height="870" alt="Screenshot 2026-12-13 at 6 44 11 PM" src="https://github.com/user-attachments/assets/3011fb0b-a346-474c-bc15-42e3fe19e9ea" />

## Controls

| Input        | Action                         |
| :----------- | :----------------------------- |
| `Left Click` | Place a disk on a valid square |

## Getting Started

**Requirements:** JDK 8 or later.

Clone the repository and run the game:

```bash
git clone https://github.com/Scottd28/reversi.git
cd reversi
javac *.java
java Reversi
```

## Project Structure

| Class               | Responsibility                                                             |
| :------------------ | :------------------------------------------------------------------------- |
| `Reversi`           | Entry point, window initialization, mouse input, HUD, and game-over screen |
| `Board`             | Board state, turn management, move validation, and disk flipping           |
| `Disk`              | Game piece representation, color state, and rendering                      |
| `Game`              | AWT frame and canvas setup, rendering, and refresh loop                    |
| `Pair`              | Generic coordinate-pair utility for directional vectors                    |
| `Polygon` / `Shape` | Base geometric classes and interfaces                                      |

## Contributors

\<div align="center">

\<a href="[https://github.com/Scottd28/reversi/graphs/contributors](https://github.com/Scottd28/reversi/graphs/contributors)">   \<img src="[https://contrib.rocks/image?repo=Scottd28/reversi](https://contrib.rocks/image?repo=Scottd28/reversi)" alt="Contributors" /> \</a>

\</div>

## Acknowledgments

Base `Game` canvas and rendering framework by Dan Leyzberg and Art Simon.

---

\<div align="right">
&#x20; \<a href="#readme-top">Back to top ↑\</a>
\</div>
