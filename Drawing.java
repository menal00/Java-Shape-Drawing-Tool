package A2;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

/**
 * The {@code Drawing} class is a Swing application that provides a graphical user interface
 * for drawing shapes (circles and rectangles) with customizable colors and sizes.
 * Users can save their drawings to a file and load them back into the application.
 * <p>
 * This class extends {@code JFrame} to create the main window for the application.
 */

public class Drawing extends JFrame {
    private static int index;
    private JRadioButton circle;
    private JRadioButton rectangle;

    private JButton red;
    private JButton yellow;
    private JButton blue;
    private JComboBox size;

    private int x;
    private int y;
    private Color currentColor = Color.BLUE;
    private int currentSize = 100;
    private static Shape[] shapes;
    private String currentShape = "circle";
    private static final int BIG = 100;
    private static final int MEDIUM = 70;
    private static final int SMALL = 40;
    private static DrawingPencil drawPanel;

    /**
     * Constructs a new {@code Drawing} instance.
     * Initializes the GUI components and sets up the main window.
     */
    public Drawing() {

        setSize(600, 600);
        setTitle("Shape Drawing Tool");

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        menuBar.add(createMenu());

        selectionArea();
        drawArea();

        shapes = new Shape[5];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

    }


    /**
     * Creates the menu for the application.
     *
     * @return  the {@code JMenu} containing file operations.
     */
    public JMenu createMenu() {

        JMenu menu = new JMenu("File");
        JMenuItem saveItem = new JMenuItem("Save");
        saveItem.addActionListener(new ActionListener() {
                                       public void actionPerformed(ActionEvent e) {
                                           save();
                                       }
        }
        );

        JMenuItem loadItem = new JMenuItem("Load");
        loadItem.addActionListener(new ActionListener() {
                                       public void actionPerformed(ActionEvent e) {
                                           load();
                                       }

                                   }
        );

        menu.add(saveItem);
        menu.add(loadItem);
        return menu;
    }

    /**
     * Saves the current shapes to a text file.
     * If the save operation is successful, a confirmation message is displayed.
     */

