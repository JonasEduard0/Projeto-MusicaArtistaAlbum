package main;

import view.MenuPrincipalFrame;
import javax.swing.SwingUtilities;

public class ProjetoFinal {

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> { //isso aqui e pra chamar depois, pra vir a telaprincipal antes
            new MenuPrincipalFrame().setVisible(true);
        });
    }
    
}