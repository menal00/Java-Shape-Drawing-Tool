package A2;

import javax.swing.*;

/**
 * this DrawingTool class os drive class that contain the main method and create an objection form drawing class and display the frame s
 */
public class DrawingTool {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
                    Drawing draw = new Drawing();
                    draw.setVisible(true);
                }
        );
    }


}