public class grasspokemon extends pokemon{
    public grasspokemon(String name, int level){
        super(name, "Grass", "Grass", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Poison": return 2.0;
            case "Fire": return 0.5;
            default: return 1.0;
        }
    }
}
