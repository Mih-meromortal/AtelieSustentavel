package ateliesustentavel;

/**
 * Representa um fornecedor no sistema, sincronizado com o Banco de Dados.
 * @author Mih Almeida
 */
public class Fornecedor {
    private int id; // Adicionado para bater com o ID do MySQL
    private String nome;
    private String cnpj;
    private String insumo;
    private String telefone;

    // Construtor completo
    public Fornecedor(int id, String nome, String cnpj, String insumo, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
        this.insumo = insumo;
        this.telefone = telefone;
    }

    // GETTERS (Essenciais para o banco de dados conseguir ler os dados)
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCnpj() { return cnpj; }
    public String getInsumo() { return insumo; }
    public String getTelefone() { return telefone; }

    public void exibirFornecedor() {
        System.out.println("ID: " + id + " | Fornecedor: " + nome + " | CNPJ: " + cnpj);
    }
}