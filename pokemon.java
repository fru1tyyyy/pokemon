public abstract class pokemon {
    private String name;
    private String defenderType;
    private String moveType;
    private int level;
    private int hp;

    public pokemon(String name, String defenderType, String moveType, int level){
        this.name = name;
        this.defenderType = defenderType;
        this.moveType = moveType;
        this.level = level;
        this.hp = 50 + level * 5;
    }

    public String getInfo(){
        return name + " (Type: " + defenderType + ", Move: " + moveType + ", Level: " + level + ", HP: " + hp + ")";
    }

    public String getName(){
        return name;
    }

    public String getDefenderType(){
        return defenderType;
    }

    public String getMoveType(){
        return moveType;
    }

    public int getHP(){
        return hp;
    }

    public int getLevel(){
        return level;
    }
    
    public void takeDamage(int dmg){
        hp -= dmg;
        if(hp < 0) hp = 0;
    }

    public boolean isDefeated(){
        return hp <= 0;
    }

    public abstract double getEffectivenessAgainst(String defenderType);
}
