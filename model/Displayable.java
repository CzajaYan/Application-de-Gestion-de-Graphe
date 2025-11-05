package model;

import java.awt.*;
import java.io.Serializable;

public abstract class Displayable implements Serializable {
    private int x,y,radius; // (x,y):position, radius:pour l'affichage
    private Color c;
    public Displayable(int x, int y, Color c){
        this.x = x; this.y = y;
        this.c = c;
    }
    public abstract void paint(Graphics g);

    public int getx(){
        return x;
    }

    public int gety(){
        return y;
    }
    public int getRadius(){
        return radius;
    }
    public void setRadius(int a){
        radius=a;
    }
    public void setx(int a){
        x=a;
    }public void sety(int a){
        y=a;
    }
    public Color getC(){
        return c;
    }
    public void setC(Color C){
        c=C;
    }


}