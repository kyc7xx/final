package sis.ui;

import sis.forms.*;
import javax.swing.*;
import java.awt.*;

// Alright guys, ito na yung MainFrame - yung main window ng application
// Dito natin pinagsasama-sama lahat - sidebar, topbar, at dashboard
// Nag-extend siya ng JFrame kasi ito yung actual window
public class MainFrame extends JFrame {
    // Private fields - yung main components
    private SideMenu sideMenu;    // Yung left sidebar menu
    private TopBar topBar;        // Yung top bar with title
    private Dashboard dashboard;  // Yung center content area
    
    // Constructor - mag-initialize ng main frame
    public MainFrame() {
        // I-set yung title ng window
        setTitle("Student Information System");
        
        // I-set yung size - 1400px wide, 800px tall
        // Malaking window para kasya lahat ng content
        setSize(1400, 800);
        
        // I-set yung default close operation
        // EXIT_ON_CLOSE means pag nag-close ng window, mag-terminate yung program
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // I-set yung location - null means center siya sa screen
        setLocationRelativeTo(null);
        
        // Tawagin yung initComponents para mag-setup ng UI
        initComponents();
    }
    
    // Method para i-initialize lahat ng components
    private void initComponents() {
        // STEP 1: Set main layout
        // I-set yung layout to BorderLayout
        // Para organized yung positioning - left, top, center
        setLayout(new BorderLayout());
        
        // STEP 2: Create main components
        // Gumawa ng instances ng three main components
        sideMenu = new SideMenu();      // Left sidebar
        topBar = new TopBar();          // Top bar
        dashboard = new Dashboard();    // Center content
        
        // STEP 3: Add forms to dashboard
        // I-register lahat ng forms sa dashboard
        // Yung string is yung identifier, yung second parameter is yung actual form
        dashboard.addForm("Home", new HomeForm());
        dashboard.addForm("Students", new StudentForm());
        dashboard.addForm("Staff", new StaffForm());
        dashboard.addForm("Reports", new ReportForm());
        
        // STEP 4: Setup menu listener
        // I-add yung listener sa side menu
        // Pag nag-click ng menu item, tatawagan yung lambda expression na to
        sideMenu.addMenuListener(menuName -> {
            // Pag na-click yung menu, dalawang bagay mangyayari:
            
            // 1. I-show yung corresponding form sa dashboard
            dashboard.showForm(menuName);
            
            // 2. I-update yung title sa top bar
            topBar.setTitle(menuName);
        });
        
        // STEP 5: Arrange components
        // Gumawa ng main panel para sa right side (top bar + dashboard)
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // I-add yung top bar sa NORTH
        mainPanel.add(topBar, BorderLayout.NORTH);
        
        // I-add yung dashboard sa CENTER
        mainPanel.add(dashboard, BorderLayout.CENTER);
        
        // STEP 6: Add to frame
        // I-add yung side menu sa left (WEST)
        add(sideMenu, BorderLayout.WEST);
        
        // I-add yung main panel sa center/right
        add(mainPanel, BorderLayout.CENTER);
    }
}
