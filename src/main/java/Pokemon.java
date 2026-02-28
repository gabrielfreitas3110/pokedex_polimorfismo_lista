public abstract class Pokemon {

    private String nome;

    public Pokemon() {

    }

    public Pokemon(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public abstract String atacar();
    public abstract String defender();
}
