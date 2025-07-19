public class poisonpokemon extends pokemon{
    public poisonpokemon(String name, int level){
        super(name, "Poison", "Poison", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Grass": return 2.0;
            case "Psychic": return 0.5;
            default: return 1.0;
        }
    }
}
