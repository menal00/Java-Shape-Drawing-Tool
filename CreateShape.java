package A2;

import java.awt.*;

public  abstract class CreateShape  {
  private int x;
  private int y;
  private int size;
  private Color color;

  public CreateShape(int x , int y , int size, Color color){
    this.x = x;
    this.y = y;
    this.size = size;
    this.color = color;

  }


  public int getX() {
    return x;
  }


  public int getY() {
    return y;
  }


  public int getSizes() {
    return size;
  }

  public Color getColor(){
    return color;
  }


  public abstract void draw(Graphics2D g);





}
