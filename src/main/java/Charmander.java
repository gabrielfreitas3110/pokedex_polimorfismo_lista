public class Charmander extends Pokemon {

    public Charmander(String nome) {
        super(nome);
    }

    @Override
    public String atacar() {
        return "Sopro do Dragão. \uD83D\uDD25";
    }

    @Override
    public String defender() {
        return "Resistencia ao fogo.";
    }
}
