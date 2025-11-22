package sis.models;

// Okay guys, simple lang tong MenuData class
// Ginagamit natin to para i-represent yung menu item sa sidebar
// For now, name lang yung property pero pwede pa dagdagan later
public class MenuData {
    // Private field - yung name ng menu item
    private String name;
    
    // Constructor - mag-accept ng name parameter
    public MenuData(String name) {
        // I-set yung name
        this.name = name;
    }
    
    // Getter - para makuha yung name
    public String getName() { 
        return name; 
    }
    
    // Setter - para mag-update ng name
    public void setName(String name) { 
        this.name = name; 
    }
}
