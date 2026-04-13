import javax.swing.*;

public class Ativ_04 extends JFrame {
    private static final long serialVersionUID = 323930209348467355L;

    JLabel lblNum1, lblNum2, lblResult;
    JTextField txtNum1, txtNum2, txtResult;
    JButton btnMais, btnMenos, btnVezes, btnDividir, btnSair;

    public Ativ_04() {
        setTitle("Calculadora");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        lblNum1 = new JLabel("Número 1: ");
        lblNum1.setBounds(20, 50, 250, 25);
        add(lblNum1);

        txtNum1 = new JTextField();
        txtNum1.setBounds(100, 50, 250, 25);
        add(txtNum1);

        lblNum2 = new JLabel("Número 2: ");
        lblNum2.setBounds(20, 100, 250, 25);
        add(lblNum2);

        txtNum2 = new JTextField();
        txtNum2.setBounds(100, 100, 250, 25);
        add(txtNum2);

        txtResult = new JTextField();
        txtResult.setBounds(100, 200, 250, 25);
        txtResult.setEditable(false);
        add(txtResult);

        btnMais = new JButton("+");
        btnMais.setBounds(100, 150, 50, 25);
        add(btnMais);

        btnMenos = new JButton("-");
        btnMenos.setBounds(165, 150, 50, 25);
        add(btnMenos);

        btnVezes = new JButton("*");
        btnVezes.setBounds(235, 150, 50, 25);
        add(btnVezes);

        btnDividir = new JButton("/");
        btnDividir.setBounds(300, 150, 50, 25);
        add(btnDividir);

        btnSair = new JButton("Sair");
        btnSair.setBounds(350, 300, 100, 25);
        add(btnSair);

        Função funcao = new Função(txtNum1, txtNum2, txtResult);

        btnMais.addActionListener(funcao.acaoSomar());
        btnMenos.addActionListener(funcao.acaoSubtrair());
        btnVezes.addActionListener(funcao.acaoMultiplicar());
        btnDividir.addActionListener(funcao.acaoDividir());
        btnSair.addActionListener(funcao.acaoSair());
    }

    public static void main(String[] args) {
        Ativ_04 tela = new Ativ_04();
        tela.setVisible(true);
    }
}   
