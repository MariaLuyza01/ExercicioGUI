import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Exercicio2 {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Poupanca");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 230);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5); // espaçamento entre componentes
        c.fill = GridBagConstraints.HORIZONTAL;

        // Labels centralizados
        JLabel labelJuros = new JLabel("Juros ao mes %:", SwingConstants.CENTER);
        JLabel labelAnos = new JLabel("Num. de anos:", SwingConstants.CENTER);
        JLabel labelDeposito = new JLabel("Deposito mensal R$:", SwingConstants.CENTER);
        JLabel labelTotal = new JLabel("Total poupado R$:", SwingConstants.CENTER);

        JTextField campoJuros = new JTextField(8);
        JTextField campoAnos = new JTextField(8);
        JTextField campoDeposito = new JTextField(8);
        JTextField campoTotal = new JTextField(8);
        campoTotal.setEditable(false);

        JButton botao = new JButton("OK");

        // Linha 0 - Juros
        c.gridx = 0; c.gridy = 0;
        panel.add(labelJuros, c);
        c.gridx = 1;
        panel.add(campoJuros, c);

        // Linha 1 - Anos
        c.gridx = 0; c.gridy = 1;
        panel.add(labelAnos, c);
        c.gridx = 1;
        panel.add(campoAnos, c);

        // Linha 2 - Depósito
        c.gridx = 0; c.gridy = 2;
        panel.add(labelDeposito, c);
        c.gridx = 1;
        panel.add(campoDeposito, c);

        // Linha 3 - Total poupado
        c.gridx = 0; c.gridy = 3;
        panel.add(labelTotal, c);
        c.gridx = 1;
        panel.add(campoTotal, c);

        // Linha 4 - Botão ocupa duas colunas e centralizado
        c.gridx = 0; c.gridy = 4;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        panel.add(botao, c);

        // Ação do botão (mesmo cálculo simples)
        botao.addActionListener(e -> {
            try {
                double anos = Double.parseDouble(campoAnos.getText());
                double deposito = Double.parseDouble(campoDeposito.getText());
                double total = deposito * 12 * anos;
                campoTotal.setText(String.format("%.2f", total));
            } catch (Exception ex) {
                campoTotal.setText("Erro");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}
