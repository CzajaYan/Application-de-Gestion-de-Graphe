package model;

import java.awt.*;

public class TacheDeb extends TacheSpe {
    public TacheDeb(int x, int y, Color c){
        super(x,y,c,"Debut");
    }
    public void calcD(){
        setDate_d(0);
    }
    public void calcF(){
        setDate_f(0);
    }
}
