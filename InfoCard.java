package sis.ui;

import sis.components.RoundPanel;
import sis.models.CardData;
import javax.swing.*;
import java.awt.*;

// Guys, ito yung InfoCard class - yung mga cards sa dashboard
// Yung nagdi-display ng statistics like "Total Students: 1,245"
// Nag-extend siya ng RoundPanel para may rounded corners
public class InfoCard extends RoundPanel {
    // Private fields
    private CardData data;       // Yung data na idi-display
    private JLabel titleLabel;   // Label para sa title
    private JLabel valueLabel;   // Label para sa value
    
    // Constructor - tatanggap ng CardData object
    public InfoCard(CardData data) {
        // I-save yung data
        this.data = data;
        
        // I-set yung layout - BorderLayout with 10px gaps
        setLayout(new BorderLayout(10, 10));
        
        // I-set yung background to white
        setBackground(Color.WHITE);
        
        // I-add padding - 20 pixels all around
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // I-initialize yung components
        initComponents();
    }
    
    // Method para gumawa ng labels
    private void initComponents() {
        // STEP 1: Create text container panel
        // Gumawa ng panel para sa labels
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        
        // I-set to transparent
        textPanel.setOpaque(false);
        
        // STEP 2: Create title label
        // Kunin yung title from data object
        titleLabel = new JLabel(data.getTitle());
        
        // I-set yung font - plain, size 14
        titleLabel.setFont(new Font("Tahoma", Font.PLAIN, 14));
        
        // I-set yung color - gray para secondary lang siya
        titleLabel.setForeground(new Color(120, 120, 120));
        
        // STEP 3: Create value label
        // Kunin yung value from data object
        valueLabel = new JLabel(data.getValue());
        
        // I-set yung font - bold at malaki (size 28)
        // Kasi ito yung main focus ng card
        valueLabel.setFont(new Font("Tahoma", Font.BOLD, 28));
        
        // I-set yung color - dark gray
        valueLabel.setForeground(new Color(85, 85, 85));
        
        // STEP 4: Add labels to panel
        textPanel.add(titleLabel);
        textPanel.add(valueLabel);
        
        // STEP 5: Add panel to card
        // I-add sa center ng card
        add(textPanel, BorderLayout.CENTER);
    }
    
    // Public method para mag-update ng value
    // Useful kung dynamic yung data, nag-chachange real-time
    public void updateValue(String value) {
        // I-update lang yung text ng value label
        valueLabel.setText(value);
    }
}
