
package loginjoptionpane;

import javax.swing.JOptionPane;


public class LoginJOptionpane {
    public static void main(String[] args) {
        
        String nome;
        String senha;
        
        nome = JOptionPane.showInputDialog("Digite seu nome: ");
        senha = JOptionPane.showInputDialog("Digite a senha: ");
        
        if("admin".equals(nome) && "1313".equals(senha)){
            JOptionPane.showMessageDialog(null, "Login Bem Sucedido!");           
        }else{
            JOptionPane.showMessageDialog(null, "Não é possível realizar o login!");            
        }
   }

}
