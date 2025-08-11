import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Exercicio2 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Poupanca");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //criacao do painel
        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        GridBagConstraints c = new GridBagConstraints(); 


        c.insets = new Insets(5, 5, 5, 5);

        // Labels centralizados
        JLabel labelJuros = new JLabel("Juros ao mes %:");
        JLabel labelAnos = new JLabel("Num. de anos:");
        JLabel labelDeposito = new JLabel("Deposito mensal R$:");
        JLabel labelTotal = new JLabel("Total poupado R$:");

        JTextField campoJuros = new JTextField();
        JTextField campoAnos = new JTextField();
        JTextField campoDeposito = new JTextField();
        JTextField campoTotal = new JTextField();

        JButton botao = new JButton("OK");


        
        botao.addActionListener(e -> {  
            try {
                double juros = Double.parseDouble(campoJuros.getText())/100;
                double anos = Double.parseDouble(campoAnos.getText())*12; 
                double deposito = Double.parseDouble(campoDeposito.getText());         
                double total = (deposito + juros) * anos;
                campoTotal.setText(String.format("%.2f", total));
            } catch (Exception ex) { 
                campoTotal.setText("Erro");
            }
        });

        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.RIGHT,0, 0));
        painelBotao.add(botao);


        panel.add(labelJuros);
        panel.add(campoJuros);
        panel.add(labelAnos);
        panel.add(campoAnos);
        panel.add(labelDeposito);
        panel.add(campoDeposito);
        panel.add(labelTotal);
        panel.add(campoTotal);
        panel.add(painelBotao);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
