package tools;

import model.*;
import java.awt.*;

public class TacheToo extends Tool {
    private String nom;
    private int h;
    private int w;
    public TacheToo(int x, int y, Color c, String nom,int w, int h) {
        super(x, y, c);
        this.nom = nom;
        this.w=w;
        this.h=h;
    }

    public void paint(Graphics g) {
        // Dessiner le fond du rectangle
        g.setColor(this.getC());
        g.fillRect(this.getx(), this.gety(), w, h);

        // Dessiner la bordure noire
        g.setColor(Color.BLACK);
        g.drawRect(this.getx(), this.gety(), w, h);

        // Préparer le texte
        String txt = this.nom;
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(txt);
        int textHeight = fm.getAscent();

        // Calculer les coordonnées pour centrer le texte
        int textX = this.getx() + (w - textWidth) / 2;
        int textY = this.gety() + (h + textHeight) / 2 - 4;

        // Dessiner le texte
        g.drawString(txt, textX, textY);
    }
}
