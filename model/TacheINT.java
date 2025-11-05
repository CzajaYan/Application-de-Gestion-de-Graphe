package model;
import javax.swing.*;
import java.awt.Color;

public class TacheINT extends Tache{
        public TacheINT(int x, int y, Color c, String nom,int d) {
            super(x,y,c,nom,d);
        }
    public void modif(){
        String txt = JOptionPane.showInputDialog("Entrez un nom :");
        String input = JOptionPane.showInputDialog("Entrez une durée :");
        int d1=0;
        try {
            d1 = Integer.parseInt(input);
            // Utilisez la variable nombre ici
        } catch (NumberFormatException er) {
            JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre entier valide", "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
            // Gérer l'erreur, par exemple en redemandant la saisie ou en utilisant une valeur par défaut
        }
        setNom(txt);
        this.setD(d1);
    }

        public void calcD(){
            int x = 0;
            for(Arc a : getLarc1()){
                Tache t = a.getOrigine();
                // Update `x` with a calculation that makes sense (e.g., maximum of completion times)
                x = Math.max(x, t.getDate_d() + t.getD());
                System.out.println("x= " + x + " date_D de t " + t.getDate_d() + " nom de t " + t.getNom() + " t.D " + t.getD() + " nom " + getNom());

            }

            setDate_d(x);
        }

        public void calcF(){
            int x = Integer.MAX_VALUE;
            for(Arc a : getLarc()){
                Tache t = a.getDestination();
                // Update `x` with a calculation that makes sense (e.g., maximum of completion times)
                x = Math.min(x, t.getDate_f() - getD());
                System.out.println("x= " + x + " date_f de t " + t.getDate_f() + " nom de t " + t.getNom() + " D " + getD());

            }
            setDate_f(x);
        }


}
