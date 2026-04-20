/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.campusapp;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;


public class CampusApp {

    public static void main(String[] args) {
     try {
            // Apply the modern theme
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Failed to initialize LaF");
        }

        // Launch your Frame
        java.awt.EventQueue.invokeLater(() -> {
            new General().setVisible(true);
        }
        );
    }
}
