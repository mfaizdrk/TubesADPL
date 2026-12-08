/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia;

import com.mycompany.performia.view.Login;


// AFTER SOLID
/**
 *
 * @author faizd
 */
public class Main {
    public static void main(String[] args){
        Performia.initDummyData();

        java.awt.EventQueue.invokeLater(() -> {new Login().setVisible(true);}
        );
    }
}
