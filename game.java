import java.util.*;

public class game{
    private List<pokemon> available = new ArrayList<>();
    private player player = new player();
    private int lastBattleScore = 0;

    public int getLastBattleScore(){
        return lastBattleScore;
    }

    public void startGame(){
        List<pokemon> allPokemon = pokemonlist.getAllPokemon();
        Collections.shuffle(allPokemon);
        available = allPokemon.subList(0, 3);

        System.out.println("\nChoose one Pokémon to catch:");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + ". " + available.get(i).getInfo());
        }
    }

    public void catchPokemon(int choice){
        if (choice < 1 || choice > 3) {
            System.out.println("Invalid choice.");
            return;
        }
        pokemon chosen = available.get(choice - 1);
        player.addPokemon(chosen);
        System.out.println("You caught: " + chosen.getInfo());
    }

    public void battleWithWildPokemon(){
        if (!player.enoughPokemon()){
            System.out.println("You need at least 2 Pokémon to battle!");
            return;
        }

        List<pokemon> wildOptions = pokemonlist.getAllPokemon();
        Collections.shuffle(wildOptions);
        pokemon wild1 = wildOptions.get(0);
        pokemon wild2 = wildOptions.get(1);

        System.out.println("\nTwo wild Pokémon appeared!");
        System.out.println("1. " + wild1.getInfo());
        System.out.println("2. " + wild2.getInfo());

        System.out.println("\nYour Pokémon:");
        player.showCaughtPokemon();

        Scanner scanner = new Scanner(System.in);
        System.out.print("Choose your first Pokémon: ");
        int first = scanner.nextInt();
        System.out.print("Choose your second Pokémon: ");
        int second = scanner.nextInt();

        if (first == second || first < 1 || second < 1 || first > player.getCaughtList().size() || second > player.getCaughtList().size()){
            System.out.println("Invalid selection. Battle cancelled.");
            return;
        }

        pokemon p1 = player.getPokemon(first - 1);
        pokemon p2 = player.getPokemon(second - 1);

        System.out.println("\nYou chose:");
        System.out.println("- " + p1.getInfo());
        System.out.println("- " + p2.getInfo());

        System.out.println("\nBattle Start!");
        System.out.println("\n--- Battle 1: " + p1.getName() + " vs " + wild1.getName() + " ---");
        simulateBattle(p1, wild1);
        tryToCatch(wild1);

        System.out.println("\n--- Battle 2: " + p2.getName() + " vs " + wild2.getName() + " ---");
        simulateBattle(p2, wild2);
        tryToCatch(wild2);
    }

    private void simulateBattle(pokemon playerPoke, pokemon enemyPoke){
        while (!playerPoke.isDefeated() && !enemyPoke.isDefeated()){
            double eff1 = playerPoke.getEffectivenessAgainst(enemyPoke.getDefenderType());
            int dmg1 = (int) (10 * eff1);
            enemyPoke.takeDamage(dmg1);
            System.out.println(playerPoke.getName() + " attacks " + enemyPoke.getName() + " for " + dmg1 + " damage. (" + enemyPoke.getHP() + " HP left)");

            if (enemyPoke.isDefeated()){
                System.out.println(enemyPoke.getName() + " is defeated.");
                break;
            }

            double eff2 = enemyPoke.getEffectivenessAgainst(playerPoke.getDefenderType());
            int dmg2 = (int) (10 * eff2);
            playerPoke.takeDamage(dmg2);
            System.out.println(enemyPoke.getName() + " attacks " + playerPoke.getName() + " for " + dmg2 + " damage. (" + playerPoke.getHP() + " HP left)");

            if (playerPoke.isDefeated()){
                System.out.println(playerPoke.getName() + " is defeated.");
            }
        }

        boolean playerWon = !playerPoke.isDefeated() && enemyPoke.isDefeated();
        int score = calculateScore(playerPoke, enemyPoke, playerWon);
        lastBattleScore = score;
        System.out.println("Battle Score: " + score);
    }

    private int calculateScore(pokemon player, pokemon enemy, boolean win){
        int score = (player.getLevel() * 10) + (enemy.getLevel() * 5);
        if (win) score += 50;
        return score;
    }

    public void tryToCatch(pokemon wild){
        Scanner scanner = new Scanner(System.in);
        if (!wild.isDefeated()) {
            System.out.println(wild.getName() + " is not defeated. Defeat it first :)");
            return;
        }

        System.out.println("\nYou can now try to catch " + wild.getName() + "!");
        System.out.println("Choose a Poké Ball:");
        System.out.println("1. Poké Ball");
        System.out.println("2. Great Ball");
        System.out.println("3. Ultra Ball");
        System.out.println("4. Master Ball");
        System.out.print("Enter choice (1-4): ");
        int ballChoice = scanner.nextInt();

        if (ballChoice < 1 || ballChoice > 4){
            System.out.println("Invalid choice.");
            return;
        }

        pokeball ball = new pokeball(ballChoice);
        System.out.println("Rolling...");
        if (ball.tryCatch(wild)) {
            player.addPokemon(wild);
            System.out.println("You caught " + wild.getName() + "!");
        } else {
            System.out.println("Better luck next time.");
        }
    }
}
