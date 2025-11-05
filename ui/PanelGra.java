package ui;

import control.*;
import tools.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.io.*;

public class PanelGra extends JPanel {
    // Attributs
    private Gestion gf;
    private ArrayList<Displayable> Disp;
    private boolean premierClicMod2;
    private Tache tacheOrigine;
    private boolean oset;
    private boolean fset;
    private boolean mclick;

    /**
     * Constructeur du panneau graphique
     */
    public PanelGra(Gestion gf) {
        this.gf = gf;
        this.Disp = new ArrayList<>();
        this.premierClicMod2 = true;
        this.tacheOrigine = null;
        this.oset = false;
        this.fset = true;
        this.mclick = false;

        initialiserPanneau();
    }

    /**
     * Initialise le panneau et ses listeners
     */
    private void initialiserPanneau() {
        this.setFocusable(true);
        this.addMouseListener(new GestionnaireClicSouris());
        init();
    }

    /**
     * Récupère la liste des éléments affichables
     */
    public ArrayList<Displayable> getDisplayables() {
        return Disp;
    }

    /**
     * Dessine tous les éléments du panneau
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Displayable d : Disp) {
            d.paint(g);
        }
    }

    /**
     * Sauvegarde le graphe dans un fichier
     */
    public void save() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Sauvegarder le graphe");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers graphe (.graph)", "graph"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            // Ajouter l'extension .graph si elle n'est pas présente
            if (!fileToSave.getAbsolutePath().endsWith(".graph")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".graph");
            }

            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileToSave))) {
                out.writeObject(Disp);
                JOptionPane.showMessageDialog(this, "Graphe sauvegardé avec succès !",
                        "Sauvegarde réussie", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de la sauvegarde : " + ex.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    /**
     * Charge un graphe depuis un fichier
     */
    public void load() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Charger un graphe");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers graphe (.graph)", "graph"));

        int userSelection = fileChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToLoad = fileChooser.getSelectedFile();

            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileToLoad))) {
                // Charger la liste et faire un cast sécurisé
                Disp = (ArrayList<Displayable>) in.readObject();

                JOptionPane.showMessageDialog(this, "Graphe chargé avec succès !",
                        "Chargement réussi", JOptionPane.INFORMATION_MESSAGE);
                repaint();
            } catch (IOException | ClassNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors du chargement : " + ex.getMessage(),
                        "Erreur", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    /**
     * Classe interne pour gérer les événements de souris
     */
    private class GestionnaireClicSouris extends MouseAdapter {
        @Override
        public void mouseClicked(MouseEvent e) {
            requestFocusInWindow();
            System.out.println("Focus Gra");

            int x = e.getX();
            int y = e.getY();

            int mode = gf.getMod();

            if (mode == 1) {
                traiterModeTache(x, y);
            } else if (mode == 2) {
                traiterModeArc(x, y);
            } else if (mode == 3) {
                traiterModeSuppressionTache(x, y);
            } else if (mode == 4) {
                traiterModeSuppressionArc(x, y);
            } else if (mode == 5) {
                traiterModeModification(x, y);
            } else if (mode == 6) {
                traiterModeDeplacement(x, y);
            }

            repaint();
        }
    }

    /**
     * Traite le mode de création de tâche
     */
    private void traiterModeTache(int x, int y) {
        String txt = JOptionPane.showInputDialog("Entrez un nom :");
        String input = JOptionPane.showInputDialog("Entrez une durée :");
        int d = 0;
        try {
            d = Integer.parseInt(input);
        } catch (NumberFormatException er) {
            JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre entier valide",
                    "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
        }
        Disp.add(new TacheINT(x, y, new Color(80, 80, 179), txt, d));
    }

    /**
     * Traite le mode de création d'arc entre tâches
     */
    private void traiterModeArc(int x, int y) {
        if (premierClicMod2) {
            // Premier clic: rechercher la tâche d'origine
            tacheOrigine = null; // Reset pour être sûr
            for (Displayable disp : Disp) {
                if (disp instanceof Tache) {
                    Tache t = (Tache) disp;
                    if (t.contient(x, y)) {
                        tacheOrigine = t;
                        t.setSel(true);
                        premierClicMod2 = false;
                        System.out.println("Tâche origine sélectionnée: " + t.getClass().getName() +
                                " à position x=" + t.getx() + ", y=" + t.gety());
                        break;
                    }
                }
            }
        } else {
            // Deuxième clic: rechercher la tâche destination
            Tache tacheDestination = null;
            for (Displayable disp : Disp) {
                if (disp instanceof Tache) {
                    Tache t = (Tache) disp;
                    if (t.contient(x, y)) {
                        // Vérifier que ce n'est pas la même tâche que l'origine
                        if (t != tacheOrigine) {
                            t.setSel(true);
                            tacheDestination = t;
                            System.out.println("Tâche destination sélectionnée: " + t.getClass().getName() +
                                    " à position x=" + t.getx() + ", y=" + t.gety());
                            premierClicMod2 = true;
                            gf.setMod(0);
                            break;
                        } else {
                            System.out.println("Même tâche sélectionnée - veuillez choisir une tâche différente");
                        }
                    }
                }
            }

            if (tacheDestination != null && tacheOrigine != null) {
                creerArc(tacheOrigine, tacheDestination);
                tacheOrigine = null;
            }

            // Réinitialiser pour la prochaine sélection

        }
    }

    /**
     * Crée un arc entre deux tâches
     */
    private void creerArc(Tache origine, Tache destination) {
        System.out.println("Création d'un Arc entre: " +
                origine.getClass().getName() + " et " +
                destination.getClass().getName());
        origine.setSel(false);
        destination.setSel(false);
        Arc a = new Arc(origine, destination);
        Disp.add(a);
        origine.addArc(a);
        destination.addArc1(a);
    }

    /**
     * Traite le mode de suppression de tâche
     */
    private void traiterModeSuppressionTache(int x, int y) {
        Tache ta = null;
        for (Displayable disp : Disp) {
            if (disp instanceof Tache) {
                Tache t = (Tache) disp;
                if (t.contient(x, y)) {
                    System.out.println("Tâche Suprimée: " + t.getClass().getName() +
                            " à position x=" + t.getx() + ", y=" + t.gety());

                    ArrayList<Arc> L = t.getLarc();
                    System.out.println("Tâche sélectionnée : " + t);
                    System.out.println("Nombre d'arcs associés : " + L.size());

                    ArrayList<Arc> L1 = t.getLarc1();
                    System.out.println("Tâche sélectionnée : " + t);
                    System.out.println("Nombre d'arcs associés : " + L.size());

                    debugArcs(t, L, L1);

                    // Supprime les arcs associés à cette tâche
                    Disp.removeAll(L);
                    Disp.removeAll(L1);

                    ta = t;
                    break;
                }
            }
        }

        if (ta != null) {
            Disp.remove(ta);
        }

        gf.setMod(0);
    }

    /**
     * Affiche des informations de débogage sur les arcs
     */
    private void debugArcs(Tache t, ArrayList<Arc> L, ArrayList<Arc> L1) {
        for (Arc a : L) {
            System.out.println(" OK");
            for (Displayable d : Disp) {
                if (d instanceof Arc) {
                    Arc arcDansDisp = (Arc) d;
                    if (a == arcDansDisp) {
                        System.out.println("Même instance : OK");
                    } else if (a.equals(arcDansDisp)) {
                        System.out.println("Égal en contenu mais pas même instance");
                    } else {
                        System.out.println("Pas égal du tout");
                    }
                }
            }
        }

        for (Arc a : L1) {
            System.out.println(" OK");
            for (Displayable d : Disp) {
                if (d instanceof Arc) {
                    Arc arcDansDisp = (Arc) d;
                    if (a == arcDansDisp) {
                        System.out.println("Même instance : OK");
                    } else if (a.equals(arcDansDisp)) {
                        System.out.println("Égal en contenu mais pas même instance");
                    } else {
                        System.out.println("Pas égal du tout");
                    }
                }
            }
        }
    }

    /**
     * Traite le mode de suppression d'arc
     */
    private void traiterModeSuppressionArc(int x, int y) {
        for (Displayable disp : Disp) {
            if (disp instanceof Tache) {
                Tache t = (Tache) disp;
                if (t.contient(x, y)) {
                    if (!oset) {
                        System.out.println("Suppression : origine sélectionnée");
                        tacheOrigine = t;
                        tacheOrigine.setSel(true);
                        oset = true;
                    }
                    else {
                        if (t != tacheOrigine) {
                            System.out.println("Suppression : destination sélectionnée");
                            Tache dest = t;

                            // Find the arc to remove
                            Arc arcToRemove = null;
                            ArrayList<Arc> originArcs = tacheOrigine.getLarc();
                            ArrayList<Arc> destArcs = dest.getLarc1();

                            for (Arc a : originArcs) {
                                for (Arc b : destArcs) {
                                    if (a == b) {
                                        arcToRemove = a;
                                        break;
                                    }
                                }
                                if (arcToRemove != null) break;
                            }

                            // Remove the arc safely (outside of iteration)
                            if (arcToRemove != null) {
                                Disp.remove(arcToRemove);
                                tacheOrigine.getLarc().remove(arcToRemove);
                                dest.getLarc1().remove(arcToRemove);
                            }

                            // Reset state
                            //fset = true;
                            oset = false;
                            tacheOrigine.setSel(false);
                            gf.setMod(0);
                        }
                    }
                    break;
                }
            }
        }
    }

    /**
     * Traite le mode de modification de tâche
     */
    private void traiterModeModification(int x, int y) {
        for (Displayable disp : Disp) {
            if (disp instanceof Tache) {
                Tache t = (Tache) disp;
                if (t.contient(x, y)) {
                    t.modif();
                }
            }
        }
    }

    /**
     * Traite le mode de déplacement de tâche
     */
    private void traiterModeDeplacement(int x, int y) {
        if (mclick == true) {
            System.out.println("Deplacement étape 2" + mclick);
            mclick = false;
            tacheOrigine.moove(x, y);
            tacheOrigine.setSel(false);
            gf.setMod(0);
        }
        else {
            for (Displayable disp : Disp) {
                if (disp instanceof Tache) {
                    Tache t = (Tache) disp;
                    if (t.contient(x, y)) {
                        if (mclick == false) {
                            t.setSel(true);
                            System.out.println("Deplacement étape 1" + mclick);
                            mclick = true;
                            tacheOrigine = t;
                        }
                    }
                }
            }
        }
    }
    public void init(){
        Disp.add(new TacheDeb(100, 350, new Color(49, 172, 121)));
        Disp.add(new TacheSpe(1000, 350, new Color(122, 28, 36), "Fin"));
    }
}