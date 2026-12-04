import java.util.ArrayList;
import java.util.List;

public abstract class Pizza {
    private String nome;
    private List<Ingrediente> ingredientes;
    public Pizza(String nome) {
        this.nome = nome;
        ingredientes = new ArrayList<>();
    }

    protected void adicionarIngrediente(Ingrediente ingrediente) {
        ingredientes.add(ingrediente);
    }
    // outros métodos omitidos
}
