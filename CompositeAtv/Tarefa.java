/**
 * Component — Interface comum a todos os tipos de tarefa.
 * Tanto TarefaSimples quanto TarefaComposta implementam esta interface,
 * permitindo que o cliente trate os dois tipos de forma uniforme.
 */
public interface Tarefa {

    /** Exibe as informações da tarefa (recursivo para compostas). */
    void exibir(String indentacao);
}
