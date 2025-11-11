package ArvoreFx;

import javax.swing.*;
import java.awt.*;


public class PainelArvore extends JPanel {
    private ArvoreBinaria arvore;

    public PainelArvore(ArvoreBinaria arvore) {
        this.arvore = arvore;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        desenhar(g, arvore.getRaiz(), getWidth() / 2, 30, getWidth() / 4);
    }

    private void desenhar(Graphics g, BinNo no, int x, int y, int deslocamento) {
        if (no != null) {
            g.setColor(Color.CYAN);
            g.fillOval(x - 15, y - 15, 30, 30);
            g.setColor(Color.BLACK);
            g.drawOval(x - 15, y - 15, 30, 30);
            g.drawString(String.valueOf(no.valor), x - 5, y + 5);

            if (no.esquerda != null) {
                g.drawLine(x, y, x - deslocamento, y + 50);
                desenhar(g, no.esquerda, x - deslocamento, y + 50, deslocamento / 2);
            }

            if (no.direita != null) {
                g.drawLine(x, y, x + deslocamento, y + 50);
                desenhar(g, no.direita, x + deslocamento, y + 50, deslocamento / 2);
            }
        }
    }
}