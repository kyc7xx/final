package sis.ui;

import sis.components.CustomScrollBar;
import sis.utils.Colors;
import javax.swing.*;
import java.awt.*;

// Okay guys, ito yung Dashboard class - yung main content area natin
// Dito natin idi-display yung different forms (Home, Students, Staff, Reports)
// Gumagamit tayo ng CardLayout para mag-switch between forms
public class Dashboard extends JPanel {
    // Private fields
    private JPanel contentPanel;  // Yung panel na mag-hohold ng forms
    private CardLayout cardLayout; // Yung layout manager para mag-switch ng views
    
    // Constructor - mag-initialize ng dashboard
    public Dashboard() {
        // I-set yung layout to BorderLayout
        // Kasi isang malaking content area lang naman to
        setLayout(new BorderLayout());
        
        // I-set yung background color
        setBackground(Colors.VAPOROUS_GRAY);
        
        // Tawagin yung initComponents para mag-setup
        initComponents();
    }
    
    // Method para i-initialize yung components
    private void initComponents() {
        // STEP 1: Create CardLayout
        // Ito yung layout na parang deck of cards
        // Isa lang yung visible at a time, pero pwede mo i-switch
        cardLayout = new CardLayout();
        
        // STEP 2: Create content panel
        // Ito yung panel na gumamit ng CardLayout
        contentPanel = new JPanel(cardLayout);
        
        // I-set yung background
        contentPanel.setBackground(Colors.VAPOROUS_GRAY);
        
        // STEP 3: Add scrolling capability
        // I-wrap yung content panel sa JScrollPane
        // Para kung sobrang haba ng form, pwede mag-scroll
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        
        // I-remove yung default border - para clean
        scrollPane.setBorder(null);
        
        // I-set yung custom scrollbar natin
        scrollPane.setVerticalScrollBar(new CustomScrollBar());
        
        // I-set yung scroll speed - 16 pixels per unit
        // Para smooth yung scrolling
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        // STEP 4: Add sa dashboard
        // I-add yung scroll pane sa center ng dashboard
        add(scrollPane, BorderLayout.CENTER);
    }
    
    // Public method para mag-add ng form sa dashboard
    // Parameters: name - yung identifier, form - yung actual JPanel
    public void addForm(String name, JPanel form) {
        // I-add yung form sa content panel gamit yung name as identifier
        // Parang registry siya - kada name may corresponding form
        contentPanel.add(form, name);
    }
    
    // Public method para i-display yung specific form
    // Parameter: name - yung name ng form na gusto mong ipakita
    public void showForm(String name) {
        // I-show yung form gamit ang CardLayout
        // Yung show method ng CardLayout automatically hides other cards
        // At ipapakita lang yung specified name
        cardLayout.show(contentPanel, name);
    }
}
