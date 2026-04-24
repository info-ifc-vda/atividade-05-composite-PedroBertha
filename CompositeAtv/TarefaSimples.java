/**
 * Leaf — Tarefa simples (objeto folha da árvore).
 * Não possui filhos. Representa uma unidade de trabalho atômica.
 */
public class TarefaSimples implements Tarefa {

    private String titulo;
    private String descricao;
    private String prazo;

    public TarefaSimples(String titulo, String descricao, String prazo) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.prazo = prazo;
    }

    /**
     * Exibe as informações da tarefa simples.
     * Não há recursão — é um nó folha.
     */
    @Override
    public void exibir(String indentacao) {
        System.out.println(indentacao + "[Tarefa] " + titulo);
        System.out.println(indentacao + "  Descrição : " + descricao);
        System.out.println(indentacao + "  Prazo     : " + prazo);
    }
}
