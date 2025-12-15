package controller;

import java.util.Scanner;

import model.Move;
import service.GameService;

public class GameController {
	private GameService gameService = new GameService();
	private Scanner sc = new Scanner(System.in);
	
	private Move getPlayerMove() {
		System.out.print("Choose rock, paper, or scissors: ");
		while(true) {
			String input = sc.nextLine().toUpperCase();
			try {
				return Move.valueOf(input);
			}catch (IllegalArgumentException e) {
                System.out.println("Invalid option! Choose rock, paper, or scissors:");
            }
		}
	}
	
	public void start() {
		char playAgain;
		
		do {
			Move player = getPlayerMove();
			Move computer = gameService.generateComputerMove();
			
			System.out.print("Computer choose: " + computer + "\n");
			String result = gameService.determineWinner(player, computer);
			System.out.print(result);
			
			System.out.println("\nDo you want to play again? (y/n)");
			
			playAgain = sc.nextLine().toLowerCase().charAt(0);
			
		}while(playAgain == 'y');
	}
}
