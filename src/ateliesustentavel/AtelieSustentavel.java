package ateliesustentavel;

public class AtelieSustentavel {

    public static void main(String[] args) {
        
        // Inicia a aplicação abrindo sempre o Menu Principal
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaPrincipal().setVisible(true);
            }
        });
        
    }
}