package sis.Main;

import javax.swing.*;
import sis.ui.MainFrame;
import sis.forms.LoginForm;

// Alright guys, so ito yung Main class natin
// Ito yung entry point ng entire application
// Meaning ito yung unang tatakbo pag nag-run tayo ng program
public class Main {
    
    // Ito yung main method - required method para sa Java application
    // Pag nag-run ka ng program, ito yung unang method na tatawagin
    public static void main(String[] args) {
        
        // STEP 1: Set Look and Feel
        // So try natin i-set yung look and feel ng application
        // Yung UIManager.setLookAndFeel() is para ma-match natin yung system theme
        // Meaning kung Windows ka, mag-mukhang Windows UI
        // Kung Mac ka, mag-mukhang Mac UI
        try {
            // I-set yung system look and feel
            // Para native yung dating ng UI, hindi generic Java look
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            
        } catch (Exception e) {
            // Kung may error (rare lang naman), i-print lang natin yung stack trace
            // Para makita natin kung ano yung error sa console
            e.printStackTrace();
            // But hindi naman mag-crash yung program, mag-continue pa rin with default look
        }

        // STEP 2: Create and show login window
        // Gagamitin natin yung SwingUtilities.invokeLater
        // Ito yung proper way ng pag-run ng Swing UI code
        // I-rurun niya yung code sa Event Dispatch Thread (EDT)
        // Para thread-safe yung UI operations
        SwingUtilities.invokeLater(() -> {
            
            // STEP 2A: Create login frame
            // Gumawa tayo ng JFrame - ito yung main window para sa login
            // Yung title bar niya magiging "Student Information System - Login"
            JFrame loginFrame = new JFrame("Student Information System - Login");
            
            // I-set yung default close operation to EXIT_ON_CLOSE
            // Meaning kapag nag-close yung window, mag-exit din yung entire program
            loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
            // I-set yung size ng window - 800 pixels wide, 600 pixels tall
            // Perfect size para sa login screen
            loginFrame.setSize(800, 600);
            
            // I-set yung location to center ng screen
            // Yung null parameter means i-center niya based sa screen size
            // Hindi mo na kailangan manually i-compute yung position
            loginFrame.setLocationRelativeTo(null);

            // STEP 2B: Create login form with callback
            // Gumawa tayo ng LoginForm panel
            // Yung lambda expression () -> {...} is yung callback function
            // Ito yung mangyayari kapag successful yung login
            LoginForm loginForm = new LoginForm(() -> {
                
                // Close yung login window
                // Yung dispose() is para i-release din yung resources ng window
                loginFrame.dispose();
                
                // Create ng main application window
                // Ito na yung actual Student Information System with dashboard, forms, etc.
                MainFrame mainFrame = new MainFrame();
                
                // Show yung main application window
                // I-set to true para mag-appear yung window
                mainFrame.setVisible(true);
            });

            // STEP 2C: Add login form to frame
            // I-add yung LoginForm panel sa login frame
            // By default, naka-center na siya dahil sa GridBagLayout
            loginFrame.add(loginForm);
            
            // STEP 2D: Show login window
            // I-set to true para mag-appear yung login window
            // Ito na yung first thing na makikita ng user pag nag-run ng program
            loginFrame.setVisible(true);
        });
    }
}
