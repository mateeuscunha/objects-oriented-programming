import java.util.ArrayList;

/**
 * Escreva uma descrição da classe HistoricoUsuario aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class HistoricoUsuario
{
    private Usuario usuario;
    private ArrayList<Filme> filmesAssistidos;
    private ArrayList<Serie> seriesAssistidas;
    /*
     * Aqui poderia ser um ArrayList de Midia, mas como nao vimos o conceito
     * de polimorfismo, tratei como duas colecoes distintas
     */
    
    /**
     * Construtor para objetos da classe HistoricoUsuario
     */
    public HistoricoUsuario(Usuario usuario)
    {
        this.usuario = usuario;
        filmesAssistidos = new ArrayList<>();
        seriesAssistidas = new ArrayList<>();
    }
    
    public void adicionarFilmeAoHistorico(Filme filme) {
        filmesAssistidos.add(filme);
    }
    
    public void adicionarSerieAoHistorico(Serie serie) {
        seriesAssistidas.add(serie);
    }
    
    public int obterTempoTotal() {
        int somatorio = 0;
        for (Filme assistido : filmesAssistidos) {
            somatorio += assistido.obterDuracao();
        }
        
        for (Serie assistida : seriesAssistidas) {
            somatorio += assistida.obterDuracao();
        }
        
        return somatorio;
    }
}