package sis.components;

import javax.swing.*;
import java.awt.*;

// Guys, ito yung RoundPanel class natin
// Extension siya ng JPanel pero may rounded corners
// Ginagamit natin to para sa mga cards at containers na gusto natin may rounded edges
public class RoundPanel extends JPanel {
    // Private field para sa corner radius - default is 15 pixels
    private int cornerRadius = 15;
    
    // Constructor #1 - default lang, walang parameters
    public RoundPanel() {
        // I-call yung parent constructor
        super();
        
        // I-set to false para ma-control natin yung painting
        // Kasi custom natin yung rounded corners
        setOpaque(false);
    }
    
    // Constructor #2 - may layout manager parameter
    // Para pwede mo i-specify yung layout pag gumawa ng panel
    public RoundPanel(LayoutManager layout) {
        // I-call yung parent constructor with layout
        super(layout);
        
        // I-set din to not opaque
        setOpaque(false);
    }
    
    // Constructor #3 - may custom radius parameter
    // Para pwede mo i-customize kung gaano karounded yung corners
    public RoundPanel(int radius) {
        // I-call yung parent constructor
        super();
        
        // I-set yung corner radius sa binigay na value
        this.cornerRadius = radius;
        
        // I-set to not opaque
        setOpaque(false);
    }
    
    // Ito yung method na nag-papaint ng panel
    // Override natin to para i-draw yung rounded corners
    @Override
    protected void paintComponent(Graphics g) {
        // I-call muna yung parent paintComponent
        super.paintComponent(g);
        
        // Gumawa ng Graphics2D object para sa advanced rendering
        Graphics2D g2 = (Graphics2D) g.create();
        
        // I-enable yung anti-aliasing - para smooth yung rounded edges
        // Walang jagged pixels
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // I-set yung color - kunin yung current background color ng panel
        g2.setColor(getBackground());
        
        // I-draw yung rounded rectangle
        // Parameters: x (0), y (0), width, height, arcWidth, arcHeight
        // Yung arc width/height is yung cornerRadius - yan yung roundness
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
        
        // I-dispose yung graphics object - free up memory
        g2.dispose();
    }
}
