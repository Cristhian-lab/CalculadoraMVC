package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.plaf.basic.BasicButtonUI;

public class CalculaView extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color FUNDO = new Color(30, 31, 46);
    private static final Color FUNDO_CAMPO = new Color(42, 44, 63);
    private static final Color BORDA = new Color(124, 156, 255);
    private static final Color TEXTO = new Color(230, 232, 242);
    private static final Color COR_RESULTADO = new Color(110, 231, 183);

    private JTextField campoValor1;
    private JTextField campoValor2;
    private JButton botaoSomar;
    private JButton botaoMulti;
    private JButton botaoSub;
    private JButton botaoDiv;
    private JLabel labelResultado;

    public CalculaView() {
        setTitle("Calculadora MVC");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 2, 10, 10));
        getContentPane().setBackground(FUNDO);

        campoValor1 = criarCampo();
        campoValor2 = criarCampo();

        botaoSomar = criarBotao("+", new Color(47, 158, 108));
        botaoSub = criarBotao("-", new Color(208, 122, 32));
        botaoMulti = criarBotao("x", new Color(76, 108, 224));
        botaoDiv = criarBotao("/", new Color(156, 76, 216));

        labelResultado = new JLabel("Resultado: ");
        labelResultado.setFont(new Font("Segoe UI", Font.BOLD, 13));
        labelResultado.setForeground(COR_RESULTADO);

        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 5, 0));
        painelBotoes.setOpaque(false);
        painelBotoes.add(botaoSomar);
        painelBotoes.add(botaoSub);
        painelBotoes.add(botaoMulti);
        painelBotoes.add(botaoDiv);

        add(criarLabel("N\u00famero 1:"));
        add(campoValor1);
        add(criarLabel("N\u00famero 2:"));
        add(campoValor2);
        add(painelBotoes);
        add(labelResultado);
    }

    private JLabel criarLabel(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(TEXTO);
        return label;
    }

    private JTextField criarCampo() {
        JTextField campo = new JTextField();
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campo.setBackground(FUNDO_CAMPO);
        campo.setForeground(TEXTO);
        campo.setCaretColor(TEXTO);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDA, 1),
                BorderFactory.createEmptyBorder(0, 6, 0, 6)));
        return campo;
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setUI(new BasicButtonUI());
        botao.setFont(new Font("Segoe UI", Font.BOLD, 14));
        botao.setForeground(Color.WHITE);
        botao.setBackground(cor);
        botao.setFocusPainted(false);
        botao.setBorder(BorderFactory.createEmptyBorder());
        return botao;
    }

    public JTextField getCampoValor1() {
        return campoValor1;
    }

    public JTextField getCampoValor2() {
        return campoValor2;
    }

    public JButton getBotaoSomar() {
        return botaoSomar;
    }

    public JButton getBotaoMulti() {
        return botaoMulti;
    }

    public JButton getBotaoSub() {
        return botaoSub;
    }

    public JButton getBotaoDiv() {
        return botaoDiv;
    }

    public JLabel getLabelResultado() {
        return labelResultado;
    }
}
