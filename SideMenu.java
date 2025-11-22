package sis.ui;

import sis.utils.Colors;
import sis.utils.MenuListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

// Okay guys, ito yung SideMenu class - yung left sidebar navigation
// Dito makikita yung menu items (Home, Students, Staff, Reports)
// May hover effects at selection highlighting
public class SideMenu extends JPanel {
    // Private fields
    private List<MenuListener> listeners = new ArrayList<>();  // List ng listeners para sa menu clicks
    private List<JPanel> menuItems = new ArrayList<>();        // List ng menu item panels
    private int selectedIndex = 0;                             // Currently selected menu index
    private JLabel activeLabel = null;                         // Currently active label (bold)

    // Constructor - mag-initialize ng side menu
    public SideMenu() {
        // I-set yung layout to BorderLayout
        // Kasi may logo sa top, menu items sa center
        setLayout(new BorderLayout());
        
        // I-set yung background to mulberry (dark reddish purple)
        setBackground(Colors.MULBERRY);
        
        // I-set yung preferred width to 250 pixels
        // Height is 0 kasi mag-aautomatically expand based sa content
        setPreferredSize(new Dimension(250, 0));
        
        // Initialize components
        initComponents();
    }

    // Method para i-setup yung components
    private void initComponents() {
        // STEP 1: Create logo panel
        // Ito yung panel sa top kung saan yung "SIS" logo
        JPanel logoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        
        // I-set yung background to match sidebar
        logoPanel.setBackground(Colors.MULBERRY);

        // Create logo label
        JLabel logoLabel = new JLabel("SIS");
        
        // I-set yung font - bold, size 28
        // Malaki para prominent
        logoLabel.setFont(new Font("Tahoma", Font.BOLD, 28));
        
        // I-set yung color to white
        logoLabel.setForeground(Color.WHITE);
        
        // I-add sa logo panel
        logoPanel.add(logoLabel);

        // STEP 2: Create menu panel
        // Ito yung panel na mag-hohold ng menu items
        JPanel menuPanel = new JPanel();
        
        // I-set yung layout to BoxLayout - vertical stacking
        menuPanel.setLayout(new BoxLayout(menuPanel, BoxLayout.Y_AXIS));
        
        // I-set yung background
        menuPanel.setBackground(Colors.MULBERRY);
        
        // I-add padding sa top - 20 pixels
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));

        // STEP 3: Create menu items
        // Array ng menu names
        String[] menus = {"Home", "Students", "Staff", "Reports"};

        // Loop through each menu name
        for (int i = 0; i < menus.length; i++) {
            // Gumawa ng menu item panel
            JPanel item = createMenuItem(menus[i], i);
            
            // I-save sa list
            menuItems.add(item);
            
            // I-add sa menu panel
            menuPanel.add(item);
            
            // I-add spacing between items - 5 pixels
            menuPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        }

        // STEP 4: Add panels to sidebar
        // I-add yung logo panel sa top (NORTH)
        add(logoPanel, BorderLayout.NORTH);
        
        // I-add yung menu panel sa center
        add(menuPanel, BorderLayout.CENTER);

        // STEP 5: Select first menu item by default
        // Para may default selection pag bumukas yung app
        selectMenuItem(0);
    }

    // Method para gumawa ng individual menu item
    // Parameters: menuName - yung text, index - yung position sa list
    private JPanel createMenuItem(String menuName, int index) {
        // Create panel for menu item
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 30, 15));
        
        // I-set yung background
        item.setBackground(Colors.MULBERRY);
        
        // I-set yung max size - fixed width, fixed height
        item.setMaximumSize(new Dimension(250, 50));
        
        // I-set yung cursor to hand - para alam ng user na clickable
        item.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Create label for menu name
        JLabel nameLabel = new JLabel(menuName);
        
        // I-set yung font - plain, size 15
        nameLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        
        // I-set yung color to white
        nameLabel.setForeground(Color.WHITE);
        
        // I-add sa panel
        item.add(nameLabel);

        // Add mouse listener para sa interactions
        item.addMouseListener(new MouseAdapter() {
            // Mouse clicked event - pag nag-click
            @Override
            public void mouseClicked(MouseEvent e) {
                // I-select yung menu item
                selectMenuItem(index);
                
                // I-set as active label (bold)
                setActiveLabel(nameLabel);
                
                // I-notify yung listeners na may na-select
                notifyListeners(menuName);
            }

            // Mouse entered event - pag nag-hover
            @Override
            public void mouseEntered(MouseEvent e) {
                // Kung hindi to yung currently selected, mag-highlight
                if (index != selectedIndex) {
                    item.setBackground(Colors.CHARCOAL_DARK);
                }
            }

            // Mouse exited event - pag na-leave yung hover
            @Override
            public void mouseExited(MouseEvent e) {
                // Kung hindi to yung selected, ibalik yung original color
                if (index != selectedIndex) {
                    item.setBackground(Colors.MULBERRY);
                }
            }
        });

        // Return yung created menu item
        return item;
    }

    // Method para i-select yung menu item
    private void selectMenuItem(int index) {
        // I-deselect yung current selection
        // Check muna kung valid yung current index
        if (selectedIndex >= 0 && selectedIndex < menuItems.size()) {
            // I-reset yung background sa default color
            menuItems.get(selectedIndex).setBackground(Colors.MULBERRY);
        }
        
        // I-update yung selected index
        selectedIndex = index;
        
        // I-highlight yung bagong selection
        // I-set yung background to darker charcoal
        menuItems.get(index).setBackground(Colors.CHARCOAL);
    }

    // Method para i-set yung active label (bold font)
    private void setActiveLabel(JLabel label) {
        // Kung may previous active label, i-reset to plain
        if (activeLabel != null) {
            activeLabel.setFont(new Font("Tahoma", Font.PLAIN, 15));
        }
        
        // I-set yung bagong label to bold
        label.setFont(new Font("Tahoma", Font.BOLD, 15));
        
        // I-update yung active label reference
        activeLabel = label;
    }

    // Public method para mag-add ng menu listener
    // Ito yung tatawagin from MainFrame para mag-listen sa menu clicks
    public void addMenuListener(MenuListener listener) {
        // I-add yung listener sa list
        listeners.add(listener);
    }

    // Private method para i-notify lahat ng listeners
    private void notifyListeners(String menuName) {
        // Loop through all listeners
        for (MenuListener listener : listeners) {
            // Tawagin yung onMenuSelected method ng each listener
            listener.onMenuSelected(menuName);
        }
    }
}
