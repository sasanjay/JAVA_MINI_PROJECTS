import java.util.*;

public class TicTacToe {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char[][] board = new char[3][3];

        // initialize the matrix with the space
        for (int i = 0; i < board.length; i++) {
            Arrays.fill(board[i], ' ');
        }
        char player = 'X';
        boolean isGiven = false;

        while (!isGiven) {
            display(board);
            System.out.print("Player " + player + " Enter the Row number : ");
            int row = sc.nextInt();

            if (row > 2) continue;
            System.out.print("Player " + player + " Enter the column number : ");
            int col = sc.nextInt();

            if (col > 2) continue;

            if (board[row][col] == ' ') {
                board[row][col] = player;
                isGiven = haveWon(board, player);

                if (isGiven) {
                    display(board);
                    System.out.println("Player " + player + " Has WON");
                }
                else
                    player = (player == 'X') ? 'O' : 'X';
            } else
                System.out.println("Invalid Move");
        }
    }

    private static boolean haveWon(char[][] board, char player) {

        for (int i = 0; i < board.length; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player)
                return true;
        }

        for (int i = 0; i < board[0].length; i++) {
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player)
                return true;
        }

        if (board[0][0] == player && board[1][1] == player && board[2][2] == player)
            return true;

        if (board[0][2] == player && board[1][1] == player && board[2][0] == player)
            return true;

        return false;
    }

    private static void display (char[][] board) {
        // display the board for every iteration
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (j==0)
                    System.out.print(i+" -> "+"| ");

                System.out.print(board[i][j]+" | ");
            }
            System.out.println();
        }
    }
}
