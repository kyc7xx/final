package sis.ui;

import sis.utils.Colors;
import javax.swing.*;
import java.awt.*;

// Guys, ito yung UserProfile class - yung small component sa top-right corner
// Nagdi-display ng current user name at role
// Simple lang pero adds personality sa UI
public class UserProfile extends JPanel {

    // Constructor - walang parameters
    public UserProfile() {
        // I-set yung layout to FlowLayout, aligned to right
        // 15 pixels horizontal gap, 10 pixels vertical gap
        setLayout(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        
        // I-set yung background to white - para match sa TopBar
        setBackground(Color.WHITE);
        
        // I-set yung preferred size - 300px wide, 60px tall
        // Sakto lang para sa text content
        setPreferredSize(new Dimension(300, 60));
        
        // Initialize components
        initComponents();
    }

    // Method para i-setup yung components
    private void initComponents() {
        // STEP 1: Create info panel
        // Panel na mag-hohold ng two labels (name at role)
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        
        // I-set to transparent - para makita yung background ng parent
        infoPanel.setOpaque(false);

        // STEP 2: Create name label
        // Ito yung pangalan ng logged-in user
        JLabel nameLabel = new JLabel("Admin User");
        
        // I-set yung font - bold, size 13
        // Bold kasi ito yung primary info
        nameLabel.setFont(new Font("Tahoma", Font.BOLD, 13));
        
        // I-set yung text color
        nameLabel.setForeground(Colors.CAVIAR);

        // STEP 3: Create role label
        // Ito yung role ng user (Administrator, Teacher, etc.)
        JLabel roleLabel = new JLabel("Administrator");
        
        // I-set yung font - plain, size 11
        // Smaller at plain lang kasi secondary info lang
        roleLabel.setFont(new Font("Tahoma", Font.PLAIN, 11));
        
        // I-set yung text color
        roleLabel.setForeground(Colors.CAVIAR);

        // STEP 4: Add labels to info panel
        infoPanel.add(nameLabel);
        infoPanel.add(roleLabel);

        // STEP 5: Add info panel to user profile
        add(infoPanel);
    }
}
