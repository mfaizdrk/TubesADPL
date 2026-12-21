/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.contract.IResetPasswordService;
import com.mycompany.performia.repository.KaryawanRepository;
import com.mycompany.performia.repository.ManagerRepository;
import com.mycompany.performia.repository.RepositoryManager;
import com.mycompany.performia.user.Pengguna;

/**
 *
 * @author Zefa
 */
public class ResetPasswordService implements IResetPasswordService{
    private KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    private ManagerRepository managerRepo = RepositoryManager.getManagerRepository();
    private Pengguna pengguna;
    
    public ResetPasswordService (Pengguna pengguna){
        this.pengguna = pengguna;
    }
    
    @Override
    public void copyPassword() {
        
    }
    
    @Override
    public String generatePassword() {
        return "ini harusnya random";
    }
    
    @Override
    public void resetPassword() {
        
    }

    @Override
    public boolean apakahUserDiblokir() {
        return false;
    }

    @Override
    public boolean chxBukaBlokirAkun() {
        return false;
    }

    @Override
    public boolean passwordTerpakai() {
        return false;
    }
}
