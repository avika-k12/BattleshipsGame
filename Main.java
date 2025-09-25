import java.util.*; //Importing all *

public class Main{

    String[][] board = new String[9][9];

    public static void main(String[] args) {
        //Intro
        System.out.println("Welcome to Battleships!");
        System.out.println("Ships hit will be marked with X, and misses will be marked with O");
        System.out.println("You will be playing against the computer - good luck!");
        System.out.println("Here is your board!");

        int size = 9;

        //Creating and printing board with water ~
        String[][] board = new String[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = "~";
            }
        }

        for (int i = 0; i < size; i++){
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }

        //Ship lengths - longer
        int[] shipLengths = {2, 3, 3, 4, 5}; //Multiple long ships
        int totalShipCells = 0;
        for (int len : shipLengths) totalShipCells += len; //Total number of ship cells on board

        //Placing the ships in random positions
        Random random = new Random();

        for (int length : shipLengths) { //Goes through each ship by length
            boolean placed = false;
            while (!placed) {
                int row = random.nextInt(size);
                int col = random.nextInt(size);
                boolean horizontal = random.nextBoolean(); //Decides if ship is horizontal or vertical
                boolean canPlace = true;

                //Checking if ship can fit
                for (int i = 0; i < length; i++) {
                    int r = row + (horizontal ? 0 : i);
                    int c = col + (horizontal ? i : 0);
                    if (r >= size || c >= size || board[r][c].equals("⏅")) {
                        canPlace = false;
                        break;
                    }
                }

                //Places the ship
                if (canPlace) {
                    for (int i = 0; i < length; i++) {
                        int r = row + (horizontal ? 0 : i);
                        int c = col + (horizontal ? i : 0);
                        board[r][c] = "⏅";
                    }
                    placed = true;
                }
            }
        }

        System.out.println("The ships have been placed!");

        //Gameplay
        int hits = 0;
        int totalGuesses = 0;
        int maxGuesses = 25;
        Scanner scanner = new Scanner(System.in);


        while (hits < totalShipCells && totalGuesses < maxGuesses) {
            //Printing board with axis and with hidden ships
            System.out.print("  "); //Column numbers
            for (int i = 1; i <= size; i++) System.out.print(i + " ");
            System.out.println();

            for (int i = 0; i < size; i++) {
                System.out.print((char)('A' + i) + " "); //Row letters
                for (int j = 0; j < size; j++) {
                    System.out.print(board[i][j].equals("⏅") ? "~ " : board[i][j] + " ");
                }
                System.out.println();
            }

            //Asking for user's guess input
            System.out.print("Enter coordinates for your guess! (e.g. A3): ");
            String coords = scanner.nextLine().toUpperCase();

            //Converting user's input
            if (coords.length() < 2) {
                System.out.println("Invalid input. Try again.");
                continue;
            }
            char rowChar = coords.charAt(0); //First character ie. letter
            int row = rowChar - 'A';
            //Each Java char has ASCII value
            //Eg. 'C' - 'A' = 67 - 65 = 2
            //Therefore this converts the letter into a row number
            int col;
            col = Integer.parseInt(coords.substring(1)) - 1;
            //Changing the user's input to make it be able to align to a column

            //Checking bounds of input to make sure it's on the board
            if (row < 0 || row >= size || col < 0 || col >= size) {
                System.out.println("Coordinates out of bounds. Try again.");
                continue;
            }

            //Checking for hits or misses
            if (board[row][col].equals("⏅")) {
                System.out.println("Hit!");
                board[row][col] = "X";
                hits++;

            } else if (board[row][col].equals("~")) {
                System.out.println("Miss!");
                board[row][col] = "O";

            } else {
                System.out.println("You already guessed this spot!");
                continue;
            }

            totalGuesses++;
            if (totalGuesses >= maxGuesses) {
                System.out.println("Out of guesses! Game over!");
                break; //Exits the loop as game over
            }

            System.out.println("Score: " + hits + " hits out of " + totalGuesses + " guesses.");

        }

        System.out.println("Congratulations! You sank all the ships!");
        System.out.println("Here was the final board:");
        //Revealing ships
        for (int i = 0; i < size; i++)
            for (int j = 0; j < size; j++)
                if (board[i][j].equals("⏅")) board[i][j] = "⏅";

        //Printing final board with all ships revealed
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
