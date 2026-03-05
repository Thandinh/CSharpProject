/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.UIManager;
import view.LoginJDialog;


/**
 *
 * @author Asus
 */
public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            new LoginJDialog(null, true).setVisible(true);

        } catch (Exception e) {
            System.out.println("Không thể cài đặt giao diện!");
        }
    }
}
