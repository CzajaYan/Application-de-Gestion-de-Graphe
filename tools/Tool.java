package tools;

import model.*;
import java.awt.*;

public abstract class Tool extends Displayable{
    Tool(int x, int y, Color c){
        super(x,y,c);
    }
    public abstract void paint(Graphics g);

}
