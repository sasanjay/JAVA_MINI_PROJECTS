import java.util.*;

public class Hangman_game {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        String[] fruit_name = {"","KIWI","RASPBERRY","PERSIMMON","FIG","MANGUSTEEN","DRAGONFRUIT","PEACH","APRICOT","MULBERRY"
                ,"GRAPES"};

        String[] company_name = {"","TCS","WIPRO","TECHMAHINDRA","ACCENTURE","ZOHO","HCL","PROPEL","PAYPAL","AMAZON","DELL"};

        String[] app_name = {"","WHATSAPP","INSTAGRAM","BYJU","GOGGLEPAY","AMAZON","LINKEDIN","NAUKRI","MICROSOFTTEAM","TELEGRAM","RAPIDO"};

        System.out.println("****************************");
        System.out.println("Welcome to JAVA Hangman Game");
        System.out.println("******************************");
        Thread.sleep(1000);

        System.out.print("Enter the USER NAME : ");
        String name = sc.nextLine();

        boolean game = true;

        while (game) {
            Thread.sleep(1000);
            System.out.println("\nEnter the Category You want\n1.Fruit Name\n2.Application Name\n3.Company Name\n4.Exit from the Application");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 : hangManGame(fruit_name,"FRUIT",name);
                         break;

                case 2 : hangManGame(app_name,"APPLICATION",name);
                         break;

                case 3 : hangManGame(company_name,"ORGANIZATION",name);
                         break;

                case 4 : game = false;
                         break;

                default:
                    System.out.println("Enter the Valid number");
            }
        }

    }

    private static void hangManGame(String[] choosen_game, String choosen, String name) throws Exception {

        int random = (int)(Math.random()*9+1);

        String word = choosen_game[random];

        char[] nums = word.toCharArray();

        int wrongGuess = 0;
        List<Character> character = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            character.add('_');
        }

        while (wrongGuess < 6) {
            Thread.sleep(1000);
            System.out.println("\n***** Welcome " + name + " Let's HANGMAN GAME *****");

            System.out.print("GUESS THE CHARACTER "+choosen+" NAME OF  : ");
            for (char c : character) {
                System.out.print(c + " ");
            }
            char guess = sc.next().toUpperCase().charAt(0);
            int count = 0, wrong = 0;

            if (word.indexOf(guess) >= 0) {
                System.out.println("\t\t<------|Correct guess|----->\n");
                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] == guess) {
                        character.set(i, guess);
                        count++;
                        nums[i] = ' ';
                        break;
                    }
                }
                if (count == 0) {
                    wrongGuess++;
                    getHangmanArt(wrongGuess);
                }
            } else {
                wrong++;
                System.out.println("\t\t<------|WRONG GUESS|------>\n");
                System.out.println(getHangmanArt(wrongGuess));
            }

            System.out.print("\t\t\t\t");
            for (char c : character) {
                System.out.print(c + " ");
            }
            System.out.println();

            if (!(wrongGuess > 6)) {
                if (wrongGuess < 5) {
                    System.out.println("Still you have " + (5 - wrongGuess) + " Chances ");
                }
            }
            // System.out.println(getHangmanArt(wrongGuess));

            if (wrong == 1) wrongGuess++;

            if (wrongGuess > 5) {
                System.out.println("SORRY You have LOST! BETTER LUCK");
                System.out.println("The Fruit name is :  " + word);

            }
            if (!character.contains('_')) {
                System.out.println("CONGRATS You have WON! NICE GAME");
                System.out.println("The "+choosen+" name is :  " + word);
                break;
            }
        }
    }

    private static String getHangmanArt(int wordGuess) {

        return switch (wordGuess) {
            case 0 ->
                """
                |
                |
                | 
                | 
                """;

            case 1 -> """
                       ____
                      |    |
                      | 
                      | 
                      |
                     """;

            case 2 -> """
                      ____
                     |    |
                     |    O
                     |    
                     |
                     """;

            case 3 -> """
                      ____
                     |    |
                     |    0
                     |    | 
                     |
                     """;

            case 4 -> """
                      ____
                     |    |
                     |    O
                     |   /|\\
                     |
                     """;

            case 5 -> """
                      ____
                     |    |
                     |    O
                     |   /|\\
                     |   / \\
                     """;

            default -> "";
        };
    }
}
