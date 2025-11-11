package ArvoreFx;

import javax.swing.*;
import java.awt.*;

public class ArvoreVisual {
    public static void main(String[] args) {
        ArvoreBinaria arvore = new ArvoreBinaria();
        PainelArvore painel = new PainelArvore(arvore);

        JFrame frame = new JFrame("Árvore Binária");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout());

        JTextField campo = new JTextField(10);
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        JButton botaoInserir = criarBotao("Inserir", new Color(0x4CAF50));
        JButton botaoRemover = criarBotao("Remover", new Color(0xF44336));

        botaoInserir.addActionListener(e -> {
            try {
                int valor = Integer.parseInt(campo.getText());
                arvore.inserir(valor);
                campo.setText("");
                painel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Digite um número inteiro válido.");
            }
        });

        botaoRemover.addActionListener(e -> {
            try {
                int valor = Integer.parseInt(campo.getText());
                arvore.remover(valor);
                campo.setText("");
                painel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Digite um número inteiro válido.");
            }
        });

        JPanel topo = new JPanel();
        topo.setLayout(new BoxLayout(topo, BoxLayout.Y_AXIS));
        topo.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JPanel campoPainel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        campoPainel.add(campo);

        JPanel botoesPainel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        botoesPainel.add(botaoInserir);
        botoesPainel.add(botaoRemover);

        topo.add(campoPainel);
        topo.add(botoesPainel);

        frame.add(topo, BorderLayout.NORTH);
        frame.add(painel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private static JButton criarBotao(String texto, Color cor) {
        JButton botao = new JButton(texto);
        botao.setFocusPainted(false);
        botao.setFont(new Font("Segoe UI", Font.BOLD, 16));
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setPreferredSize(new Dimension(130, 40));
        botao.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }
}