package ui;

import control.*;
import tools.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class PanelToo extends JPanel {

    private Gestion gf;
    private ArrayList<Displayable> Disp;

    public PanelToo(Gestion gf){
        this.gf = gf;
        Disp = new ArrayList<>();
        this.setFocusable(true);  // Ajouté ici
       // this.requestFocusInWindow();  // Demander le focus immédiatement lors de l'initialisation

        Disp.add(new TacheToo(150, 50, new Color(145, 170, 179),"Taches",50,50));
        Disp.add(new TacheToo(200, 50, new Color(145, 170, 179),"Arcs",50,50));
        Disp.add(new TacheToo(250, 50, new Color(145, 170, 179),"Supression Tache",200,50));
        Disp.add(new TacheToo(450, 50, new Color(145, 170, 179),"Supression Arc",200,50));
        Disp.add(new TacheToo(650, 50, new Color(145, 170, 179),"Modifier",100,50));
        Disp.add(new TacheToo(750, 50, new Color(145, 170, 179),"Deplacer",100,50));

        Disp.add(new TacheToo(850, 50, new Color(145, 200, 145),"Sauvegarder",100,50));
        Disp.add(new TacheToo(950, 50, new Color(200, 145, 145),"Charger",100,50));
        Disp.add(new TacheToo(475, 0, new Color(145, 170, 179),"Chemin Critique",200,50));

        this.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
               requestFocusInWindow(); // pour que le panneau garde le focus


                    System.out.println("Focus TOO");  // Ajoute cette ligne pour vérifier le changement de mode

                    int x = e.getX();
                    int y = e.getY();
                    if (150 < x && x < 200 && 50 < y && y < 100) {
                        gf.setMod(1);  // Si on clique dans le rectangle, le mode passe à 1
                        System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                    }
                    if (200 < x && x < 250 && 50 < y && y < 100) {
                        gf.setMod(2);  // Si on clique dans le rectangle, le mode passe à 1
                        System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                    }
                    if (250 < x && x < 450 && 50 < y && y < 100) {
                        gf.setMod(3);  // Si on clique dans le rectangle, le mode passe à 1
                        System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                    }
                    if (450 < x && x < 650 && 50 < y && y < 100) {
                        gf.setMod(4);  // Si on clique dans le rectangle, le mode passe à 1
                        System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                    }
                    if (650 < x && x < 750 && 50 < y && y < 100) {
                        gf.setMod(5);  // Si on clique dans le rectangle, le mode passe à 1
                        System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                    }
                    if (750 < x && x < 850 && 50 < y && y < 100) {
                        gf.setMod(6);  // Si on clique dans le rectangle, le mode passe à 1
                        System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                    }
                if (850 < x && x < 950 && 50 < y && y < 100) {
                    System.out.println("Sauvegarde du graphe");
                    gf.save();
                }
                if (950 < x && x < 1050 && 50 < y && y < 100) {
                    System.out.println("Chargement du graphe");
                    gf.load();
                }
                if (475 < x && x < 675 && 0 < y && y < 50) {
                    gf.trace();  // Si on clique dans le rectangle, le mode passe à 1
                    System.out.println("Mode changé en : " + gf.getMod());  // Ajoute cette ligne pour vérifier le changement de mode
                }






            }
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g); // NE PAS oublier !
        for (Displayable d : Disp) {
            d.paint(g);
        }
    }
}
