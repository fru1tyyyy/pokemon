import java.util.ArrayList;
import java.util.List;

public class player{
    private List<pokemon> caughtList = new ArrayList<>();

    public void addPokemon(pokemon p){
        caughtList.add(p);
    }

    public List<pokemon> getCaughtList(){
        return caughtList;
    }

    public boolean enoughPokemon(){
        return caughtList.size() >= 2;
    }

    public pokemon getPokemon(int index){
        return caughtList.get(index);
    }

    public void showCaughtPokemon(){
        for(int i = 0; i < caughtList.size(); i++){
            System.out.println((i + 1) + ". " + caughtList.get(i).getInfo());
        }
    }
}
