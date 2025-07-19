public class ghostpokemon extends pokemon{
    public ghostpokemon(String name, int level){
        super(name, "Ghost", "Ghost", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Psychic": return 2.0;
            case "Poison": return 0.5;
            default: return 1.0;
        }
    }
}
