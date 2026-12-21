/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.user;

/**
 *
 * @author ARTHES
 */
public class Pengguna {
    private String idUser;
    private String nama;
    private String email;
    private String password;
    private boolean diblokir;
    private boolean prosesResetPassword;
    
    public Pengguna(String idUser, String nama, String email, String password) {
        this.idUser = idUser;
        this.nama = nama;
        this.email = email;
        this.password = password;
        this.diblokir = false;
        this.prosesResetPassword = false;
    }
    
    public String getIdUser(){
        return this.idUser;
    }
    
    public String getNama() {
        return this.nama;
    }
    
    public String getEmail(){
        return email;
    }
    
    public String getPassword(){
        return password;
    }
    
    public boolean getDiblokir(){
        return diblokir;
    }
    
    public boolean getProsesResetPassword(){
        return prosesResetPassword;
    }
    
    public void setPassword(String password){
        this.password = password;
    }
    
    public void setDiblokir(boolean diblokir){
        this.diblokir = diblokir;
    }
    
    public void setProsesResetPassword(boolean prosesResetPassword){
        this.prosesResetPassword = prosesResetPassword;
    }
}
