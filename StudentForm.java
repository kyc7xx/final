package sis.forms;

import sis.components.*;
import sis.utils.Colors;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentForm - Ito yung main form para sa student management
 * Dito tayo mag-a-add, update, delete, at view ng student records
 */
public class StudentForm extends JPanel {
    // Table components - para sa listahan ng students
    private CustomTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    
    // Input fields - dito yung mga textbox para sa student info
    private JTextField idField, nameField, emailField, phoneField, courseField;
    private JComboBox<String> statusBox; // dropdown para sa status
    
    // Storage ng data - dito nakastore yung lahat ng student records
    private List<Object[]> studentData = new ArrayList<>();
    
    /**
     * Constructor - automatic na tatawagan to pag gumawa ng StudentForm
     * Dito natin ise-setup yung layout at borders
     */
    public StudentForm() {
        setLayout(new BorderLayout()); // BorderLayout gamit natin - north, south, east, west, center
        setBackground(Colors.VAPOROUS_GRAY); // background color ng form
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30)); // padding around the form
        initComponents(); // tawagin yung method para gumawa ng components
    }
    
    /**
     * initComponents - Dito ginagawa lahat ng UI components
     * Ine-organize natin yung form, table, at search panel dito
     */
    private void initComponents() {
        // Main panel - ito yung buong container
        JPanel mainPanel = new JPanel(new BorderLayout(0, 20));
        mainPanel.setOpaque(false); // transparent background
        
        // Form panel - yung part na may input fields
        RoundPanel formPanel = createFormPanel();
        
        // Search panel - yung part na may search bar at buttons
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setOpaque(false);
        
        // Search field setup
        searchField = new JTextField(20); // 20 columns yung width
        searchField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        searchField.setForeground(Colors.CAVIAR);
        
        // Search button - pag click dito, mag-sesearch tayo
        CustomButton searchButton = new CustomButton("Search");
        searchButton.setPreferredSize(new Dimension(100, 35));
        searchButton.addActionListener(e -> searchStudent()); // arrow function para tawag sa method
        searchButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        
        // Refresh button - para ibalik yung original list
        CustomButton refreshButton = new CustomButton("Refresh");
        refreshButton.setPreferredSize(new Dimension(100, 35));
        refreshButton.addActionListener(e -> refreshTable());
        refreshButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
        
        // Add components sa search panel
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);
        
        // Table panel - yung part na may table ng students
        RoundPanel tablePanel = createTablePanel();
        
        // Top section - combined form at search panel
        JPanel topSection = new JPanel(new BorderLayout(0, 20));
        topSection.setOpaque(false);
        topSection.add(formPanel, BorderLayout.NORTH); // form nasa taas
        topSection.add(searchPanel, BorderLayout.SOUTH); // search nasa baba
        
        // Add everything sa main panel
        mainPanel.add(topSection, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER); // table naman sa gitna
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    /**
     * createFormPanel - Dito ginagawa yung form na may input fields
     * Returns yung panel na may lahat ng textboxes at buttons
     */
    private RoundPanel createFormPanel() {
        // RoundPanel - custom component with rounded corners
        RoundPanel panel = new RoundPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BorderLayout(0, 15)); // spacing 15 pixels
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // padding
        
        // Title ng form
        JLabel title = new JLabel("Student Management");
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        title.setForeground(Colors.CAVIAR);
        
        // Fields panel - GridLayout para organized yung mga fields
        // 2 rows, 3 columns, 15px spacing horizontal at vertical
        JPanel fieldsPanel = new JPanel(new GridLayout(2, 3, 15, 15));
        fieldsPanel.setOpaque(false);
        
        // Initialize lahat ng input fields
        idField = new JTextField();
        idField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        idField.setForeground(Colors.CAVIAR);
        
        nameField = new JTextField();
        nameField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        nameField.setForeground(Colors.CAVIAR);
        
        emailField = new JTextField();
        emailField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        emailField.setForeground(Colors.CAVIAR);
        
        phoneField = new JTextField();
        phoneField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        phoneField.setForeground(Colors.CAVIAR);
        
        courseField = new JTextField();
        courseField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        courseField.setForeground(Colors.CAVIAR);
        
        // Status dropdown - may 3 options
        String[] statuses = {"Active", "Inactive", "Graduated"};
        statusBox = new JComboBox<>(statuses);
        statusBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
        statusBox.setForeground(Colors.CAVIAR);
        
        // Add fields with labels sa panel
        fieldsPanel.add(createFieldPanel("Student ID:", idField));
        fieldsPanel.add(createFieldPanel("Full Name:", nameField));
        fieldsPanel.add(createFieldPanel("Email:", emailField));
        fieldsPanel.add(createFieldPanel("Phone:", phoneField));
        fieldsPanel.add(createFieldPanel("Course:", courseField));
        fieldsPanel.add(createFieldPanel("Status:", statusBox));
        
        // Buttons panel - nasa right side yung buttons
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonsPanel.setOpaque(false);
        
        // Add button - green color, for adding new student
        CustomButton addButton = new CustomButton("Add Student");
        addButton.setPreferredSize(new Dimension(120, 35));
        addButton.addActionListener(e -> addStudent());
        addButton.setBackground(Colors.GREEN);
        addButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        // Update button - yellow, for updating existing record
        CustomButton updateButton = new CustomButton("Update");
        updateButton.setPreferredSize(new Dimension(100, 35));
        updateButton.addActionListener(e -> updateStudent());
        updateButton.setBackground(Colors.YELLOW);
        updateButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        // Delete button - red, for deleting student
        CustomButton deleteButton = new CustomButton("Delete");
        deleteButton.setPreferredSize(new Dimension(100, 35));
        deleteButton.addActionListener(e -> deleteStudent());
        deleteButton.setBackground(Colors.RED);
        deleteButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        // Clear button - blue, for clearing all fields
        CustomButton clearButton = new CustomButton("Clear");
        clearButton.setPreferredSize(new Dimension(100, 35));
        clearButton.addActionListener(e -> clearFields());
        clearButton.setBackground(Colors.BLUE);
        clearButton.setFont(new Font("Tahoma", Font.BOLD, 12));
        
        // Add buttons - order matters! Right to left
        buttonsPanel.add(clearButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(addButton);
        
        // Assemble yung panel
        panel.add(title, BorderLayout.NORTH); // title sa taas
        panel.add(fieldsPanel, BorderLayout.CENTER); // fields sa gitna
        panel.add(buttonsPanel, BorderLayout.SOUTH); // buttons sa baba
        
        return panel;
    }
    
    /**
     * createFieldPanel - Helper method para gumawa ng label + component pair
     * @param label - yung text ng label
     * @param component - yung input field or combobox
     */
    private JPanel createFieldPanel(String label, JComponent component) {
        JPanel panel = new JPanel(new BorderLayout(0, 5)); // 5px spacing between label at field
        panel.setOpaque(false);
        
        // Label component
        JLabel labelComponent = new JLabel(label);
        labelComponent.setFont(new Font("Tahoma", Font.PLAIN, 12));
        labelComponent.setForeground(Colors.CAVIAR);
        
        panel.add(labelComponent, BorderLayout.NORTH); // label sa taas
        panel.add(component, BorderLayout.CENTER); // field sa baba
        
        return panel;
    }
    
    /**
     * createTablePanel - Dito ginagawa yung table ng students
     * Returns panel na may scrollable table
     */
    private RoundPanel createTablePanel() {
        RoundPanel panel = new RoundPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title ng table
        JLabel title = new JLabel("Student List");
        title.setFont(new Font("Tahoma", Font.BOLD, 18));
        title.setForeground(Colors.CAVIAR);
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Column names ng table
        String[] columns = {"ID", "Name", "Email", "Phone", "Course", "Status"};
        
        // Table model - ito yung data structure ng table
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // hindi editable yung cells, kailangan through form lang
            }
        };
        
        // Create table with custom styling
        table = new CustomTable();
        table.setModel(tableModel);
        
        // Selection listener - pag may pinindot sa table, mag-loload sa form
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                loadStudentToForm(table.getSelectedRow());
            }
        });
        
        // Scroll pane - para scrollable yung table
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(null);
        scrollPane.setVerticalScrollBar(new CustomScrollBar()); // custom scrollbar design
        
        panel.add(title, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        // Load sample data automatically
        loadSampleData();
        
        return panel;
    }
    
    /**
     * loadSampleData - Ito yung dummy data natin for testing
     * Normally, galing database to pero for demo purposes, hardcoded muna
     */
    private void loadSampleData() {
        studentData.clear(); // clear muna kung may laman
        
        // Add sample students
        studentData.add(new Object[]{"C2025184921", "Dos Deleon", "dospordos@gmail.com", "0989-788-9120", "Civil Engineering", "Inactive"});
        studentData.add(new Object[]{"C2025557803", "Cruz Alcantara", "alcantaracruz@gmail.com", "0976-903-2415", "Food Technology", "Active"});
        studentData.add(new Object[]{"C2025902174", "Kurt Salas", "kurtsalas@gmail.com", "0955-678-0354", "Aircraft Maintenance", "Inactive"});
        studentData.add(new Object[]{"C2025331689", "Brice Salazar", "salazarbri@gmail.com", "0911-223-4565", "Information Technology", "Active"});
        studentData.add(new Object[]{"C2025749210", "Hanmi Aguas", "hanmiaguas@gmail.com", "0998-567-1234", "Aircraft Engineering", "Graduated"});
        studentData.add(new Object[]{"C2025628537", "John Estrada", "estradajohn@gmail.com", "0955-678-1245", "Criminology", "Active"});
        studentData.add(new Object[]{"C2025184921", "Leo Pineda", "leopineda76@gmail.com", "0990-807-8564", "Psychology", "Active"});
        
        refreshTable(); // display sa table
    }
    
    /**
     * loadStudentToForm - Pag nag-click sa table row, mag-loload yung data sa form
     * @param row - yung index ng row na pinili
     */
    private void loadStudentToForm(int row) {
        idField.setText(tableModel.getValueAt(row, 0).toString());
        nameField.setText(tableModel.getValueAt(row, 1).toString());
        emailField.setText(tableModel.getValueAt(row, 2).toString());
        phoneField.setText(tableModel.getValueAt(row, 3).toString());
        courseField.setText(tableModel.getValueAt(row, 4).toString());
        statusBox.setSelectedItem(tableModel.getValueAt(row, 5).toString());
    }
    
    /**
     * addStudent - Method para mag-add ng new student
     * Iche-check muna if valid yung inputs bago i-add
     */
    private void addStudent() {
        if (validateFields()) { // check muna if complete yung fields
            // Create new student array with form data
            Object[] newStudent = {
                idField.getText(),
                nameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                courseField.getText(),
                statusBox.getSelectedItem().toString()
            };
            
            studentData.add(newStudent); // add sa list
            tableModel.addRow(newStudent); // add sa table display
            clearFields(); // clear yung form after
            JOptionPane.showMessageDialog(this, "Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * updateStudent - Method para i-update yung existing student record
     * Kailangan may selected row sa table
     */
    private void updateStudent() {
        int selectedRow = table.getSelectedRow();
        
        // Check if may selected row
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to update!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (validateFields()) {
            // Create updated student array
            Object[] updatedStudent = {
                idField.getText(),
                nameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                courseField.getText(),
                statusBox.getSelectedItem().toString()
            };
            
            studentData.set(selectedRow, updatedStudent); // update sa list
            
            // Update each cell sa table
            for (int i = 0; i < updatedStudent.length; i++) {
                tableModel.setValueAt(updatedStudent[i], selectedRow, i);
            }
            
            clearFields();
            JOptionPane.showMessageDialog(this, "Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * deleteStudent - Method para mag-delete ng student
     * May confirmation dialog bago mag-delete
     */
    private void deleteStudent() {
        int selectedRow = table.getSelectedRow();
        
        // Check if may selected
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a student to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Confirmation dialog - para hindi accidental delete
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this student?", 
                                                     "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            studentData.remove(selectedRow); // remove sa list
            tableModel.removeRow(selectedRow); // remove sa table
            clearFields();
            JOptionPane.showMessageDialog(this, "Student deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * searchStudent - Method para mag-search ng student
     * Pwede search by any field - ID, name, email, etc.
     */
    private void searchStudent() {
        String keyword = searchField.getText().trim().toLowerCase(); // kunin yung search text
        
        tableModel.setRowCount(0); // clear muna yung table
        
        // Loop through lahat ng students
        for (Object[] row : studentData) {
            // Check each field kung may match sa keyword
            for (Object cell : row) {
                if (cell != null && cell.toString().toLowerCase().contains(keyword)) {
                    tableModel.addRow(row); // add sa table kung may match
                    break; // stop checking other fields na
                }
            }
        }
    }
    
    /**
     * refreshTable - I-refresh yung table, ibalik sa original list
     * Clear din yung search field
     */
    private void refreshTable() {
        searchField.setText(""); // clear search field
        tableModel.setRowCount(0); // clear table
        
        // Display all students ulit
        for (Object[] row : studentData) {
            tableModel.addRow(row);
        }
    }
    
    /**
     * clearFields - I-clear lahat ng input fields
     * Clear din yung selection sa table
     */
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        courseField.setText("");
        statusBox.setSelectedIndex(0); // back to first option
        table.clearSelection(); // remove selection
    }
    
    /**
     * validateFields - Check if complete yung mga required fields
     * @return true if complete, false if may kulang
     */
    private boolean validateFields() {
        // Check if may empty field
        if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty() ||
            emailField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty() ||
            courseField.getText().trim().isEmpty()) {
            
            JOptionPane.showMessageDialog(this, "Please fill in all fields!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }
}
