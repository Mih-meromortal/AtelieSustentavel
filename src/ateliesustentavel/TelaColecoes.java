package ateliesustentavel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TelaColecoes extends JFrame {

    private JTextField txtNomePeca, txtDataInicio, txtBusca;
    private JComboBox<String> cbFaseProducao;
    private JButton btnNaoIniciado, btnIniciado, btnRegistrar, btnAvancar;
    private JTable tabelaStatus;
    private DefaultTableModel modeloTabela;

    public TelaColecoes() {
        setTitle("Acompanhamento de Produção - Ateliê Sustentável");
        setSize(880, 700); 
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        Font fontePadrao = new Font("SansSerif", Font.PLAIN, 14);
        Font fonteTitulo = new Font("SansSerif", Font.BOLD, 18);

        JPanel painelPrincipal = new JPanel(new BorderLayout(15, 15));
        painelPrincipal.setBorder(new EmptyBorder(20, 40, 20, 40));
        setContentPane(painelPrincipal);

        // --- BLOCO SUPERIOR (Formulário) ---
        JPanel painelSuperiorAgrupado = new JPanel(new BorderLayout());
        JPanel painelFormulario = new JPanel(new GridLayout(3, 2, 10, 20));
        
        TitledBorder bordaTitulo = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(150, 150, 150), 1), 
                "Acompanhamento de Produção / Coleções"
        );
        bordaTitulo.setTitleFont(fonteTitulo);
        painelFormulario.setBorder(BorderFactory.createCompoundBorder(
                bordaTitulo, 
                new EmptyBorder(10, 15, 10, 15)
        ));

        painelFormulario.add(new JLabel("Nome da Peça:"));
        txtNomePeca = new JTextField();
        txtNomePeca.setFont(fontePadrao);
        painelFormulario.add(txtNomePeca);

        painelFormulario.add(new JLabel("Data de Início:"));
        
        // SOLUÇÃO DA DATA: Campo limpo com a data de hoje sugerida
        String dataHoje = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
        txtDataInicio = new JTextField(dataHoje);
        txtDataInicio.setFont(fontePadrao);
        // Limpa o campo ao clicar se for o padrão "DD/MM/AAAA"
        txtDataInicio.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (txtDataInicio.getText().equals("DD/MM/AAAA")) txtDataInicio.setText("");
            }
        });
        painelFormulario.add(txtDataInicio);

        painelFormulario.add(new JLabel("Fase de Produção:"));
        String[] fases = {
            "Selecione a Etapa...", 
            "Não Iniciado",
            "Iniciado",
            "Desenho", 
            "Definir Matéria Prima",
            "Modelagem", 
            "Corte", 
            "Costura", 
            "Acabamento", 
            "Finalizado"
        };
        cbFaseProducao = new JComboBox<>(fases);
        cbFaseProducao.setFont(fontePadrao);
        cbFaseProducao.setBackground(Color.WHITE);
        painelFormulario.add(cbFaseProducao);

        painelSuperiorAgrupado.add(painelFormulario, BorderLayout.CENTER);

        // --- PAINEL DE BOTÕES ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10)); 
        painelBotoes.setBorder(new EmptyBorder(20, 0, 10, 0));

        btnNaoIniciado = new JButton("Não Iniciado");
        btnNaoIniciado.setBackground(new Color(220, 53, 69)); // Vermelho
        btnNaoIniciado.setForeground(Color.WHITE); 

        btnIniciado = new JButton("Iniciado");
        btnIniciado.setBackground(new Color(255, 235, 120)); // Amarelo
        
        btnRegistrar = new JButton("Registrar Nova Peça");
        btnRegistrar.setBackground(new Color(90, 180, 90)); // Verde
        btnRegistrar.setForeground(Color.WHITE);

        btnAvancar = new JButton("Avançar Fase ⇨");
        btnAvancar.setBackground(new Color(70, 130, 180)); // Azul para o botão
        btnAvancar.setForeground(Color.WHITE);

        painelBotoes.add(btnNaoIniciado);
        painelBotoes.add(btnIniciado);
        painelBotoes.add(btnRegistrar);
        painelBotoes.add(btnAvancar);

        painelSuperiorAgrupado.add(painelBotoes, BorderLayout.SOUTH);
        painelPrincipal.add(painelSuperiorAgrupado, BorderLayout.NORTH);

        // --- PAINEL INFERIOR (Tabela) ---
        JPanel painelInferior = new JPanel(new BorderLayout(0, 10));
        painelInferior.setBorder(new EmptyBorder(15, 0, 0, 0));

        txtBusca = new JTextField();
        JPanel painelBusca = new JPanel(new BorderLayout(10, 0));
        painelBusca.add(new JLabel("🔍 Buscar:"), BorderLayout.WEST);
        painelBusca.add(txtBusca, BorderLayout.CENTER);
        painelInferior.add(painelBusca, BorderLayout.NORTH);

        modeloTabela = new DefaultTableModel(new String[]{"Peça", "Data Inicial", "Status Atual"}, 0);
        tabelaStatus = new JTable(modeloTabela);
        tabelaStatus.setRowHeight(35); 
        
        // --- RENDERIZADOR DE CORES (O Coração da Tela) ---
        tabelaStatus.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setHorizontalAlignment(SwingConstants.CENTER);
                String status = value.toString();

                if (!isSelected) {
                    // VERMELHO: Não Iniciado ou fases iniciais
                    if (status.equals("Não Iniciado") || status.equals("Desenho") || status.equals("Definir Matéria Prima")) {
                        c.setBackground(new Color(255, 100, 100));
                        c.setForeground(Color.WHITE);
                    } 
                    // AMARELO: Em execução
                    else if (status.equals("Iniciado") || status.equals("Costura") || status.equals("Acabamento")) {
                        c.setBackground(new Color(255, 235, 120));
                        c.setForeground(Color.BLACK);
                    } 
                    // AZUL: Criação/Modelagem/Corte
                    else if (status.equals("Modelagem") || status.equals("Corte")) {
                        c.setBackground(new Color(140, 190, 230));
                        c.setForeground(Color.BLACK);
                    } 
                    // VERDE: Finalizado
                    else if (status.equals("Finalizado")) {
                        c.setBackground(new Color(150, 210, 150));
                        c.setForeground(Color.BLACK);
                    } else {
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                }
                return c;
            }
        });

        JScrollPane scrollTabela = new JScrollPane(tabelaStatus);
        painelInferior.add(scrollTabela, BorderLayout.CENTER);
        painelPrincipal.add(painelInferior, BorderLayout.CENTER);

        // --- DADOS INICIAIS ---
        modeloTabela.addRow(new Object[]{"Vestido Longo Primavera", "01/05/2024", "Costura"}); 
        modeloTabela.addRow(new Object[]{"Saia Midi Linho", "15/05/2024", "Finalizado"});
        modeloTabela.addRow(new Object[]{"Camisa Básica", "10/05/2024", "Modelagem"});
        modeloTabela.addRow(new Object[]{"Casaco Inverno", "20/04/2024", "Definir Matéria Prima"}); 
        modeloTabela.addRow(new Object[]{"Calça Pantalona", "22/05/2024", "Iniciado"});
        modeloTabela.addRow(new Object[]{"T-shirt Algodão", "20/05/2024", "Desenho"}); 

        // --- LÓGICA DE BOTÕES ---
        btnRegistrar.addActionListener(e -> {
            String peca = txtNomePeca.getText();
            String data = txtDataInicio.getText();
            String fase = cbFaseProducao.getSelectedItem().toString();
            if(!peca.isEmpty() && cbFaseProducao.getSelectedIndex() != 0) {
                modeloTabela.insertRow(0, new Object[]{peca, data, fase});
                txtNomePeca.setText("");
                cbFaseProducao.setSelectedIndex(0);
            }
        });

        btnAvancar.addActionListener(e -> {
            int linha = tabelaStatus.getSelectedRow();
            if(linha >= 0) {
                String faseAtual = modeloTabela.getValueAt(linha, 2).toString();
                String proxima = faseAtual;
                switch(faseAtual) {
                    case "Não Iniciado": proxima = "Iniciado"; break;
                    case "Iniciado": proxima = "Desenho"; break;
                    case "Desenho": proxima = "Definir Matéria Prima"; break;
                    case "Definir Matéria Prima": proxima = "Modelagem"; break;
                    case "Modelagem": proxima = "Corte"; break;
                    case "Corte": proxima = "Costura"; break;
                    case "Costura": proxima = "Acabamento"; break;
                    case "Acabamento": proxima = "Finalizado"; break;
                }
                modeloTabela.setValueAt(proxima, linha, 2);
            }
        });
    }
}