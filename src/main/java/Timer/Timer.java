/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Timer;

import Timer.UI.TimerWindow;

/**
 *
 * @author ACER
 */
public class Timer {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        
        java.awt.EventQueue.invokeLater(() -> new TimerWindow().setVisible(true)); 
        // I feel like this is a lot more verbose.... (from what I remember in practice class)
    }
}
