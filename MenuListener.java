package sis.utils;

// Guys, ito yung MenuListener interface natin
// Ito yung contract para sa lahat ng classes na gustong mag-listen sa menu clicks
// Parang event handler siya specifically for menu selections
public interface MenuListener {
    // Single method lang - tatawagin to kapag may na-select na menu item
    // Parameter: menuName - yung name ng menu na na-click (e.g., "Home", "Students")
    void onMenuSelected(String menuName);
}
