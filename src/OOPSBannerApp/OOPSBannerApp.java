package OOPSBannerApp;
import java.io.*;
import java.util.*;

public class OOPSBannerApp {



    public class CollegeCodingArcade {

        public static String playRound(String playerMove, String computerMove) {
            if (playerMove.equalsIgnoreCase(computerMove)) {
                return "Draw";
            }
            if ((playerMove.equalsIgnoreCase("Rock") && computerMove.equalsIgnoreCase("Scissors"))
                    || (playerMove.equalsIgnoreCase("Paper") && computerMove.equalsIgnoreCase("Rock"))
                    || (playerMove.equalsIgnoreCase("Scissors") && computerMove.equalsIgnoreCase("Paper"))) {
                return "Player Wins";
            }
            return "Computer Wins";
        }

        public static String normalize(String move) {
            return move.substring(0, 1).toUpperCase() + move.substring(1).toLowerCase();
        }

        public static boolean isValid(String move) {
            return move.equalsIgnoreCase("Rock") || move.equalsIgnoreCase("Paper") || move.equalsIgnoreCase("Scissors");
        }

        public static void main(String[] args) {
            final int N = 5;
            String[] moves = {"Rock", "Paper", "Scissors"};
            String[][] table = new String[N][4];
            int wins = 0, losses = 0, draws = 0;

            Scanner sc = new Scanner(System.in);
            Random rand = new Random();

            for (int i = 0; i < N; i++) {
                String playerMove;
                do {
                    System.out.print("Round " + (i + 1) + " - Enter your move (Rock/Paper/Scissors): ");
                    playerMove = sc.next();
                    if (!isValid(playerMove)) {
                        System.out.println("Invalid move. Try again.");
                    }
                } while (!isValid(playerMove));

                playerMove = normalize(playerMove);
                String computerMove = moves[rand.nextInt(3)];
                String result = playRound(playerMove, computerMove);

                if (result.equals("Player Wins")) {
                    wins++;
                } else if (result.equals("Computer Wins")) {
                    losses++;
                } else {
                    draws++;
                }

                table[i][0] = String.valueOf(i + 1);
                table[i][1] = playerMove;
                table[i][2] = computerMove;
                table[i][3] = result;

                System.out.println("Computer played: " + computerMove + " -> " + result);
                System.out.println();
            }

            System.out.println("=================== SCOREBOARD ===================");
            System.out.printf("%-8s %-12s %-15s %-15s%n", "Round", "Player", "Computer", "Result");
            System.out.println("--------------------------------------------------");
            for (int i = 0; i < N; i++) {
                System.out.printf("%-8s %-12s %-15s %-15s%n", table[i][0], table[i][1], table[i][2], table[i][3]);
            }
            System.out.println("--------------------------------------------------");

            double winPercent = (wins * 100.0) / N;
            System.out.println("Wins: " + wins + " | Losses: " + losses + " | Draws: " + draws
                    + " | Win % = " + String.format("%.1f", winPercent) + "%");

            sc.close();
        }
    }}









