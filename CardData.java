package sis.models;

import java.awt.Color;

// Alright guys, so ito yung CardData model class natin
// Ginagamit natin to para mag-store ng data para sa info cards
// Parang container lang siya ng information - title, value, at color
public class CardData {
    // Private fields - yung actual data na ilo-store natin
    private String title;   // Yung label ng card (e.g., "Total Students")
    private String value;   // Yung value na ipapakita (e.g., "1,245")
    private Color color;    // Yung color ng value text
    
    // Constructor - ito yung tatawagin mo para gumawa ng bagong CardData object
    // May extra parameter na 'icon' pero hindi natin ginagamit for now
    // Pwede yan i-implement later kung gusto mo ng icons sa cards
    public CardData(String title, String value, Color color, String icon) {
        // I-assign yung parameters sa instance variables
        this.title = title;
        this.value = value;
        this.color = color;
        // Note: yung icon parameter hindi natin sine-save, reserved lang for future use
    }
    
    // Getter methods - para makuha yung values
    // Public sila para accessible from other classes
    
    public String getTitle() { 
        return title; 
    }
    
    public String getValue() { 
        return value; 
    }
    
    public Color getColor() { 
        return color; 
    }
    
    // Setter methods - para mag-update ng values after creation
    // Useful kung dynamic yung data, nag-change over time
    
    public void setTitle(String title) { 
        this.title = title; 
    }
    
    public void setValue(String value) { 
        this.value = value; 
    }
    
    public void setColor(Color color) { 
        this.color = color; 
    }
}
