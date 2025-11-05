package model;

import java.awt.*;

public class Arc extends Displayable{
    private Tache origine;
    private Tache destination;

    public Arc(Tache o,Tache d) {   
        super(0,0, Color.LIGHT_GRAY);
        origine=o;
        destination=d;
    }   
    public void paint(Graphics g) {
        int no = origine.getD();

        // Coordonnées d'origine et de destination
        int x1 = origine.getx();
        int y1 = origine.gety();
        int x2 = destination.getx();
        int y2 = destination.gety();

        // Calculer la direction de la flèche
        double dx = x2 - x1;
        double dy = y2 - y1;
        double length = Math.sqrt(dx * dx + dy * dy);

        // Normaliser le vecteur de direction
        double unitDx = dx / length;
        double unitDy = dy / length;

        // Ajuster les points de la flèche pour qu'elle ne touche pas les cercles
        int rayon1 = origine.getRadius();
        int rayon2 = destination.getRadius();

        // Calculer les nouveaux points de départ et d'arrivée de la flèche
        int newX1 = (int) (x1 + unitDx * rayon1);
        int newY1 = (int) (y1 + unitDy * rayon1);
        int newX2 = (int) (x2 - unitDx * rayon2);
        int newY2 = (int) (y2 - unitDy * rayon2);

        // Épaisseur de la ligne
        Graphics2D g2d = (Graphics2D) g;
        Stroke oldStroke = g2d.getStroke();
        g2d.setStroke(new BasicStroke(3)); // Épaisseur de 3 pixels

        // Dessiner la ligne principale
        g.setColor(Color.RED);
        g.drawLine(newX1, newY1, newX2, newY2);

        // Dessiner la tête de la flèche
        int arrowSize = 15; // Taille de la pointe de flèche
        double angle = Math.atan2(newY2 - newY1, newX2 - newX1);

        // Créer les points de la pointe de flèche
        int[] xPoints = new int[3];
        int[] yPoints = new int[3];

        xPoints[0] = newX2;
        yPoints[0] = newY2;

        xPoints[1] = (int) (newX2 - arrowSize * Math.cos(angle - Math.PI/6));
        yPoints[1] = (int) (newY2 - arrowSize * Math.sin(angle - Math.PI/6));

        xPoints[2] = (int) (newX2 - arrowSize * Math.cos(angle + Math.PI/6));
        yPoints[2] = (int) (newY2 - arrowSize * Math.sin(angle + Math.PI/6));

        // Dessiner la pointe de flèche remplie
        g.fillPolygon(xPoints, yPoints, 3);

        // Restaurer l'épaisseur originale
        g2d.setStroke(oldStroke);

        // Calculer le point médian de la ligne
        int midX = (newX1 + newX2) / 2;
        int midY = (newY1 + newY2) / 2;

        // Décalage pour le texte (perpendiculaire à la ligne)
        int offsetX = (int)(-unitDy * 20); // Perpendiculaire à la direction
        int offsetY = (int)(unitDx * 20);

        // Dessiner un fond blanc pour le texte pour une meilleure lisibilité
        g.setColor(Color.WHITE);
        String noStr = String.valueOf(no);
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(noStr);
        int textHeight = fm.getHeight();
        g.fillRect(midX + offsetX - 2 - textWidth/2, midY + offsetY - textHeight + 2, textWidth + 4, textHeight);

        // Dessiner le numéro
        g.setColor(Color.BLACK);
        g.drawString(noStr, midX + offsetX - textWidth/2, midY + offsetY);
    }

    public boolean equals(Object o){
        if (o instanceof Arc) {
            return (((Arc) o).origine==this.origine && ((Arc) o).destination==this.destination);
        }
        else {
            return false;
        }
    }

    public Tache getOrigine(){return origine;}
    public Tache getDestination(){return destination;}
}
