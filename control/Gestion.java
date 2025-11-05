package control;

import ui.*;
import tools.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Gestion{
    private PanelGra PG;
    private ui.Frame frame;
    private int w,h; // largeur et hauteur de la simulation
    private int mod;

    public Gestion(int w, int h){
        this.w = w;
        this.h = h;
        this.frame = new ui.Frame(w,h,this);
        frame.setSize(1400, 600);

        mod=0;

        JPanel PanelToo = new PanelToo(this);
        PanelToo.setBackground(Color.LIGHT_GRAY);
        PanelToo.setPreferredSize(new Dimension(600, 100)); // Hauteur fixe
        PG = new PanelGra(this);
        PG.setBackground(Color.WHITE);

        this.frame.setLayout(new BorderLayout());
        this.frame.getContentPane().add(PanelToo, BorderLayout.NORTH);
        this.frame.getContentPane().add(PG, BorderLayout.CENTER);
    }

    public int getMod() {
        return mod;
    }

    public void setMod(int mod) {
        this.mod = mod;
    }

    public void save(){
        PG.save();
    }
    public void load(){
        PG.load();
    }

    private boolean verif(){
        ArrayList<Displayable> elements = PG.getDisplayables();

        // Trouver les tâches Debut et Fin
        TacheDeb debut = null;
        TacheSpe fin = null;

        for (Displayable element : elements) {
            if (element instanceof TacheDeb) {
                debut = (TacheDeb) element;
            } else if (element instanceof TacheSpe && "Fin".equals(((TacheSpe) element).getNom())) {
                fin = (TacheSpe) element;
            }
        }

        // Vérifier si les tâches Debut et Fin existent
        if (debut == null || fin == null) {
            JOptionPane.showMessageDialog(frame, "Le graphe doit contenir une tâche de début et une tâche de fin.",
                    "Graphe incomplet", JOptionPane.WARNING_MESSAGE);
            return false;
        }

        // Utiliser un algorithme de parcours en profondeur (DFS) pour vérifier l'accessibilité
        ArrayList<Tache> visited = new ArrayList<>();
        if (isReachable(debut, fin, visited)) {
            JOptionPane.showMessageDialog(frame, "Le graphe est valide : il existe un chemin de Début à Fin.",
                    "Vérification réussie", JOptionPane.INFORMATION_MESSAGE);
            return true;
        } else {
            JOptionPane.showMessageDialog(frame, "Le graphe est invalide : aucun chemin de Début à Fin n'a été trouvé.",
                    "Vérification échouée", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /**
     * Vérifie s'il existe un chemin de la tâche source à la tâche destination en utilisant un parcours en profondeur
     */
    private boolean isReachable(Tache source, Tache destination, ArrayList<Tache> visited) {
        // Si la source est la destination, nous avons trouvé un chemin
        if (source.equals(destination)) {
            return true;
        }

        // Marquer la tâche comme visitée
        visited.add(source);

        // Parcourir tous les arcs sortants de la tâche source
        for (Arc arc : source.getLarc()) {
            Tache nextTask = arc.getDestination();

            // Si la tâche suivante n'a pas encore été visitée, continuer le parcours
            if (!visited.contains(nextTask)) {
                if (isReachable(nextTask, destination, visited)) {
                    return true;
                }
            }
        }

        // Aucun chemin trouvé à partir de cette tâche
        return false;
    }

    public void trace() {
        ArrayList<Displayable> elements = PG.getDisplayables();
        ArrayList<Tache> taches = new ArrayList<>();

        // Extraire toutes les tâches
        for (Displayable element : elements) {
            if (element instanceof Tache) {
                taches.add((Tache) element);
            }
        }

        // 1. Calculer les dates au plus tôt dans l'ordre topologique
        // On utilise un tri topologique pour ordonner les tâches
        ArrayList<Tache> triTopologique = triTopologiqueAscendant(taches);

        // Initialiser les dates au plus tôt des tâches sans prédécesseurs
        for (Tache t : triTopologique) {
            if (!aPredecesseurs(t, taches)) {
                t.setDate_d(0); // Date de début au plus tôt = 0 pour les tâches initiales
            }
        }

        // Calculer les dates au plus tôt dans l'ordre topologique
        for (Tache t : triTopologique) {
            t.calcD();
        }

        // 2. Calculer les dates au plus tard dans l'ordre topologique inverse
        ArrayList<Tache> triTopologiqueInverse = triTopologiqueDescendant(taches);

        // Trouver la date de fin du projet (max des dates au plus tôt + durée)
        int dateFinale = Integer.MIN_VALUE;
        for (Tache t : taches) {
            if (!aSuccesseurs(t, taches)) { // Tâche finale
                dateFinale = Math.max(dateFinale, t.getDate_d() + t.getD());
            }
        }

        // Initialiser les dates au plus tard des tâches finales
        for (Tache t : taches) {
            if (!aSuccesseurs(t, taches)) {
                t.setDate_f(dateFinale);
            }
        }

        // Calculer les dates au plus tard dans l'ordre topologique inverse
        for (Tache t : triTopologiqueInverse) {
            t.calcF();
        }

        trace_bis();
    }

    /**
     * Tri topologique des tâches dans l'ordre ascendant (des tâches initiales aux tâches finales)
     */
    private ArrayList<Tache> triTopologiqueAscendant(ArrayList<Tache> taches) {
        ArrayList<Tache> resultat = new ArrayList<>();
        boolean[] marques = new boolean[taches.size()];

        // Parcourir toutes les tâches non marquées
        for (int i = 0; i < taches.size(); i++) {
            if (!marques[i]) {
                triTopologiqueAscendantVisiter(taches, marques, i, resultat);
            }
        }

        return resultat;
    }

    /**
     * Fonction auxiliaire pour le tri topologique ascendant
     */
    private void triTopologiqueAscendantVisiter(ArrayList<Tache> taches, boolean[] marques, int index, ArrayList<Tache> resultat) {
        marques[index] = true;
        Tache tache = taches.get(index);

        // Traiter d'abord les prédécesseurs
        for (int i = 0; i < taches.size(); i++) {
            if (!marques[i]) {
                Tache autreTache = taches.get(i);
                // Si autreTache est un prédécesseur de tache
                if (estPredecesseur(autreTache, tache, taches)) {
                    triTopologiqueAscendantVisiter(taches, marques, i, resultat);
                }
            }
        }

        resultat.add(tache);
    }

    /**
     * Tri topologique des tâches dans l'ordre descendant (des tâches finales aux tâches initiales)
     */
    private ArrayList<Tache> triTopologiqueDescendant(ArrayList<Tache> taches) {
        ArrayList<Tache> resultat = new ArrayList<>();
        boolean[] marques = new boolean[taches.size()];

        // Parcourir toutes les tâches non marquées
        for (int i = 0; i < taches.size(); i++) {
            if (!marques[i]) {
                triTopologiqueDescendantVisiter(taches, marques, i, resultat);
            }
        }

        return resultat;
    }

    /**
     * Fonction auxiliaire pour le tri topologique descendant
     */
    private void triTopologiqueDescendantVisiter(ArrayList<Tache> taches, boolean[] marques, int index, ArrayList<Tache> resultat) {
        marques[index] = true;
        Tache tache = taches.get(index);

        // Traiter d'abord les successeurs
        for (int i = 0; i < taches.size(); i++) {
            if (!marques[i]) {
                Tache autreTache = taches.get(i);
                // Si autreTache est un successeur de tache
                if (estSuccesseur(autreTache, tache, taches)) {
                    triTopologiqueDescendantVisiter(taches, marques, i, resultat);
                }
            }
        }

        resultat.add(tache);
    }

    /**
     * Vérifie si une tâche est prédécesseur d'une autre
     */
    private boolean estPredecesseur(Tache pred, Tache succ, ArrayList<Tache> taches) {
        for (Arc arc : pred.getLarc()) {
            if (arc.getDestination() == succ) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si une tâche est successeur d'une autre
     */
    private boolean estSuccesseur(Tache succ, Tache pred, ArrayList<Tache> taches) {
        for (Arc arc : pred.getLarc()) {
            if (arc.getDestination() == succ) {
                return true;
            }
        }
        return false;
    }

    /**
     * Vérifie si une tâche a des prédécesseurs
     */
    private boolean aPredecesseurs(Tache tache, ArrayList<Tache> taches) {
        for (Tache autreTache : taches) {
            for (Arc arc : autreTache.getLarc()) {
                if (arc.getDestination() == tache) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Vérifie si une tâche a des successeurs
     */
    private boolean aSuccesseurs(Tache tache, ArrayList<Tache> taches) {
        if (tache.getLarc().isEmpty()) {
            return false;
        }
        return true;
    }
    private void trace_bis(){
        System.out.println("trace_bis");

        if(verif()){
            ArrayList<Displayable> elements = PG.getDisplayables();
            for (Displayable element : elements) {
                if(element instanceof Tache){
                    Tache t= (Tache) element;
                    System.out.println(t.getNom() + t.getDate_d() + " " + t.getDate_f());
                    if(t.getDate_d() == t.getDate_f()){
                        t.marque();
                    }
                }
            }

            PG.repaint();
        }

    }


}
