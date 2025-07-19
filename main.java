import java.util.Scanner;

public class main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        score score = new score();
        boolean playAgain = true;
        while(playAgain){
            game game = new game();
            System.out.println("Welcome to Pokemon game!!!");
            for(int i = 0; i < 3; i++){
                game.startGame();
                System.out.print("Choose between 1 to 3: ");
                int choice = scanner.nextInt();
                game.catchPokemon(choice);
            }
            game.battleWithWildPokemon();

            System.out.print("\nEnter your name for the scoreboard: ");
            String name = scanner.next();
            score.addScore(name, game.getLastBattleScore());
            score.displayTopScores();

            System.out.print("Play again? (y/n)");
            String answer = scanner.next().toLowerCase();
            if(!answer.equals("yes") && !answer.equals("y")){
                playAgain = false;
                System.out.println("Bye bye, thx for playing :D");
            }
        }
    }
}
