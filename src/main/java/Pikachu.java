public class Pikachu extends Pokemon {

    public Pikachu(String nome) {
        super(nome);
    }

    @Override
    public String atacar() {
        return "Choque do trovão. ⚡\uFE0F";
    }

    @Override
    public String defender() {
        return "Cauda de aço.";
    }
}
