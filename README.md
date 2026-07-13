# 🐍 Snake Game - JavaFX

A modern take on the classic Snake game built using **JavaFX**. The game offers two different gameplay experiences: **Endless Mode** for classic survival gameplay and **Adventure Mode** with level-based progression. As the game progresses, the snake moves faster, making each session more challenging.

# Game Modes

## Endless Mode

Endless Mode follows the traditional Snake gameplay.

Your objective is to survive for as long as possible by collecting apples and growing the snake.

- Every apple increases your score.
- As your score increases, the snake gradually moves faster.
- The game continues until the snake collides with a wall or itself.
- Try to beat your personal high score.

### Endless Mode Gameplay

![Endless Mode Gameplay](Screenshots/EndlessModeGameplay.png)

---

## Adventure Mode

Adventure Mode introduces level-based progression.

Instead of playing endlessly, each level requires you to collect a specific number of apples before advancing.

As you progress:

- The speed increases after every completed level.
- Each new level becomes more challenging.
- Completing the final level displays the victory screen.

This mode focuses on completing objectives while adapting to the increasing difficulty.

### Adventure Mode Gameplay

![Adventure Mode Gameplay](Screenshots/AdventureModeGameplay.png)

---

# Main Menu

Players can choose between Endless Mode and Adventure Mode before starting the game.

![Main Menu](Screenshots/MainMenu.png)

---

# High Score System

The game keeps track of your highest score by saving it locally.

Whenever a game ends:

- The current score is compared with the saved high score.
- If a new high score is achieved, it automatically replaces the previous one.
- The high score is loaded every time the game starts, allowing it to persist between sessions.

---

# Implementation Details

The game runs using a continuous game loop that repeatedly performs the following steps:

1. Reads player input.
2. Moves the snake.
3. Detects collisions with walls and the snake itself.
4. Checks whether food has been collected.
5. Increases the snake's length and updates the score.
6. Generates new food.
7. Renders the updated game state.

Food is randomly generated while ensuring that it never appears on a position already occupied by the snake.

---

# Algorithms & Data Structures

### LinkedList

The snake's body is implemented using Java's **LinkedList**.

- Every movement adds a new head segment using `addFirst()`.
- If no food is collected, the tail segment is removed using `removeLast()`.
- When food is eaten, the tail is not removed, allowing the snake to grow naturally.

Using a LinkedList makes movement and growth efficient because adding to the front and removing from the end are fast operations.

### Collision Detection

The game continuously checks for:

- Wall collisions
- Self-collisions

If either condition is met, the game ends immediately.

### Random Food Generation

Food is placed at random positions on the game board while ensuring it never spawns on top of the snake.

### High Score Logic

The game compares the current score with the saved high score whenever a game ends.

If the current score is higher, the saved high score is updated automatically.

---

# Screenshots

## Main Menu

![Main Menu](Screenshots/MainMenu.png)

---

## Endless Mode

![Endless Mode Gameplay](Screenshots/EndlessModeGameplay.png)

---

## Adventure Mode

![Adventure Mode Gameplay](Screenshots/AdventureModeGameplay.png)

---

## Endless Mode - Game Over

![Game Over](Screenshots/Gameover.png)

---

## Adventure Mode - Victory Screen

![Victory Screen](Screenshots/AdventureModeGameover.png)

---

# Controls

- **Arrow Keys** or **WASD** – Move the snake

---

# Technologies Used

- Java
- JavaFX
- Maven
- CSS (JavaFX Styling)

---

# How to Run

1. Clone the repository.

```bash
git clone https://github.com/yourusername/Snake-Game-JavaFX.git
```

2. Open the project in IntelliJ IDEA.

3. Build the Maven project.

4. Run the application.

---

# Future Improvements

- 🔊 Sound effects
- 🎵 Background music
- ⭐ Power-ups and obstacles
- 🎨 Additional themes
- ⏸ Pause menu
- 🌍 Online leaderboard
