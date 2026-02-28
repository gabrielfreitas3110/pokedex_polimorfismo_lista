import java.util.ArrayList;
import java.util.List;

public class MainPokedex {
    public static void main(String[] args) {
        List<Pokemon> pokedex = new ArrayList<>(1);

        Pikachu pikachu = new Pikachu("chu");
        pokedex.add(pikachu);
        pokedex.add(new Charmander("char"));
        pokedex.add(new Bulbasaur("bulba"));


        for(Pokemon pokemon : pokedex) {
            System.out.println("Pokemon: " + pokemon.getNome());
            System.out.println("Ataque com: " + pokemon.atacar());
            System.out.println("Defenda com: " + pokemon.defender());
            System.out.println("------------------------------------");
        }

    }
}
