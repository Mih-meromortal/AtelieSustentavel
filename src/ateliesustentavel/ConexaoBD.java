package ateliesustentavel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexaoBD {
    
    public Connection conectar() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Endereço do seu banco de dados
            String url = "jdbc:mysql://localhost:3306/sustentatex_db?useTimezone=true&serverTimezone=UTC";
            String usuario = "root";
            String senha = "12345"; // <--- SENHA ATUALIZADA AQUI
            
            conn = DriverManager.getConnection(url, usuario, senha);
            
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Driver não encontrado! Verifique as Libraries.");
        } catch (SQLException e) {
            // Se a senha estiver certa, esse erro não aparecerá mais!
            JOptionPane.showMessageDialog(null, "Erro de conexão: " + e.getMessage());
        }
        return conn;
    }
}