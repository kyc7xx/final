package sis.ui;

import sis.utils.Colors;
import javax.swing.*;
import java.awt.*;

// Okay guys, ito yung TopBar class - yung horizontal bar sa top ng dashboard
// Dito makikita yung current page title at yung user profile info
// Simple lang to pero important for navigation awareness
public class TopBar extends JPanel {
    // Private field - yung label para sa page title
    private JLabel titleLabel;

    // Constructor - mag-initialize ng top bar
    public TopBar() {
        // I-set yung layout to BorderLayout
        // Kasi may title sa left, user profile sa right
        setLayout(new BorderLayout());
        
        // I-set yung background to white - para distinct from dashboard
        setBackground(Color.WHITE);
        
        // I-set yung preferred height to 60 pixels
        // Width is 0 kasi mag-stretch naman siya horizontally
        setPreferredSize(new Dimension(0, 60));
        
        // I-add border sa bottom - 1 pixel thick line
        // Para may separator between top bar at content
        setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Colors.BORDER_NEUTRAL));
        
        // Initialize components
        initComponents();
    }

    // Method para i-setup yung components
    private void initComponents() {
        // STEP 1: Create title label
        // Ito yung mag-didisplay ng current page name
        titleLabel = new JLabel("Dashboard");
        
        // I-set yung font - bold, size 16
        // Bold para emphasized
        titleLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        
        // I-set yung text color - dark caviar
        titleLabel.setForeground(Colors.CAVIAR);
        
        // I-add left padding - 30 pixels
        // Para hindi dumikit sa edge ng screen
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));

        // STEP 2: Create user profile component
        // Ito yung panel sa right side na may user info
        UserProfile userProfile = new UserProfile();

        // STEP 3: Add components to top bar
        // I-add yung title sa left side (WEST)
        add(titleLabel, BorderLayout.WEST);
        
        // I-add yung user profile sa right side (EAST)
        add(userProfile, BorderLayout.EAST);
    }

    // Public method para mag-update ng title
    // Tatawagin to from MainFrame pag nag-switch ng page
    public void setTitle(String title) {
        // Simple lang - i-update yung text ng label
        titleLabel.setText(title);
    }
}
