/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

/**
 *
 * @author faizd
 */
public class RepositoryManager {
    private static final KaryawanRepository KARYAWAN_REPOSITORY = new KaryawanRepository();

    private static final ManagerRepository MANAGER_REPOSITORY = new ManagerRepository();

    private static final PengumumanRepository PENGUMUMAN_REPOSITORY = new PengumumanRepository();
    
    private static final SuperAdminRepository SUPERADMIN_REPOSITORY = new SuperAdminRepository();

    public static KaryawanRepository getKaryawanRepository() {
        return KARYAWAN_REPOSITORY;
    }

    public static ManagerRepository getManagerRepository() {
        return MANAGER_REPOSITORY;
    }

    public static PengumumanRepository getPengumumanRepository() {
        return PENGUMUMAN_REPOSITORY;
    }
    
    public static SuperAdminRepository getSuperAdminRepository() {
        return SUPERADMIN_REPOSITORY;
    }
}
