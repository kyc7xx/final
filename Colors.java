package sis.utils;

import java.awt.Color;

// Okay guys, ito yung Colors utility class natin
// Dito natin naka-store lahat ng color constants para sa buong system
// Para consistent yung colors at madali lang i-maintain
public class Colors {

    // PRIMARY COLORS - Yung main colors na ginagamit natin
    
    // Charcoal - dark gray, ginagamit for buttons at important elements
    public static final Color CHARCOAL = new Color(60, 60, 60);
    
    // Dark Charcoal - mas madilim na version, for shadows at emphasis
    public static final Color CHARCOAL_DARK = new Color(40, 40, 40);
    
    // Light Charcoal - lighter version, for subtle elements
    public static final Color CHARCOAL_LIGHT = new Color(100, 100, 100);

    // BACKGROUND COLORS - Para sa mga background ng panels at forms
    
    // Vaporous Gray - soft gray, main background ng dashboard
    public static final Color VAPOROUS_GRAY = new Color(230, 224, 218);
    
    // Mulberry - dark reddish purple, ginagamit for sidebar
    public static final Color MULBERRY = new Color(114, 56, 61);
    
    // White - plain white, for cards at clean backgrounds
    public static final Color WHITE = Color.WHITE;
    
    // Light Gray - very light gray, for alternating rows
    public static final Color LIGHT_GRAY = new Color(245, 245, 245);
    
    // Accent Gray - another light gray variant
    public static final Color ACCENT_GRAY = new Color(240, 240, 240);

    // TEXT COLORS - Para sa lahat ng text elements
    
    // Caviar Black - almost black, main text color
    public static final Color CAVIAR = new Color(44, 43, 44);
    
    // White text - for text on dark backgrounds
    public static final Color TEXT_WHITE = Color.WHITE;
    
    // Blue - for info indicators
    public static final Color BLUE = new Color(73, 118, 186);
    
    // Green - for success messages at positive indicators
    public static final Color GREEN = new Color(19, 134, 54);
    
    // Yellow - for warnings
    public static final Color YELLOW = new Color(255, 188, 17);
    
    // Red - for errors at danger indicators
    public static final Color RED = new Color(201, 20, 50);

    // BORDER COLORS - Para sa mga borders ng components
    
    // Neutral Gray 
    public static final Color BORDER_NEUTRAL = new Color(210, 205, 200);
    
    // Light border 
    public static final Color BORDER_LIGHT = new Color(240, 240, 240);
    
    // Dark border 
    public static final Color BORDER_DARK = new Color(160, 160, 160);

    // Helper method - para kunin yung color based sa string name
    // Useful for dynamic color assignment
    public static Color getColor(String name) {
        // I-check yung name gamit switch statement
        // I-convert to uppercase para case-insensitive
        switch (name.toUpperCase()) {
            case "INFO": 
                return BLUE;        // Return blue for info
            case "SUCCESS": 
                return GREEN;       // Return green for success
            case "WARNING": 
                return YELLOW;      // Return yellow for warning
            case "DANGER": 
                return RED;         // Return red for danger
            default: 
                return CAVIAR;      // Default is caviar black
        }
    }
}
