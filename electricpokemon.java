public class electricpokemon extends pokemon{
    public electricpokemon(String name, int level){
        super(name, "Electric", "Electric", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Psychic": return 2.0;
            case "Rock": return 0.5;
            default: return 1.0;
        }
    }
}
