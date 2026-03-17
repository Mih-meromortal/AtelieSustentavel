package ateliesustentavel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class TelaFornecedores extends JFrame {

    private JComboBox<String> cbNome, cbCnpj, cbInsumo, cbTelefone;
    private JButton btnSalvar, btnExcluir, btnLimpar;
    private JTable tabelaFornecedores;
    private DefaultTableModel modeloTabela;

    public TelaFornecedores() {
        setTitle("Gestão de Fornecedores - Ateliê Sustentável");
        setSize(900, 700); // Aumentei um pouco a janela para respirar
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel Principal com margens generosas
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 20));
        painelPrincipal.setBorder(new EmptyBorder(20, 30, 20, 30));
        setContentPane(painelPrincipal);

        // --- BLOCO SUPERIOR (Formulário + Botões) ---
        JPanel painelNorte = new JPanel();
        painelNorte.setLayout(new BoxLayout(painelNorte, BoxLayout.Y_AXIS));

        // 1. Formulário
        JPanel painelFormulario = new JPanel(new GridLayout(4, 2, 10, 15));
        TitledBorder borda = BorderFactory.createTitledBorder("Dados do Fornecedor");
        borda.setTitleFont(new Font("SansSerif", Font.BOLD, 16));
        painelFormulario.setBorder(BorderFactory.createCompoundBorder(borda, new EmptyBorder(10, 10, 10, 10)));

        // Adicionando campos
        painelFormulario.add(new JLabel("Nome da Empresa:"));
        cbNome = new JComboBox<>(new String[]{""}); cbNome.setEditable(true);
        painelFormulario.add(cbNome);

        painelFormulario.add(new JLabel("CNPJ:"));
        cbCnpj = new JComboBox<>(new String[]{""}); cbCnpj.setEditable(true);
        painelFormulario.add(cbCnpj);

        painelFormulario.add(new JLabel("Tipo de Insumo:"));
        cbInsumo = new JComboBox<>(new String[]{"Selecione...", "Tecidos Ecológicos", "Fios e Linhas", "Aviamentos"});
        painelFormulario.add(cbInsumo);

        painelFormulario.add(new JLabel("Telefone:"));
        cbTelefone = new JComboBox<>(new String[]{""}); cbTelefone.setEditable(true);
        painelFormulario.add(cbTelefone);

        // 2. Painel de Botões (Logo abaixo do formulário)
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        btnSalvar = new JButton("Salvar Novo");
        btnSalvar.setBackground(new Color(40, 167, 69)); btnSalvar.setForeground(Color.WHITE);
        
        btnExcluir = new JButton("Excluir");
        btnExcluir.setBackground(new Color(220, 53, 69)); btnExcluir.setForeground(Color.WHITE);
        
        btnLimpar = new JButton("Limpar");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        // Junta Form e Botões no bloco Norte
        painelNorte.add(painelFormulario);
        painelNorte.add(painelBotoes);
        
        painelPrincipal.add(painelNorte, BorderLayout.NORTH);

        // --- BLOCO CENTRAL (Tabela) ---
        modeloTabela = new DefaultTableModel(new String[]{"Empresa", "CNPJ", "Insumo", "Telefone"}, 0);
        tabelaFornecedores = new JTable(modeloTabela);
        tabelaFornecedores.setRowHeight(25);
        
        // JScrollPane para a tabela não "esmagar" ninguém
        JScrollPane scroll = new JScrollPane(tabelaFornecedores);
        painelPrincipal.add(scroll, BorderLayout.CENTER);

        // --- AÇÕES ---
        btnSalvar.addActionListener(e -> salvarNoBanco());
        btnExcluir.addActionListener(e -> excluirDoBanco());
        btnLimpar.addActionListener(e -> limparCampos());

        carregarFornecedores();
    }

    // Métodos de Banco de Dados (Mantendo a senha 12345 do ConexaoBD)
    private void carregarFornecedores() {
        modeloTabela.setRowCount(0);
        ConexaoBD conBD = new ConexaoBD();
        try (Connection conn = conBD.conectar()) {
            if (conn != null) {
                String sql = "SELECT * FROM fornecedores";
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                while (rs.next()) {
                    modeloTabela.addRow(new Object[]{
                        rs.getString("nome"), rs.getString("cnpj"), 
                        rs.getString("insumo"), rs.getString("telefone")
                    });
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erro: " + e.getMessage());
        }
    }

    private void salvarNoBanco() {
        String nome = cbNome.getSelectedItem().toString();
        if (nome.isEmpty()) return;

        ConexaoBD conBD = new ConexaoBD();
        try (Connection conn = conBD.conectar()) {
            String sql = "INSERT INTO fornecedores (nome, cnpj, insumo, telefone) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            stmt.setString(2, cbCnpj.getSelectedItem().toString());
            stmt.setString(3, cbInsumo.getSelectedItem().toString());
            stmt.setString(4, cbTelefone.getSelectedItem().toString());
            stmt.executeUpdate();
            carregarFornecedores();
            limparCampos();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void excluirDoBanco() {
        int linha = tabelaFornecedores.getSelectedRow();
        if (linha == -1) return;
        String nome = modeloTabela.getValueAt(linha, 0).toString();
        ConexaoBD conBD = new ConexaoBD();
        try (Connection conn = conBD.conectar()) {
            String sql = "DELETE FROM fornecedores WHERE nome = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nome);
            stmt.executeUpdate();
            carregarFornecedores();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        cbNome.setSelectedItem("");
        cbCnpj.setSelectedItem("");
        cbInsumo.setSelectedIndex(0);
        cbTelefone.setSelectedItem("");
    }
}