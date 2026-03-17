package ateliesustentavel;

public class Material {
    private int id;
    private String nome;
    private String composicao;
    private String quantidade;
    private String fornecedor;

    public Material(int id, String nome, String composicao, String quantidade, String fornecedor) {
        this.id = id;
        this.nome = nome;
        this.composicao = composicao;
        this.quantidade = quantidade;
        this.fornecedor = fornecedor;
    }

    // Getters para o Java conseguir ler os dados
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getComposicao() { return composicao; }
    public String getQuantidade() { return quantidade; }
    public String getFornecedor() { return fornecedor; }
}