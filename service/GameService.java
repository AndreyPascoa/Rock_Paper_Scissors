package service;

import java.util.Random;

import model.Move;

public class GameService {
	private Random random = new Random();
	
	public Move generateComputerMove() {
		Move[] options = Move.values();
		return options[random.nextInt(options.length)];
	}
	
	public String determineWinner(Move player, Move computer) {
		if (player == computer) {
	        return "Draw!";
	    } else if (player.beats(computer)) {
	        return "You won!";
	    } else {
	        return "Computer won!";
	    }
	}
}
