import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculadoraSwing extends JFrame implements ActionListener {
    private JTextField campoTexto;
    private double primeiroNumero = 0;
    private String operador = "";

    public CalculadoraSwing() {
        setTitle("Calculadora");
        setSize(300, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        campoTexto = new JTextField();
        campoTexto.setEditable(false);
        campoTexto.setFont(new Font("Arial", Font.BOLD, 24));
        add(campoTexto, BorderLayout.NORTH);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] botoes = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 20));
            botao.addActionListener(this);
            painel.add(botao);
        }

        add(painel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if (comando.matches("[0-9]")) {
            campoTexto.setText(campoTexto.getText() + comando);
        } else if (comando.matches("[+\\-*/]")) {
            primeiroNumero = Double.parseDouble(campoTexto.getText());
            operador = comando;
            campoTexto.setText("");
        } else if (comando.equals("=")) {
            double segundoNumero = Double.parseDouble(campoTexto.getText());
            double resultado = 0;

            switch (operador) {
                case "+": resultado = primeiroNumero + segundoNumero; break;
                case "-": resultado = primeiroNumero - segundoNumero; break;
                case "*": resultado = primeiroNumero * segundoNumero; break;
                case "/":
                    if (segundoNumero == 0) {
                        campoTexto.setText("Erro: divisão por zero");
                        return;
                    } else {
                        resultado = primeiroNumero / segundoNumero;
                    }
                    break;
            }

            campoTexto.setText(String.valueOf(resultado));
        } else if (comando.equals("C")) {
            campoTexto.setText("");
            primeiroNumero = 0;
            operador = "";
        }
    }

    public static void main(String[] args) {
        new CalculadoraSwing();
    }
}
