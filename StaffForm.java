package sis.forms;

import sis.components.*;
import sis.utils.Colors;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

// Guys, ito yung StaffForm - yung Staff management page
// Dito pwede mag-view at mag-search ng staff records
// Similar sa StudentForm pero read-only lang, walang add/edit/delete
public class StaffForm extends JPanel {
    // Private fields
    private CustomTable table;              // Yung table para display ng staff
    private DefaultTableModel tableModel;   // Yung model ng table (data container)
    private JTextField searchField;         // Text field para sa search
    
    // In-memory storage ng staff data
    private List<Object[]> staffData = new ArrayList<>();

    // Constructor - mag-initialize ng staff form
    public StaffForm() {
        // I-set yung layout to BorderLayout
        setLayout(new BorderLayout());
        
        // I-set yung background
        setBackground(Colors.VAPOROUS_GRAY);
        
        // I-add padding - 30 pixels all around
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        
        // Initialize components
        initComponents();
    }

    // Method para i-setup yung components
    private void initComponents() {
        // STEP 1: Create main panel
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setOpaque(false);

        // STEP 2: Create top panel with search controls
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        topPanel.setOpaque(false);

        // Create search field
        searchField = new JTextField(20);
        searchField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        searchField.setForeground(Colors.CAVIAR);

        // Create search button
        CustomButton searchButton = new CustomButton("Search");
        searchButton.setPreferredSize(new Dimension(100, 35));
        
        // I-add action listener - tatawagin yung searchStaff method
        searchButton.addActionListener(e -> searchStaff());
        searchButton.setFont(new Font("Tahoma", Font.PLAIN, 14));

        // Create refresh button
        CustomButton refreshButton = new CustomButton("Refresh");
        refreshButton.setPreferredSize(new Dimension(100, 35));
        
        // I-add action listener - tatawagin yung refreshTable method
        refreshButton.addActionListener(e -> refreshTable());
        refreshButton.setFont(new Font("Tahoma", Font.PLAIN, 14));

        // Add controls to top panel
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(refreshButton);

        // STEP 3: Create table panel
        RoundPanel tablePanel = createTablePanel();

        // STEP 4: Add panels to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        // STEP 5: Add main panel to form
        add(mainPanel, BorderLayout.CENTER);
    }

    // Method para gumawa ng table panel
    private RoundPanel createTablePanel() {
        // Create rounded panel
        RoundPanel panel = new RoundPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create title
        JLabel title = new JLabel("Staff List");
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        title.setForeground(Colors.CAVIAR);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Define column names
        String[] columns = {"Name", "Email", "Phone", "Department", "Status"};
        
        // Create table model
        // Override isCellEditable para hindi pwedeng i-edit directly sa table
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;  // All cells are non-editable
            }
        };

        // Create custom table
        table = new CustomTable();
        table.setModel(tableModel);

        // Create scroll pane para sa table
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBar(new CustomScrollBar());

        // Add components to panel
        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Load sample data
        loadSampleData();

        return panel;
    }

    // Method para mag-load ng sample staff data
    private void loadSampleData() {
        // Clear existing data muna
        staffData.clear();
        
        // Add sample staff records
        // Format: Name, Email, Phone, Department, Status
        staffData.add(new Object[]{"Liza Shin", "shinliza@gmail.com", "0924-122-4567", "COECS", "On Leave"});
        staffData.add(new Object[]{"Angela Bernardo", "angebernardo@gmail.com", "0989-012-4617", "CBEE", "Active"});
        staffData.add(new Object[]{"Sofia Lim", "sofielim45@gmail.com", "0999-887-5615", "CAS", "Active"});
        staffData.add(new Object[]{"Kevin Flojo", "flojokev77@gmail.com", "0966-123-7890", "CASTECH", "Active"});
        staffData.add(new Object[]{"Rhea De Leon", "leonderhea32@gmail.com", "0909-412-0405", "COECS", "Retired"});
        staffData.add(new Object[]{"Mark Campos", "markcampos21@gmail.com", "0944-562-3461", "COECS", "Active"});

        // Refresh table display
        refreshTable();
    }

    // Method para mag-search ng staff
    private void searchStaff() {
        // Get search keyword
        String keyword = searchField.getText().trim().toLowerCase();
        
        // Clear table
        tableModel.setRowCount(0);

        // Loop through staff data
        for (Object[] row : staffData) {
            // Loop through each cell in the row
            for (Object cell : row) {
                // Check kung contains yung keyword
                // Case-insensitive search
                if (cell != null && cell.toString().toLowerCase().contains(keyword)) {
                    // Kung nakita, add sa table at break na
                    tableModel.addRow(row);
                    break;  // No need to check other cells
                }
            }
        }
    }

    // Method para i-refresh yung table (show all data)
    private void refreshTable() {
        // Clear search field
        searchField.setText("");
        
        // Clear table
        tableModel.setRowCount(0);
        
        // Add all staff data back to table
        for (Object[] row : staffData) {
            tableModel.addRow(row);
        }
    }
}
