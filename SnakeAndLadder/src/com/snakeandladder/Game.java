
package com.snakeandladder;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {

    private List<Player> players;
    private Dice dice;
    private Board board;
    private Scanner sc;

    public Game() {
        players = new ArrayList<>();
        dice = new Dice();
        board = new Board();
        sc = new Scanner(System.in);
    }

    // Add Players
    public void addPlayers() {

        System.out.print("Enter number of players: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= count; i++) {

            System.out.print("Enter Player " + i + " Name: ");
            String name = sc.nextLine();

            players.add(new Player(name));
        }

        System.out.println("\nPlayers Added Successfully!");
    }

    // Start Game
    public void startGame() {

        System.out.println("\n================================");
        System.out.println("       SNAKE AND LADDER");
        System.out.println("================================");

        boolean gameOver = false;

        while (!gameOver) {

            for (Player player : players) {

                System.out.println("\n" + player.getName() + "'s Turn");

                System.out.print("Press Enter to Roll Dice...");
                sc.nextLine();

                int diceValue = dice.rollDice();

                System.out.println("Dice Value: " + diceValue);

                int currentPosition = player.getPosition();
                int newPosition = currentPosition + diceValue;

                if (newPosition <= 100) {

                    newPosition = board.checkPosition(newPosition);

                    player.setPosition(newPosition);

                } else {

                    System.out.println("You need exact number to reach 100!");
                }

                System.out.println(
                    player.getName() + " Position: "
                    + player.getPosition()
                );

                if (player.getPosition() == 100) {

                    System.out.println("\n================================");
                    System.out.println("       GAME OVER!");
                    System.out.println(
                        "Winner: " + player.getName()
                    );
                    System.out.println("================================");

                    gameOver = true;
                    break;
                }
            }
        }
    }
}
