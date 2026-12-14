# Tic-Tac-Toe

A two-player, console-based Tic-Tac-Toe game built from scratch using core Java. Players take turns placing X and O on a 3×3 board, with input validation and automatic win and draw detection.

## Features

- Two-player gameplay with X and O
- Clear 3×3 board display after every move
- Row and column input with range and occupied-cell validation
- Horizontal, vertical, and diagonal win detection
- Draw detection when the board is full
- Option to play another round
- Uses only standard Java libraries

## Technologies Used

- Java
- `java.util.Scanner` from the Java standard library

## Prerequisites

Install a Java Development Kit (JDK) that includes `javac` and `java`. Check that both commands are available in your terminal:

```bash
java -version
javac -version
```

## Compile and Run

From the project directory, compile the source file:

```bash
javac TicTacToe.java
```

Run the game:

```bash
java TicTacToe
```

## How to Play

1. Player X goes first; players then alternate turns.
2. When prompted, enter a row and column from 1 to 3, separated by a space. For example, `2 3` selects the second row and third column.
3. The program rejects invalid numbers and occupied cells.
4. Get three of your marks in a horizontal, vertical, or diagonal line to win. If all nine cells are filled without a winner, the game is a draw.
5. Choose `y` to start another round or `n` to quit.

## Example Gameplay

```text
Welcome to Tic-Tac-Toe!

   |   |   
---+---+---
   |   |   
---+---+---
   |   |   

Player X, enter row and column (1-3), separated by a space: 1 1

 X |   |   
---+---+---
   |   |   
---+---+---
   |   |   

... (players continue taking turns)

Player X wins!
Would you like to play another round? (y/n): n
Thanks for playing!
```

## Project Structure

```text
java-tic-tac-toe/
├── TicTacToe.java
├── README.md
└── .gitignore
```

## Author

Vaibhav Tripathi

## License

This project is licensed under the MIT License.

