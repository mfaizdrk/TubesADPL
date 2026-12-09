/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.user;

/**
 *
 * @author faizd
 */
public class Manajer extends Pengguna{
    private String divisi;
    
    public Manajer(String idUser, String nama, String email, String password, String divisi){
        super(idUser, nama, email, password);
        this.divisi = divisi;
    }
    
    public String getDivisi(){
        return divisi;
    }
}
