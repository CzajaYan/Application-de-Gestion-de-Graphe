package model;

import javax.swing.*;
import java.awt.Color;

public class TacheSpe extends Tache{
    public TacheSpe(int x, int y, Color c, String nom) {
        super(x,y,c,nom,0);
    }
    public void modif(){

    }
    public void calcD(){
        int x = 0;
        for(Arc a : getLarc1()){
            Tache t = a.getOrigine();
            x = Math.max(x, t.getDate_d() + t.getD());
            System.out.println("x= " + x + " date_D de t " + t.getDate_d() + " nom de t " + t.getNom() + " t.D " + t.getD() + " nom " + getNom());

        }
        setDate_d(x);
    }
    public void calcF(){
        setDate_f(getDate_d());
    }

}
