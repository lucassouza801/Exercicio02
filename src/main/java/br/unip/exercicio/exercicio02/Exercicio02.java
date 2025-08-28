package br.unip.exercicio.exercicio02;

import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author Lucas Araújo de Souza - R016BI9
 */
public class Exercicio02 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 02");
        frame.setSize(500, 230);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JLabel label1 = new JLabel();
        label1.setText("Altura: ");
        label1.setBounds(50, 30, 50, 30);
        label1.setVisible(true);
        
        JTextField alturaTextField = new JTextField();
        alturaTextField.setEditable(true);
        alturaTextField.setBounds(100, 30, 300, 30);
        alturaTextField.setVisible(true);

        JLabel label2 = new JLabel();
        label2.setText("Massa: ");
        label2.setBounds(50, 80, 50, 30);
        label2.setVisible(true);
        
        JTextField massaTextField = new JTextField();
        massaTextField.setEditable(true);
        massaTextField.setBounds(100, 80, 300, 30);
        massaTextField.setVisible(true);
        
        JButton botaoCadastrar = new JButton();
        botaoCadastrar.setText("Calcular IMC");
        botaoCadastrar.setBounds(100, 130, 300, 30);
        botaoCadastrar.setVisible(true);
        botaoCadastrar.addActionListener(e -> {
            
            JFrame frame02 = new JFrame();
            frame02.setTitle("Resultado");
            frame02.setSize(300, 300);
            frame02.setLayout(null);
            
            double imc = (Double.parseDouble(massaTextField.getText().replace(",", ".")) / Math.pow(Double.parseDouble(alturaTextField.getText().replace(",", ".")), 2)); 
            String classificacaoImc;
            
            if(imc < 18.5) {
                classificacaoImc = "Baixo peso";
            }else if(imc >= 18.5 && imc <= 24.99) {
                classificacaoImc = "Normal";
            }else if(imc >= 25 && imc <= 29.99) {
                classificacaoImc = "Sobrepeso";
            }else {
                classificacaoImc = "Obesidade";
            }
        
            JLabel labelResultado = new JLabel();
            labelResultado.setBounds(0, 0, 200, 200);
            labelResultado.setText("<html>IMC: <b>" + String.format("%.2f", imc) + "</b><br>Faixa do IMC: <b>" + classificacaoImc + "</b></html>");
            labelResultado.setVisible(true);
            
            frame02.add(labelResultado);
            frame02.setVisible(true);
            
        });
        
        frame.add(label1);
        frame.add(alturaTextField);
        frame.add(label2);
        frame.add(massaTextField);
        frame.add(botaoCadastrar);
        frame.setVisible(true);
    }
}
