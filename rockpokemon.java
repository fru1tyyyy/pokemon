public class rockpokemon extends pokemon{
    public rockpokemon(String name, int level){
        super(name, "Rock", "Rock", level);
    }

    @Override
    public double getEffectivenessAgainst(String defenderType){
        switch(defenderType){
            case "Flying": return 2.0;
            default: return 1.0;
        }
    }
}
