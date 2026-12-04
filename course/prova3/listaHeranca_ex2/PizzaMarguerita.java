public class PizzaMarguerita extends Pizza
{
    /**
     * Construtor para objetos da classe PizzaMarguerita
     */
    public PizzaMarguerita()
    {
        super("Marguerita");
        adicionarIngredientesMarguerita();
    }

    private void adicionarIngredientesMarguerita() {
        adicionarIngrediente(new Ingrediente("muçarela", 320));
        adicionarIngrediente(new Ingrediente("tomate", 80));
        adicionarIngrediente(new Ingrediente("manjericão", 60));
    }
}