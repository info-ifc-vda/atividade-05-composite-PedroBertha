import java.util.ArrayList;
import java.util.List;

/**
 * Composite — Tarefa composta (nó interno da árvore).
 * Contém uma lista de sub-tarefas que podem ser simples OU compostas.
 * Delega a operação exibir() para cada filho de forma recursiva.
 */
public class TarefaComposta implements Tarefa {

    private String titulo;
    private List<Tarefa> subtarefas = new ArrayList<>();

    public TarefaComposta(String titulo) {
        this.titulo = titulo;
    }

    /** Adiciona uma sub-tarefa (simples ou composta). */
    public void adicionar(Tarefa tarefa) {
        subtarefas.add(tarefa);
    }

    /** Remove uma sub-tarefa da lista. */
    public void remover(Tarefa tarefa) {
        subtarefas.remove(tarefa);
    }

    /**
     * Percorre todos os filhos chamando exibir() em cada um.
     * A recursão acontece automaticamente quando um filho é também uma TarefaComposta.
     * O cliente não precisa saber o tipo concreto de cada filho — usa apenas a interface Tarefa.
     */
    @Override
    public void exibir(String indentacao) {
        System.out.println(indentacao + "[Épico] " + titulo);
        for (Tarefa t : subtarefas) {
            t.exibir(indentacao + "  ");   // aumenta a indentação a cada nível
        }
    }
}
