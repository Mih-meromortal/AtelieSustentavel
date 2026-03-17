package ateliesustentavel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class TelaMateriais extends JFrame {

    // --- BLOCO 1: ATRIBUTOS E COMPONENTES ---
    private JComboBox<String> cbNomeMaterial, cbComposicao, cbFornecedor;
    private JTextField txtMetragem, txtData;
    private JButton btnAdicionar, btnRemover, btnNovoFornecedor, btnAtualizarLista;
    private JTable tabelaMateriais;
    private DefaultTableModel modeloTabela;

    // Conversores de Data (Brasil <-> Banco)
    private final SimpleDateFormat dfBr = new SimpleDateFormat("dd/MM/yyyy");
    private final SimpleDateFormat dfSql = new SimpleDateFormat("yyyy-MM-dd");

    public TelaMateriais() {
        // --- BLOCO 2: CONFIGURAÇÃO DA JANELA ---
        setTitle("Estoque de Materiais - Ateliê Sustentável");
        setSize(1000, 800); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel(new BorderLayout(15, 20));
        painelPrincipal.setBorder(new EmptyBorder(25, 40, 25, 40));
        setContentPane(painelPrincipal);

        // --- BLOCO 3: FORMULÁRIO (NORTE) ---
        JPanel painelNorte = new JPanel();
        painelNorte.setLayout(new BoxLayout(painelNorte, BoxLayout.Y_AXIS));

        JPanel painelForm = new JPanel(new GridLayout(6, 2, 10, 15));
        TitledBorder borda = BorderFactory.createTitledBorder("Entrada de Materiais");
        borda.setTitleFont(new Font("SansSerif", Font.BOLD, 16));
        painelForm.setBorder(BorderFactory.createCompoundBorder(borda, new EmptyBorder(15, 15, 15, 15)));

        // Campos do Formulário
        painelForm.add(new JLabel("Nome do Material:"));
        cbNomeMaterial = new JComboBox<>(new String[]{"", "Algodão Cru", "Linho Misto"});
        cbNomeMaterial.setEditable(true);
        painelForm.add(cbNomeMaterial);

        painelForm.add(new JLabel("Composição:"));
        cbComposicao = new JComboBox<>(new String[]{"", "100% Algodão", "50% Linho"});
        cbComposicao.setEditable(true);
        painelForm.add(cbComposicao);

        painelForm.add(new JLabel("Metragem/Qtd:"));
        txtMetragem = new JTextField();
        painelForm.add(txtMetragem);

        painelForm.add(new JLabel("Data Registro (DD/MM/YYYY):"));
        txtData = new JTextField(dfBr.format(new java.util.Date()));
        painelForm.add(txtData);

        painelForm.add(new JLabel("Fornecedor:"));
        JPanel painelForn = new JPanel(new BorderLayout(5, 0));
        cbFornecedor = new JComboBox<>();
        btnNovoFornecedor = new JButton("+");
        btnAtualizarLista = new JButton("🔄");
        JPanel pAux = new JPanel(new FlowLayout(FlowLayout.RIGHT, 2, 0));
        pAux.add(btnNovoFornecedor); pAux.add(btnAtualizarLista);
        painelForn.add(cbFornecedor, BorderLayout.CENTER);
        painelForn.add(pAux, BorderLayout.EAST);
        painelForm.add(painelForn);

        // Painel de Botões de Ação
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 15));
        btnAdicionar = new JButton("Adicionar ao Estoque");
        btnAdicionar.setBackground(new Color(40, 167, 69)); btnAdicionar.setForeground(Color.WHITE);
        btnRemover = new JButton("Remover Selecionado");
        btnRemover.setBackground(new Color(220, 53, 69)); btnRemover.setForeground(Color.WHITE);
        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnRemover);

        painelNorte.add(painelForm);
        painelNorte.add(painelBotoes);
        painelPrincipal.add(painelNorte, BorderLayout.NORTH);

        // --- BLOCO 4: TABELA CENTRALIZADA (CENTRO) ---
        String[] colunas = {"Material", "Composição", "Qtd", "Fornecedor", "Data"};
        modeloTabela = new DefaultTableModel(colunas, 0);
        tabelaMateriais = new JTable(modeloTabela);
        tabelaMateriais.setRowHeight(28);

        DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
        centro.setHorizontalAlignment(JLabel.CENTER);
        for(int i=0; i<tabelaMateriais.getColumnCount(); i++) {
            tabelaMateriais.getColumnModel().getColumn(i).setCellRenderer(centro);
        }

        painelPrincipal.add(new JScrollPane(tabelaMateriais), BorderLayout.CENTER);

        // --- BLOCO 5: CONFIGURAÇÃO DE EVENTOS ---
        btnNovoFornecedor.addActionListener(e -> new TelaFornecedores().setVisible(true));
        btnAtualizarLista.addActionListener(e -> carregarComboFornecedores());
        btnAdicionar.addActionListener(e -> salvarNoBanco());
        btnRemover.addActionListener(e -> removerDoBanco());

        // Carga inicial de dados
        carregarComboFornecedores();
        carregarMateriais();
    }

    // --- BLOCO 6: FUNÇÕES DE BANCO DE DADOS E LÓGICA ---

    private void salvarNoBanco() {
        try {
            String mat = cbNomeMaterial.getSelectedItem().toString();
            String comp = cbComposicao.getSelectedItem().toString();
            String qtd = txtMetragem.getText();
            String forn = cbFornecedor.getSelectedItem().toString();
            String dataStr = txtData.getText();

            if (mat.isEmpty() || qtd.isEmpty() || cbFornecedor.getSelectedIndex() <= 0) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos corretamente!");
                return;
            }

            // Conversão de Data BR -> SQL
            java.util.Date dataUtil = dfBr.parse(dataStr);
            java.sql.Date dataSql = new java.sql.Date(dataUtil.getTime());

            ConexaoBD conBD = new ConexaoBD();
            try (Connection conn = conBD.conectar()) {
                String sql = "INSERT INTO materiais (nome, composicao, quantidade, fornecedor, data_registro) VALUES (?,?,?,?,?)";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, mat);
                stmt.setString(2, comp);
                stmt.setString(3, qtd);
                stmt.setString(4, forn);
                stmt.setDate(5, dataSql);
                stmt.executeUpdate();

                // Adiciona ao histórico da lista para facilitar próximos cadastros
                adicionarAoHistorico(cbNomeMaterial, mat);
                adicionarAoHistorico(cbComposicao, comp);

                JOptionPane.showMessageDialog(this, "Sucesso! Material registrado.");
                limparCampos();
                carregarMateriais();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro: Verifique se a data está como DD/MM/YYYY");
        }
    }

    private void carregarMateriais() {
        modeloTabela.setRowCount(0);
        ConexaoBD conBD = new ConexaoBD();
        try (Connection conn = conBD.conectar()) {
            if (conn != null) {
                ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM materiais");
                while (rs.next()) {
                    // Tradução SQL -> BR
                    Date dSql = rs.getDate("data_registro");
                    String dExibicao = (dSql != null) ? dfBr.format(dSql) : "---";

                    modeloTabela.addRow(new Object[]{
                        rs.getString("nome"), rs.getString("composicao"), 
                        rs.getString("quantidade"), rs.getString("fornecedor"), dExibicao
                    });
                }
            }
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    private void carregarComboFornecedores() {
        cbFornecedor.removeAllItems();
        cbFornecedor.addItem("Selecione...");
        ConexaoBD conBD = new ConexaoBD();
        try (Connection conn = conBD.conectar()) {
            ResultSet rs = conn.createStatement().executeQuery("SELECT nome FROM fornecedores ORDER BY nome");
            while (rs.next()) cbFornecedor.addItem(rs.getString("nome"));
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }

    private void adicionarAoHistorico(JComboBox<String> combo, String item) {
        boolean existe = false;
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).toString().equalsIgnoreCase(item)) { existe = true; break; }
        }
        if (!existe) combo.addItem(item);
    }

    private void limparCampos() {
        cbNomeMaterial.setSelectedItem("");
        cbComposicao.setSelectedItem("");
        txtMetragem.setText("");
        txtData.setText(dfBr.format(new java.util.Date()));
        cbFornecedor.setSelectedIndex(0);
        cbNomeMaterial.requestFocus();
    }

    private void removerDoBanco() {
        int linha = tabelaMateriais.getSelectedRow();
        if (linha == -1) return;
        String nome = modeloTabela.getValueAt(linha, 0).toString();
        ConexaoBD conBD = new ConexaoBD();
        try (Connection conn = conBD.conectar()) {
            PreparedStatement stmt = conn.prepareStatement("DELETE FROM materiais WHERE nome = ?");
            stmt.setString(1, nome);
            stmt.executeUpdate();
            carregarMateriais();
        } catch (SQLException e) { System.out.println(e.getMessage()); }
    }
}