package ui;

import control.*;
import tools.*;
import model.*;
import javax.swing.JFrame;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.FontMetrics;

public class Frame extends JFrame {

    private Gestion gf;
    private boolean Clique = false;

    public Frame(int w, int h, Gestion gf){
        super("Createur de Graphe");
        this.gf = gf;
        this.setBackground(Color.WHITE);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(w,h);
        this.setResizable(false);
        this.setVisible(true);
        this.setFocusable(true);  // Assure que la fenêtre peut recevoir le focus

        // Demander immédiatement le focus à la fenêtre lors de son affichage
    }

}
