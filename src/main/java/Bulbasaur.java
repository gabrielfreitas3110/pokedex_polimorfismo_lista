public class Bulbasaur extends Pokemon {

    public Bulbasaur(String nome) {
        super(nome);
    }

    @Override
    public String atacar() {
        return "Folha de Navalha. 🍃";
    }

    @Override
    public String defender() {
        return "Resistencia contra água.";
    }
}
