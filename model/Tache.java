package model;

import java.awt.*;
import java.util.ArrayList;

public abstract class Tache extends Displayable {
    private String nom;
    private int d;
    private ArrayList<Arc> Larc;
    private ArrayList<Arc> Larc1;
    private boolean sel = false;
    private int date_d;
    private int date_f;


    public Tache(int x, int y, Color c, String nom,int d) {
        super(x, y, c); // appel explicite au constructeur de Displayable
        this.nom = nom; this.d = d;
        Larc=new ArrayList<>();
        Larc1=new ArrayList<>();

    }
    public boolean contient(int a, int b) {
        // Calculer la distance entre le point (a,b) et le centre du cercle (x,y)
        double distance = Math.sqrt(Math.pow(a - getx(), 2) + Math.pow(b - gety(), 2));

        // Si la distance est inférieure ou égale au rayon, le point est dans le cercle
        return distance <= getRadius();
    }
    public void paint(Graphics g) {
        String nom = this.nom;

        // Si le nom est non nul
        if (nom != null && !nom.isEmpty()) {
            FontMetrics fm = g.getFontMetrics();
            int taille = fm.stringWidth(nom);
            setRadius(taille / 2 + 10);

            // Dessiner le cercle rempli
            g.setColor(this.getC());
            g.fillOval(this.getx() - this.getRadius(), this.gety() - this.getRadius(), 2 * this.getRadius(), 2 * this.getRadius());

            // Si sélectionné, dessiner un contour rouge
            if (sel) {
                g.setColor(Color.RED);
                g.drawOval(this.getx() - this.getRadius(), this.gety() - this.getRadius(), 2 * this.getRadius(), 2 * this.getRadius());
            }

            // Dessiner le texte
            int stringWidth = fm.stringWidth(nom);
            int ascent = fm.getAscent();
            int textX = this.getx() - stringWidth / 2;
            int textY = this.gety() + ascent / 2 - 2;
            g.setColor(Color.WHITE);
            g.drawString(nom, textX, textY);
        } else {
            setRadius(10);

            g.setColor(this.getC());
            g.fillOval(this.getx() - this.getRadius(), this.gety() - this.getRadius(), 2 * this.getRadius(), 2 * this.getRadius());

            if (sel) {
                g.setColor(Color.RED);
                g.drawOval(this.getx() - this.getRadius(), this.gety() - this.getRadius(), 2 * this.getRadius(), 2 * this.getRadius());
            }
        }
    }

    public void addArc(Arc a){
        Larc.add(a);
    }
    public ArrayList<Arc> getLarc(){
        return Larc;
    }

    public void addArc1(Arc a){
        Larc1.add(a);
    }
    public ArrayList<Arc> getLarc1(){
        return Larc1;
    }

    public int getD() {
        return d;
    }
    public void setD(int a){
        d=a;
    }
    public boolean equals(Object o){
        if(o instanceof Tache){
            return (((Tache) o).getx()==this.getx() && ((Tache) o).gety() == this.gety() && ((Tache) o).nom == this.nom );
        }
        else{
            return false;
        }
    }
    public void modif(){
        // This method intentionally left empty
    }
    public void moove(int a,int b){
        setx(a);
        sety(b);
    }

    public boolean isSel() {
        return sel;
    }

    public void setSel(boolean sel) {
        this.sel = sel;
    }
    public int getDate_d(){return date_d;}
    public void setDate_d(int a){date_d = a;}
    public int getDate_f(){return date_f;}
    public void setDate_f(int a){date_f = a;}
    abstract public void calcD();
    abstract public void calcF();
    public void marque() {
        System.out.println("marque");
        this.setC(new Color(200, 30, 30));  // Rouge foncé qui contraste bien avec du texte blanc
    }

    public String getNom(){
        return nom;
    }
    public void setNom(String n){
        nom=n;
    }

}