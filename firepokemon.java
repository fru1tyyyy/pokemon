public class firepokemon extends pokemon{
    public firepokemon(String name, int level){
        super(name, "Fire", "Fire", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Flying": return 2.0;
            case "Water": return 0.5;
            default: return 1.0;
        }
    }
}