    public void save() {
        try (PrintWriter writer = new PrintWriter("shapeDrawing.txt")) {

            for (Shape s : shapes) {
                writer.println(s);
            }
            for (Shape s : shapes) {
                s.remove();
            }
        } catch (NullPointerException e) {
            JOptionPane.showMessageDialog(this, "There is no drawing to save!!");

        }catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "No Drawing Saved!");

        }
        JOptionPane.showMessageDialog(this, "Drawing Successfully Saved!");


    }

    /**
     * Loads shapes from a text file and updates the drawing area.
     * Displays a message indicating the success of the load operation.
     */

    public void load() {


        try (Scanner read = new Scanner(new FileReader("shapeDrawing.txt"))) {
            String text;
            int i = 0;
            for (int j = 0; j < shapes.length; j++) {
                shapes[j] = null;
            }
            while ((text = read.nextLine()) != null && i < shapes.length) {
                shapes[i] = Shape.Convert(text);
                i++;
            }
            JOptionPane.showMessageDialog(this, "Drawing Successfully Loaded!");
            drawPanel.repaint();
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "No Drawing loaded!");

        }

    }

    /**
     * Creates the shape selection panel with radio buttons for circles and rectangles.
     *
     * @return the {@code JPanel} containing shape selection options.
     */
    public JPanel makeShape() {
        circle = new JRadioButton("circle");
        rectangle = new JRadioButton("rectangle");
        ButtonGroup group = new ButtonGroup();

        group.add(circle);
        group.add(rectangle);

        circle.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentShape = "circle";

            }
        });
        rectangle.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentShape = "rectangle";

            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Shape"));
        panel.add(circle);
        panel.add(rectangle);

        return panel;

    }

    /**
     * Creates the color selection panel with buttons for red, yellow, and blue.
     *
     * @return the {@code JPanel} containing color selection buttons.
     */
    public JPanel makeColor() {
        red = new JButton("RED");
        red.setBackground(Color.RED);
        red.setOpaque(true);
        red.setBorderPainted(false);


        yellow = new JButton("YELLOW");
        yellow.setBackground(Color.YELLOW);
        yellow.setOpaque(true);
        yellow.setBorderPainted(false);

        blue = new JButton("BLUE");
        blue.setBackground(Color.BLUE);
        blue.setOpaque(true);
        blue.setBorderPainted(false);

        red.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                currentColor = Color.RED;

            }
        });
        yellow.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                currentColor = Color.YELLOW;

            }
        });
        blue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                currentColor = Color.BLUE;

            }
        });


        JPanel panel = new JPanel();
        panel.add(new JLabel("Color"));
        panel.add(red);
        panel.add(yellow);
        panel.add(blue);

        return panel;
    }

    /**
     * Creates the size selection panel with a combo box for selecting the size of the shapes.
     *
     * @return the {@code JPanel} containing size selection options.
     */
    public JPanel makeSize() {
        size = new JComboBox();
        size.addItem("Big");
        size.addItem("Medium");
        size.addItem("Small");


        size.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedSize = (String) size.getSelectedItem();

                if (selectedSize.equals("Big")) {
                    currentSize = BIG;
                } else if (selectedSize.equals("Medium")) {
                    currentSize = MEDIUM;
                } else {
                    currentSize = SMALL;
                }


            }
        });

        JPanel panel = new JPanel();
        panel.add(new JLabel("Size"));

        panel.add(size);
        return panel;
    }

    /**
     * Creates the selection area panel that contains shape, color, and size selection components.
     */
    public void selectionArea() {
        JPanel panel = new JPanel();
       panel.setLayout(new GridLayout(3, 1));
        panel.add(makeShape());
        panel.add(makeColor());
        panel.add(makeSize());

     panel.setBorder(new TitledBorder(new EtchedBorder(), "Selection Area"));

        add(panel, BorderLayout.NORTH);
    }

    /**
     * Creates the drawing area where the shapes will be drawn.
     */
    public void drawArea() {
        drawPanel = new DrawingPencil();
        drawPanel.setBorder(new TitledBorder(new EtchedBorder(), "Draw Area"));
        drawPanel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                x = e.getX();
                y = e.getY();
                addShape(currentShape, currentColor, currentSize, x, y);
                drawPanel.repaint();
            }
        });
        add(drawPanel, BorderLayout.CENTER);

    }

    /**
     * The {@code DrawingPencil} class is an inner class that extends {@code JPanel}.
     * It is responsible for painting the shapes onto the drawing area.
     */
    class DrawingPencil extends JPanel {
        /**
         * Paints the components of the drawing panel.
         *
         * @param g the {@code Graphics} context to draw on.
         */

        public void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int i = 0; i < shapes.length; i++) {
                if (shapes[i] != null) {
                    g.setColor(shapes[i].getColor());
                    if (shapes[i].getType().equals("circle")) {
                        g.fillOval(shapes[i].getXValue() - (shapes[i].getSelectedSize() / 2), shapes[i].getYValue() - (shapes[i].getSelectedSize() / 2), shapes[i].getSelectedSize(), shapes[i].getSelectedSize());
                    } else {
                        g.fillRect(shapes[i].getXValue() - (shapes[i].getSelectedSize() / 2), shapes[i].getYValue() - (shapes[i].getSelectedSize() / 2), shapes[i].getSelectedSize(), shapes[i].getSelectedSize());
                    }
                }
            }
        }

    }

    /**
     * Adds a shape to the drawing area.
     *
     * @param type  the type of the shape (e.g., "circle" or "rectangle")
     * @param color the color of the shape
     * @param size  the size of the shape
     * @param x     the x-coordinate of the shape's position
     * @param y     the y-coordinate of the shape's position
     */

    public void addShape(String type, Color color, int size, int x, int y) {
        Shape shape = new Shape(type, color, size, x, y);
        shapes[index++ % shapes.length] = shape;
    }

    /**
     * The {@code Shape} class represents a drawable shape with specific properties such as type, color, size, and position.
     */
    private static class Shape {
        private String type;
        private Color color;
        private int SelectedSize;
        private int x;
        private int y;

        /**
         * Constructs a new {@code Shape} instance with the specified properties.
         *
         * @param type  the type of the shape (e.g., "circle" or "rectangle")
         * @param color the color of the shape
         * @param size  the size of the shape
         * @param x     the x-coordinate of the shape's position
         * @param y     the y-coordinate of the shape's position
         */
        public Shape(String type, Color color, int size, int x, int y) {
            this.type = type;
            this.color = color;
            this.SelectedSize = size;
            this.x = x;
            this.y = y;
        }

        /**
         * Returns the color of the shape.
         *
         * @return the color of the shape
         */
        public Color getColor() {
            return color;
        }

        /**
         * Returns the selected size of the shape.
         *
         * @return the selected size of the shape
         */
        public int getSelectedSize() {
            return SelectedSize;
        }

        /**
         * Returns the x-coordinate of the shape's position.
         *
         * @return the x-coordinate of the shape
         */
        public int getXValue() {
            return x;
        }

        /**
         * Returns the y-coordinate of the shape's position.
         *
         * @return the y-coordinate of the shape
         */
        public int getYValue() {
            return y;
        }

        /**
         * Returns the type of the shape.
         *
         * @return the type of the shape
         */
        public String getType() {
            return type;
        }

        /**
         * Removes all shapes from the drawing area and resets the index.
         * This method repaints the drawing panel after removing the shapes.
         */
        public void remove() {
            for (int i = 0; i < shapes.length; i++) {
                shapes[i] = null;
            }
            index = 0;
            drawPanel.repaint();
        }

        /**
         * Returns a string representation of the shape, including its type, color, size, and position.
         *
         * @return a string representation of the shape
         */
        public String toString() {


            String num1 = String.valueOf(x);
            String num2 = String.valueOf(y);

            return type + " " + stringColor() + " " + stringSize() + " " + num1 + " " + num2;

        }

        /**
         * Returns the color of the shape as a string.
         *
         * @return the color of the shape as a string
         */
        public String stringColor() {
            String stringColor;
            if (color == Color.BLUE) {
                stringColor = "blue";
            } else if (color == Color.RED) {
                stringColor = "red";
            } else {
                stringColor = "yellow";
            }
            return stringColor;
        }

        /**
         * Returns the size of the shape as a string.
         *
         * @return the size of the shape as a string
         */
        public String stringSize() {
            String stringSize;
            if (SelectedSize == 100) {
                stringSize = "big";
            } else if (SelectedSize == 70) {
                stringSize = "medium";
            } else {
                stringSize = "small";
            }
            return stringSize;
        }

        /**
         * Converts a string representation of a shape back into a {@code Shape} object.
         *
         * @param text the string representation of the shape
         * @return a {@code Shape} object created from the string representation
         */
        public static Shape Convert(String text) {
            String[] element = text.split(" ");
            String type = element[0];


            Color color;
            if (element[1].equalsIgnoreCase("red")) color = Color.RED;
            else if (element[1].equalsIgnoreCase("blue")) color = Color.BLUE;
            else color = Color.YELLOW;


            int size;
            if (element[2].equalsIgnoreCase("big")) size = BIG;
            else if (element[2].equalsIgnoreCase("medium")) size = MEDIUM;
            else size = SMALL;

            int x = Integer.parseInt(element[3]);
            int y = Integer.parseInt(element[4]);

            return new Shape(type, color, size, x, y);
        }


    }


}
