package sis.forms;

import sis.components.RoundPanel;
import sis.utils.Colors;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * HomeForm - Ito yung dashboard/home page ng system
 * Makikita dito yung overview ng institution - statistics, charts, etc.
 */
public class HomeForm extends JPanel {
    private JLabel timeLabel; // Label para sa real-time clock

    /**
     * Constructor - Setup ng home form
     */
    public HomeForm() {
        setLayout(new BorderLayout(20, 20)); // 20px spacing
        setBackground(Colors.VAPOROUS_GRAY);
        setBorder(new EmptyBorder(30, 30, 30, 30)); // padding around
        initComponents(); // create UI components
        startClock(); // start yung real-time clock
    }

    /**
     * initComponents - Gumawa ng lahat ng UI elements
     */
    private void initComponents() {
        JPanel headerPanel = createHeaderPanel(); // top part - welcome message
        JPanel topCardsPanel = createTopCardsPanel(); // middle - statistics cards
        JPanel bottomPanel = createBottomPanel(); // bottom - charts and additional info
        
        // Add sa main form
        add(headerPanel, BorderLayout.NORTH);
        add(topCardsPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * createHeaderPanel - Yung header with welcome message at clock
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(0, 0, 20, 0));

        // Welcome panel - left side
        JPanel welcomePanel = new JPanel(new GridLayout(2, 1, 0, 5));
        welcomePanel.setOpaque(false);

        // Main welcome text
        JLabel welcome = new JLabel("Welcome Back, Admin!");
        welcome.setFont(new Font("Tahoma", Font.BOLD, 28));
        welcome.setForeground(Colors.CAVIAR);

        // Subtitle
        JLabel subtitle = new JLabel("Here's what's happening with your institution today");
        subtitle.setFont(new Font("Tahoma", Font.PLAIN, 14));
        subtitle.setForeground(Colors.CAVIAR);

        welcomePanel.add(welcome);
        welcomePanel.add(subtitle);

        // Time label - right side, mag-uupdate every second
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Tahoma", Font.BOLD, 16));
        timeLabel.setForeground(Colors.CAVIAR);

        panel.add(welcomePanel, BorderLayout.WEST);
        panel.add(timeLabel, BorderLayout.EAST);

        return panel;
    }

    /**
     * createTopCardsPanel - Yung statistics cards sa taas
     * 4 cards: Total Students, Staff, Courses, Dropout Rate
     */
    private JPanel createTopCardsPanel() {
        // Grid layout - 1 row, 4 columns
        JPanel grid = new JPanel(new GridLayout(1, 4, 10, 0));
        grid.setOpaque(false);
        grid.setBorder(new EmptyBorder(0, 0, 10, 0));
        grid.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        // Data for each card - [title, value, color type]
        String[][] cards = {
            {"Total Students", "1,245", "INFO"},
            {"Total Staff", "87", "SUCCESS"},
            {"Courses", "24", "WARNING"},
            {"Dropout Rate", "2.18%", "DANGER"}
        };

        // Create each card
        for (String[] data : cards) {
            grid.add(createInfoCard(data[0], data[1], Colors.getColor(data[2])));
        }

        return grid;
    }

