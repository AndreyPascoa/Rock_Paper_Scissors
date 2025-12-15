# Rock-Paper-Scissors Game

This is a professional, scalable, and console-based implementation of the classic **Rock-Paper-Scissors** game in Java.

## Concept

The game allows a player to play against the computer. The rules are:

- Rock beats Scissors
- Paper beats Rock
- Scissors beats Paper
- If both choose the same, it's a draw

The goal of this project is to demonstrate clean and maintainable code using proper software architecture patterns.

## Architecture

The project is structured in a professional and scalable way using the following layers:

- **Model:** Represents the game data. We use an `enum` called `Move` to represent Rock, Paper, and Scissors.
- **Service:** Contains the game logic, including generating the computer's move and determining the winner. Implemented in `GameService`.
- **Controller:** Handles user interaction and calls the service to execute the game logic. Implemented in `GameController`.
- **Main:** Entry point of the application that starts the game.

## Features

- Console-based game with user input
- Clean separation of concerns
- Scalable for future enhancements such as scoreboard or multiplayer
- Easy to test service logic independently

## How to Run

1. Clone the repository to your local machine.
2. Navigate to the project folder.
3. Compile the code:

```bash
javac Main.java
