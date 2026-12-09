/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.user;

/**
 *
 * @author ARTHES
 */
public class Karyawan extends Pengguna{
    private String divisi;
    private int totalXP;
  
    public Karyawan(String idUser, String nama, String email, String password, String divisi, int totalXP) {
        super(idUser, nama, email, password);
        this.divisi = divisi;
        this.totalXP = totalXP;   
    }

    
    public void tambahXP(int poin){
        totalXP += poin;
    }

    public int getTotalXP(){
        return totalXP;
    }
    
    public String getDivisi(){
        return divisi;
    }
    
    public void setTotalXP(int totalXP){
        this.totalXP = totalXP;
    }

}
