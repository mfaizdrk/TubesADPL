/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.user.*;
import com.mycompany.performia.contract.IAuthenticationService;
import com.mycompany.performia.repository.*;

/**
 *
 * @author faizd
 */
public class AuthenticationService implements IAuthenticationService{
    private final KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    private final ManagerRepository managerRepo = RepositoryManager.getManagerRepository();
    private final SuperAdminRepository superAdminRepo = RepositoryManager.getSuperAdminRepository();
    
    @Override
    public Pengguna login(String email, String password) {

        for(Manajer m : managerRepo.getAll()){
            if(m.getEmail().equals(email) && m.getPassword().equals(password)) {
                return m;
            }
        }

        for(Karyawan k : karyawanRepo.getAll()){
            if(k.getEmail().equals(email) && k.getPassword().equals(password)) {
                return k;
            }
            for (SuperAdmin s : superAdminRepo.getAll()) {
            if (s.getEmail().equals(email) && s.getPassword().equals(password)) {
                return s;
                }
            }
        }
        return null;
    }
    
    public KaryawanRepository getKaryawan(){
        return karyawanRepo;
    }
    
    public ManagerRepository getManager(){
        return managerRepo;
    }
    
}
