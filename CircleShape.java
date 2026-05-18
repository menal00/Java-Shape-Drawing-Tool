package A2;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class CircleShape extends CreateShape{
    private Ellipse2D.Double circle;

    public CircleShape(int x , int y , int size, Color color){
        super(x,y,size, color);
    }
    public  void draw(Graphics2D g){
        g.setColor(getColor());
        g.fillOval(getX() - getSizes() / 2, getY() - getSizes() / 2, getSizes(), getSizes());

    }



}
