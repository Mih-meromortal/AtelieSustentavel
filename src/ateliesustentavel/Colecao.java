package ateliesustentavel;

/**
 * Gerenciamento de coleção para o Ateliê de Moda Sustentável.
 * Projeto Integrador - Assistente de Desenvolvimento de Sistemas.
 * * @author Mih Almeida
 * @version 1.0
 * @since Março 2026
 */
public class Colecao {
    private String nomePeca;
    private String faseProducao;
    private String dataInicio;

    public Colecao(String nomePeca, String faseProducao, String dataInicio) {
        this.nomePeca = nomePeca;
        this.faseProducao = faseProducao;
        this.dataInicio = dataInicio;
    }

    public void exibirColecao() {
        System.out.println("Produção: " + nomePeca + " | Fase: " + faseProducao);
    }
}
