import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Função {
    private JTextField txtNum1;
    private JTextField txtNum2;
    private JTextField txtResult;

    public Função(JTextField txtNum1, JTextField txtNum2, JTextField txtResult) {
        this.txtNum1 = txtNum1;
        this.txtNum2 = txtNum2;
        this.txtResult = txtResult;
    }

    public ActionListener acaoSair() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        };
    }

    public ActionListener acaoSomar() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular("+");
            }
        };
    }

    public ActionListener acaoSubtrair() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular("-");
            }
        };
    }

    public ActionListener acaoMultiplicar() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular("*");
            }
        };
    }

    public ActionListener acaoDividir() {
        return new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calcular("/");
            }
        };
    }

    private void calcular(String operador) {
        String text1 = txtNum1.getText().trim();
        String text2 = txtNum2.getText().trim();

        if (text1.isEmpty() || text2.isEmpty()) {
            txtResult.setText("Digite números válidos!");
            return;
        }

        try {
            double num1 = Double.parseDouble(text1);
            double num2 = Double.parseDouble(text2);
            double resultado = 0;

            switch (operador) {
                case "+": resultado = num1 + num2; break;
                case "-": resultado = num1 - num2; break;
                case "*": resultado = num1 * num2; break;
                case "/":
                    if (num2 == 0) {
                        txtResult.setText("Erro: Divisão por zero");
                        return;
                    }
                    resultado = num1 / num2;
                    break;
            }

            txtResult.setText(String.valueOf(resultado));
        } catch (NumberFormatException ex) {
            txtResult.setText("Erro: Valor inválido");
        }
    }
}   