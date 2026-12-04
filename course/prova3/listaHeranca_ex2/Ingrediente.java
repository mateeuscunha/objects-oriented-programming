public class Ingrediente {
    private String nome;
    private int calorias;
    public Ingrediente(String nome, int calorias) {
        this.nome = nome;
        this.calorias = calorias;
    }

    public String getNome() {
        return nome;
    }

    public int getCalorias() {
        return calorias;
    }
}
