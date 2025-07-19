public class waterpokemon extends pokemon{
    public waterpokemon(String name, int level){
        super(name, "Water", "Water", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Rock": return 2.0;
            case "Electric": return 0.5;
            default: return 1.0;
        }
    }
}