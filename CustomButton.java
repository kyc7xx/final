package sis.components;

import sis.utils.Colors;
import javax.swing.*;
import java.awt.*;

// Okay guys, so ito yung CustomButton class natin
// Ginagamit natin to para gumawa ng standardized buttons sa buong system
// Para uniform yung look and feel ng lahat ng buttons
public class CustomButton extends JButton {
    
    // Ito yung constructor - tatawagan mo to kapag gumagawa ka ng bagong button
    // Parameter: text - yung label ng button, yung makikita mong text
    public CustomButton(String text) {
        // I-call yung parent constructor (JButton) para ma-set yung text
        super(text);
        
        // I-set yung font - Tahoma font family, plain style, size 14
        // Tahoma kasi readable at professional tignan
        setFont(new Font("Tahoma", Font.PLAIN, 14));
        
        // I-set yung text color to white - para visible sa dark background
        setForeground(Color.WHITE);
        
        // I-set yung background color to charcoal gray - dark gray color
        // Kunin yung color from Colors utility class para consistent
        setBackground(Colors.CHARCOAL);
        
        // I-disable yung focus painted - yung dotted line pag nag-focus yung button
        // Para mas clean yung appearance
        setFocusPainted(false);
        
        // I-disable din yung border painted - yung default na border ng button
        // Para gumawa tayo ng sarili nating style
        setBorderPainted(false);
        
        // I-set yung cursor to hand cursor - yung pointing finger icon
        // Para alam ng user na clickable yung button
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // I-enable yung content area filled - para makita yung background color
        setContentAreaFilled(true);
        
        // I-set to opaque - para solid yung background, walang transparency
        setOpaque(true);
    }
    
    // Ito yung helper method para mag-change ng button color
    // Pwede mo gamitin to para mag-set ng different colors - red for delete, green for add, etc.
    public void setButtonColor(Color color) {
        // Simple lang - i-set yung background sa bagong color
        setBackground(color);
    }
}
