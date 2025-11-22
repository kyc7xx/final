package sis.components;

import sis.utils.Colors;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

// Okay guys, CustomTable class natin ito
// Ginagamit natin to para gumawa ng styled tables sa system
// Yung default JTable kasi plain lang, walang personality
public class CustomTable extends JTable {
    
    // Constructor - walang parameter, default lang
    public CustomTable() {
        // I-call yung parent constructor ng JTable
        super();
        
        // Tapos tawagin agad yung customizeTable method
        // Doon natin gagawin lahat ng styling
        customizeTable();
    }
    
    // Ito yung method kung saan lahat ng customization nangyayari
    private void customizeTable() {
        // STEP 1: Set table font
        // I-set yung font ng table cells - Tahoma, plain, size 13
        setFont(new Font("Tahoma", Font.PLAIN, 13));
        
        // STEP 2: Set row height
        // I-set yung height ng each row to 40 pixels
        // Para hindi masikip yung data, may breathing room
        setRowHeight(40);
        
        // STEP 3: Hide grid lines
        // I-set to false para walang visible na grid lines
        // Para mas clean at modern yung look
        setShowGrid(false);
        
        // STEP 4: Remove cell spacing
        // I-set to 0,0 para walang gap between cells
        setIntercellSpacing(new Dimension(0, 0));
        
        // STEP 5: Set selection colors
        // I-set yung background color pag nag-select ng row - light gray
        setSelectionBackground(Colors.LIGHT_GRAY);
        
        // I-set yung text color ng selected row - dark charcoal
        setSelectionForeground(Colors.CHARCOAL_DARK);
        
        // STEP 6: Customize table header
        // Kunin yung table header object
        JTableHeader header = getTableHeader();
        
        // I-set yung font ng header - Tahoma, bold, size 13
        // Bold para distinguished siya from regular cells
        header.setFont(new Font("Tahoma", Font.BOLD, 13));
        
        // I-set yung background ng header - charcoal gray
        header.setBackground(Colors.CHARCOAL);
        
        // I-set yung text color ng header - dark charcoal
        header.setForeground(Colors.CHARCOAL_DARK);
        
        // I-set yung height ng header - 45 pixels
        // Medyo mataas para prominent siya
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 45));
        
        // STEP 7: Custom cell renderer
        // Ito yung mag-coconcontrol kung paano i-render yung each cell
        setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            // Override yung getTableCellRendererComponent method
            // Ito yung tatawagin para sa bawat cell na ire-render
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                
                // I-call muna yung parent method para ma-setup yung basic rendering
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                // Kung hindi selected yung row, mag-apply ng alternating colors
                if (!isSelected) {
                    // Check kung even or odd yung row number
                    // Even rows - white background
                    // Odd rows - light gray background
                    // Para may alternating stripe effect - mas readable
                    c.setBackground(row % 2 == 0 ? Color.WHITE : Colors.LIGHT_GRAY);
                }
                
                // I-set yung text color to caviar (dark color)
                setForeground(Colors.CAVIAR);
                
                // I-set yung border ng cell - empty border with padding
                // 5 pixels top/bottom, 10 pixels left/right
                // Para hindi dumikit yung text sa cell borders
                setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                
                // I-return yung component
                return c;
            }
        });
    }
}
