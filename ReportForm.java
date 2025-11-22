package sis.forms;

import sis.components.RoundPanel;
import sis.utils.Colors;
import javax.swing.*;
import java.awt.*;

// Alright guys, ito yung ReportForm - yung Reports page sa system
// Dito makikita yung quick statistics at summary ng data
// Simple form lang to na nagdi-display ng statistical cards
public class ReportForm extends JPanel {
    
    // Constructor - mag-initialize ng report form
    public ReportForm() {
        // I-set yung layout to BorderLayout
        setLayout(new BorderLayout());
        
        // I-set yung background - vaporous gray
        setBackground(Colors.VAPOROUS_GRAY);
        
        // I-add padding - 30 pixels all around
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Initialize components
        initComponents();
    }
    
    // Method para i-setup yung components
    private void initComponents() {
        // STEP 1: Create main panel
        // Ito yung container ng lahat ng content
        JPanel mainPanel = new JPanel();
        
        // I-set yung layout to BoxLayout - vertical stacking
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        
        // I-set to transparent
        mainPanel.setOpaque(false);
        
        // STEP 2: Create stats panel
        // Gumawa ng rounded panel na may statistics cards
        RoundPanel statsPanel = createStatsPanel();
        
        // I-set yung max height to 350 pixels
        // Width is max para mag-stretch
        statsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 350));
        
        // STEP 3: Add to main panel
        mainPanel.add(statsPanel);
        
        // STEP 4: Add main panel to form
        // I-add sa NORTH para sa top ng form
        add(mainPanel, BorderLayout.NORTH);
    }
    
    // Method para gumawa ng statistics panel
    private RoundPanel createStatsPanel() {
        // Create rounded panel
        RoundPanel panel = new RoundPanel();
        
        // I-set yung background to white
        panel.setBackground(Color.WHITE);
        
        // I-set yung layout to BorderLayout
        panel.setLayout(new BorderLayout());
        
        // I-add padding - 20 pixels all around
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create title label
        JLabel title = new JLabel("Quick Statistics");
        
        // I-set yung font - bold, size 18
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        
        // I-set yung color
        title.setForeground(Colors.CAVIAR);
        
        // I-add bottom padding to title
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Create grid para sa stat cards
        // 2 rows, 2 columns, 20 pixels gap
        JPanel statsGrid = new JPanel(new GridLayout(2, 2, 20, 20));
        
        // I-set to transparent
        statsGrid.setOpaque(false);
        
        // Add stat cards to grid
        // Each card shows different statistics
        statsGrid.add(createStatCard("Total Enrollment", "1,245", Colors.BLUE));
        statsGrid.add(createStatCard("Active Courses", "24", Colors.GREEN));
        statsGrid.add(createStatCard("Staff Members", "87", Colors.YELLOW));
        statsGrid.add(createStatCard("Completion Rate", "92%", Colors.RED));
        
        // Add components to panel
        panel.add(title, BorderLayout.NORTH);
        panel.add(statsGrid, BorderLayout.CENTER);
        
        return panel;
    }
    
    // Method para gumawa ng individual stat card
    // Parameters: label - yung description, value - yung number, color - yung accent color
    private JPanel createStatCard(String label, String value, Color color) {
        // Create card panel
        JPanel card = new JPanel(new BorderLayout(10, 10));
        
        // I-set yung background - light gray
        card.setBackground(Colors.LIGHT_GRAY);
        
        // I-add compound border - line border + padding
        card.setBorder(BorderFactory.createCompoundBorder(
            // Outer border - 1 pixel dark line
            BorderFactory.createLineBorder(Colors.BORDER_DARK, 1),
            // Inner padding - 20 pixels all around
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Create value label - yung big number
        JLabel valueLabel = new JLabel(value);
        
        // I-set yung font - bold, size 36
        // Malaki kasi ito yung main focus
        valueLabel.setFont(new Font("Tahoma", Font.BOLD, 36));
        
        // I-set yung color - yung assigned color parameter
        valueLabel.setForeground(color);
        
        // I-set to centered
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Create label component - yung description
        JLabel labelComponent = new JLabel(label);
        
        // I-set yung font - plain, size 14
        labelComponent.setFont(new Font("Tahoma", Font.PLAIN, 14));
        
        // I-set yung color - dark caviar
        labelComponent.setForeground(Colors.CAVIAR);
        
        // I-set to centered
        labelComponent.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Add components to card
        // Value sa center (big), label sa bottom
        card.add(valueLabel, BorderLayout.CENTER);
        card.add(labelComponent, BorderLayout.SOUTH);
        
        return card;
    }
}
