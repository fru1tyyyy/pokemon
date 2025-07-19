public class psychicpokemon extends pokemon{
    public psychicpokemon(String name, int level){
        super(name, "Psychic", "Psychic", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Poison": return 2.0;
            case "Ghost": return 0.5;
            default: return 1.0;
        }
    }
}
