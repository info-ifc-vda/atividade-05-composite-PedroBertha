/**
 * Cliente — Usa apenas a interface Tarefa.
 * Não diferencia se está lidando com TarefaSimples ou TarefaComposta.
 *
 * Estrutura montada:
 *
 *  [Épico] Desenvolvimento do Sistema         <- TarefaComposta
 *    [Épico] Back-end                         <- TarefaComposta
 *      [Tarefa] Modelar banco de dados        <- TarefaSimples
 *      [Tarefa] Criar API REST                <- TarefaSimples
 *    [Épico] Front-end                        <- TarefaComposta
 *      [Tarefa] Criar tela de login           <- TarefaSimples
 *      [Épico] Dashboard                      <- TarefaComposta (recursivo!)
 *        [Tarefa] Componente de gráfico       <- TarefaSimples
 *        [Tarefa] Componente de tabela        <- TarefaSimples
 *    [Tarefa] Escrever documentação           <- TarefaSimples
 */
public class Main {

    public static void main(String[] args) {

        // --- Leafs (tarefas simples) ---
        TarefaSimples modelarBanco = new TarefaSimples(
                "Modelar banco de dados",
                "Definir entidades, atributos e relacionamentos",
                "30/04/2026");

        TarefaSimples criarApi = new TarefaSimples(
                "Criar API REST",
                "Implementar endpoints com Spring Boot",
                "07/05/2026");

        TarefaSimples telaLogin = new TarefaSimples(
                "Criar tela de login",
                "Formulário com validação de e-mail e senha",
                "05/05/2026");

        TarefaSimples componenteGrafico = new TarefaSimples(
                "Componente de gráfico",
                "Gráfico de barras com dados da API",
                "10/05/2026");

        TarefaSimples componenteTabela = new TarefaSimples(
                "Componente de tabela",
                "Tabela paginada com filtro",
                "10/05/2026");

        TarefaSimples documentacao = new TarefaSimples(
                "Escrever documentação",
                "README, Javadoc e diagrama de classes",
                "15/05/2026");

        // --- Composites (tarefas compostas) ---

        // Dashboard é uma composta dentro de outra composta (recursão)
        TarefaComposta dashboard = new TarefaComposta("Dashboard");
        dashboard.adicionar(componenteGrafico);
        dashboard.adicionar(componenteTabela);

        TarefaComposta frontend = new TarefaComposta("Front-end");
        frontend.adicionar(telaLogin);
        frontend.adicionar(dashboard);          // composta dentro de composta

        TarefaComposta backend = new TarefaComposta("Back-end");
        backend.adicionar(modelarBanco);
        backend.adicionar(criarApi);

        TarefaComposta projeto = new TarefaComposta("Desenvolvimento do Sistema");
        projeto.adicionar(backend);
        projeto.adicionar(frontend);
        projeto.adicionar(documentacao);        // simples direto no topo

        // --- Cliente trata tudo pela interface Tarefa ---
        System.out.println("=== Estrutura completa do projeto ===");
        exibirTarefa(projeto);                  // chama com a composta raiz

        System.out.println();

        System.out.println("=== Apenas o Back-end ===");
        exibirTarefa(backend);                  // chama com uma composta intermediária

        System.out.println();

        System.out.println("=== Apenas uma tarefa simples ===");
        exibirTarefa(documentacao);             // chama com um leaf — mesma assinatura!
    }

    /**
     * Método do cliente: recebe qualquer Tarefa (simples ou composta).
     * Não precisa verificar o tipo — o polimorfismo cuida de tudo.
     */
    static void exibirTarefa(Tarefa tarefa) {
        tarefa.exibir("");
    }
}
