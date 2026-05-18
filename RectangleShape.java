package A2;


import java.awt.*;

public class RectangleShape extends CreateShape{
    private Rectangle rectangle;
    public RectangleShape(int x , int y , int size, Color color){
        super(x,y,size, color);

    }
    public  void draw(Graphics2D g){
    g.setColor(getColor());
    g.fillRect(getX() - getSizes() / 2, getY() - getSizes() / 2, getSizes(), getSizes());
    }

}
