public class pokeball {
    private double baseRate;

    public pokeball(int type){
        switch(type){
            case 1:
            baseRate = 0.2;
            break;
            case 2:
            baseRate = 0.4;
            break;
            case 3:
            baseRate = 0.6;
            break;
            case 4:
            baseRate = 0.8;
            break;
            default:
            baseRate = 0.0;
            break;
        }
    }

    public boolean tryCatch(pokemon wild){
        double penalty = wild.getLevel() * 0.03;
        double catchChance = baseRate - penalty;
        return Math.random() <= catchChance;
    }
}
