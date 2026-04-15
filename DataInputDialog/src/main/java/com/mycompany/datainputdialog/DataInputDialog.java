/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.datainputdialog;
  import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 *
 * @author lab_services_student
 */
public class DataInputDialog {

    public static void main(String[] args) {
      
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException e) {
            
        }

        int response = JOptionPane.showConfirmDialog(
            null, 
            "A data input error has occurred. Continue?", 
            "Data input error", 
            JOptionPane.YES_NO_OPTION, 
            JOptionPane.ERROR_MESSAGE
        );

      
        if (response == JOptionPane.YES_OPTION) {
            System.out.println("User chose: Yes");
        } else {
            System.out.println("User chose: No");
        }
        
       
        System.exit(0);
    }
}
    
