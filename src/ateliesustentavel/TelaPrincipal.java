package ateliesustentavel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Sustentatex - Sistema de Gestão");
        setSize(600, 450); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null);

        // Fontes grandes titulo e botao
        Font fonteTitulo = new Font("SansSerif", Font.BOLD, 24); 
        Font fonteBotoes = new Font("SansSerif", Font.BOLD, 18); // Aumentei a fonte para compensar os emojis

        JPanel painelPrincipal = new JPanel(new BorderLayout(20, 20));
        painelPrincipal.setBorder(new EmptyBorder(30, 40, 30, 40));
        setContentPane(painelPrincipal);

        // ==========================================
        // 1. CABEÇALHO 
        // ==========================================
        JLabel lblTitulo = new JLabel("Bem vindo ao Sustentatex", SwingConstants.CENTER);
        lblTitulo.setFont(fonteTitulo);
        painelPrincipal.add(lblTitulo, BorderLayout.NORTH);

        // ==========================================
        // 2. PAINEL DE BOTÕES 
        // ==========================================
        JPanel painelBotoes = new JPanel(new GridLayout(3, 1, 15, 20));

        JButton btnFornecedores = new JButton("Gestão de Fornecedores");
        btnFornecedores.setFont(fonteBotoes);
        btnFornecedores.setBackground(new Color(70, 130, 180)); 
        btnFornecedores.setForeground(Color.WHITE);
        btnFornecedores.setFocusPainted(false); 

        JButton btnMateriais = new JButton("Estoque de Materiais");
        btnMateriais.setFont(fonteBotoes);
        btnMateriais.setBackground(new Color(40, 167, 69)); 
        btnMateriais.setForeground(Color.WHITE);
        btnMateriais.setFocusPainted(false);

        JButton btnColecoes = new JButton("Acompanhamento de Produção");
        btnColecoes.setFont(fonteBotoes);
        btnColecoes.setBackground(new Color(180, 70, 100)); 
        btnColecoes.setForeground(Color.WHITE);
        btnColecoes.setFocusPainted(false);

        painelBotoes.add(btnFornecedores);
        painelBotoes.add(btnMateriais);
        painelBotoes.add(btnColecoes);

        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);

        // ==========================================
        // 3. RODAPÉ 
        // ==========================================
        JLabel lblRodape = new JLabel("Sistema desenvolvido para controle de Ateliê Sustentável", SwingConstants.CENTER);
        lblRodape.setFont(new Font("SansSerif", Font.ITALIC, 12));
        lblRodape.setForeground(Color.GRAY);
        painelPrincipal.add(lblRodape, BorderLayout.SOUTH);

        // ==========================================
        // 4. LÓGICA DE NAVEGAÇÃO
        // ==========================================
        btnFornecedores.addActionListener(e -> new TelaFornecedores().setVisible(true));
        btnMateriais.addActionListener(e -> new TelaMateriais().setVisible(true));
        btnColecoes.addActionListener(e -> new TelaColecoes().setVisible(true));
    }
}