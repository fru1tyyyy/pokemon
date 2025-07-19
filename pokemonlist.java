import java.util.*;

public class pokemonlist{
    public static List<pokemon> getAllPokemon(){
        List<pokemon> all = new ArrayList<>();
        all.addAll(getFirePokemon());
        all.addAll(getWaterPokemon());
        all.addAll(getElectricPokemon());
        all.addAll(getGrassPokemon());
        all.addAll(getGhostPokemon());
        all.addAll(getPoisonPokemon());
        all.addAll(getPsychicPokemon());
        all.addAll(getRockPokemon());
        return all;
    }

    public static List<pokemon> getFirePokemon(){
        return Arrays.asList(
            new firepokemon("Charmender", 5),
            new firepokemon("Vulpix", 5),
            new firepokemon("Ponyta", 5),
            new firepokemon("Growlithe", 5),
            new firepokemon("Magmar", 5),
            new firepokemon("Torchic", 5),
            new firepokemon("Cyndaquil", 5)
        );
    }

    public static List<pokemon> getWaterPokemon(){
        return Arrays.asList(
            new waterpokemon("Squirtle", 5),
            new waterpokemon("Magikarp", 5),
            new waterpokemon("Poliwag", 5),
            new waterpokemon("Psyduck", 5),
            new waterpokemon("Totodile", 5),
            new waterpokemon("Mudkip", 5),
            new waterpokemon("Piplup", 5)
        );
    }

    public static List<pokemon> getElectricPokemon(){
        return Arrays.asList(
            new electricpokemon("Pikachu", 5),
            new electricpokemon("Magnemite", 5),
            new electricpokemon("Voltorb", 5),
            new electricpokemon("Electabuzz", 5),
            new electricpokemon("Mareep", 5),
            new electricpokemon("Shinx", 5),
            new electricpokemon("Joltik", 5)
        );
    }

    public static List<pokemon> getGrassPokemon(){
        return Arrays.asList(
            new grasspokemon("Bullbasaur", 5),
            new grasspokemon("Oddish", 5),
            new grasspokemon("Bellsprout", 5),
            new grasspokemon("Chikorita", 5),
            new grasspokemon("Treecko", 5),
            new grasspokemon("Turtwig", 5),
            new grasspokemon("Snivy", 5)
        );
    }

    public static List<pokemon> getGhostPokemon(){
        return Arrays.asList(
            new ghostpokemon("Gengar", 5),
            new ghostpokemon("Gastly", 5),
            new ghostpokemon("Haunter", 5),
            new ghostpokemon("Misdreavus", 5),
            new ghostpokemon("Sableye", 5),
            new ghostpokemon("Shuppet", 5),
            new ghostpokemon("Duskull", 5)
        );
    }

    public static List<pokemon> getPoisonPokemon(){
        return Arrays.asList(
            new poisonpokemon("Golbat", 5),
            new poisonpokemon("Ekans", 5),
            new poisonpokemon("Koffing", 5),
            new poisonpokemon("Grimer", 5),
            new poisonpokemon("Weezing", 5),
            new poisonpokemon("Nidoran♀", 5),
            new poisonpokemon("Nidoran♂", 5)
        );
    }

    public static List<pokemon> getPsychicPokemon(){
        return Arrays.asList(
            new psychicpokemon("Mew", 5),
            new psychicpokemon("Abra", 5),
            new psychicpokemon("Kadabra", 5),
            new psychicpokemon("Alakazam", 5),
            new psychicpokemon("Drowzee", 5),
            new psychicpokemon("Mr. Mime", 5),
            new psychicpokemon("Espeon", 5)
        );
    }

    public static List<pokemon> getRockPokemon(){
        return Arrays.asList(
            new rockpokemon("Nosepass", 5),
            new rockpokemon("Geodude", 5),
            new rockpokemon("Onix", 5),
            new rockpokemon("Sudowoodo", 5),
            new rockpokemon("Larvitar", 5),
            new rockpokemon("Kabuto", 5),
            new rockpokemon("Rockruff", 5)
        );
    }
}