    /**
     * createInfoCard - Gumawa ng individual statistic card
     * @param label - Title ng card
     * @param value - Yung number/percentage na ilalagay
     * @param color - Color ng value text
     */
    private JPanel createInfoCard(String label, String value, Color color) {
        RoundPanel card = new RoundPanel(); // rounded corners
        card.setBackground(Color.WHITE);
        card.setLayout(new BorderLayout());
        card.setBorder(new EmptyBorder(15, 15, 15, 15));

        // Value - yung malaking number
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Tahoma", Font.BOLD, 32));
        valueLabel.setForeground(color);

        // Name - yung description
        JLabel nameLabel = new JLabel(label);
        nameLabel.setFont(new Font("Tahoma", Font.PLAIN, 13));
        nameLabel.setForeground(Colors.CAVIAR);

        // Combine sa panel
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(valueLabel);
        textPanel.add(nameLabel);

        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    /**
     * createBottomPanel - Bottom section with performance and stats
     * 2 panels: Department Performance at Quick Stats
     */
    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 20, 0)); // 2 columns
        panel.setOpaque(false);
        panel.setPreferredSize(new Dimension(0, 300));

        panel.add(createPerformancePanel()); // left panel
        panel.add(createQuickStatsPanel()); // right panel

        return panel;
    }

    /**
     * createPerformancePanel - Department performance with progress bars
     * Shows performance ng different departments
     */
    private RoundPanel createPerformancePanel() {
        RoundPanel panel = new RoundPanel();
        panel.setBackground(Color.WHITE);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS)); // vertical stacking
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setPreferredSize(new Dimension(0, 300));

        // Title
        JLabel title = new JLabel("Department Performance");
        title.setFont(new Font("Tahoma", Font.BOLD, 16));
        title.setForeground(Colors.CAVIAR);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(title);
        panel.add(Box.createVerticalStrut(15)); // spacing

        // Department data - [name, percentage]
        String[] departments = {"Computer Science", "Mathematics", "Engineering", "Business"};
        int[] values = {85, 72, 91, 68};

        // Create progress bar for each department
        for (int i = 0; i < departments.length; i++) {
            panel.add(createProgressItem(departments[i], values[i]));
            panel.add(Box.createVerticalStrut(10));
        }

        return panel;
    }

    /**
     * createProgressItem - Individual progress bar item
     * @param name - Department name
     * @param value - Percentage value (0-100)
     */
    private JPanel createProgressItem(String name, int value) {
        JPanel panel = new JPanel(new BorderLayout(10, 5));
        panel.setOpaque(false);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        // Label with department name and percentage
        JLabel label = new JLabel(name + " - " + value + "%");
        label.setFont(new Font("Tahoma", Font.PLAIN, 12));
        label.setForeground(Colors.CAVIAR);

        // Progress bar
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setValue(value);
        progressBar.setForeground(Colors.CAVIAR);
        progressBar.setBackground(Colors.LIGHT_GRAY);
        progressBar.setPreferredSize(new Dimension(0, 8));
        progressBar.setBorderPainted(false); // no border
        progressBar.setStringPainted(false); // no percentage text sa loob

        panel.add(label, BorderLayout.NORTH);
        panel.add(progressBar, BorderLayout.CENTER);

        return panel;
    }

    /**
     * createQuickStatsPanel - Quick stats panel showing average GPA
     * Simple display ng overall institution GPA
     */
    private RoundPanel createQuickStatsPanel() {
        RoundPanel panel = new RoundPanel();
        panel.setBackground(Colors.LIGHT_GRAY);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        panel.setPreferredSize(new Dimension(0, 300));

        // GPA value - malaking number
        JLabel gpaLabel = new JLabel("2.27");
        gpaLabel.setFont(new Font("Tahoma", Font.BOLD, 48));
        gpaLabel.setForeground(Colors.CAVIAR);
        gpaLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // GPA description
        JLabel gpaText = new JLabel("Average GPA");
        gpaText.setFont(new Font("Tahoma", Font.PLAIN, 14));
        gpaText.setForeground(Colors.CAVIAR);
        gpaText.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Center vertically
        panel.add(Box.createVerticalGlue());
        panel.add(gpaLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(gpaText);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    /**
     * startClock - Start ng real-time clock
     * Updates every second (1000 milliseconds)
     */
    private void startClock() {
        Timer timer = new Timer(1000, e -> {
            // Format: "Monday, Jan 01, 2024 | 12:00:00"
            String time = new SimpleDateFormat("EEEE, MMM dd, yyyy  |  HH:mm:ss").format(new Date());
            timeLabel.setText(time);
            timeLabel.setForeground(new Color(160, 82, 45)); // brown color
        });

        timer.start(); // start yung timer
    }
}
