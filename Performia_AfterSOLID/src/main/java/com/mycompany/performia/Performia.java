/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.performia;
import com.mycompany.performia.repository.*;
import com.mycompany.performia.user.*;
import com.mycompany.performia.announcement.*;
import java.util.Set;
/**
 *
 * @author ARTHES
 */
public class Performia {
    public static void initDummyData() {
        
        KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
        ManagerRepository managerRepo = RepositoryManager.getManagerRepository();
        SuperAdminRepository superAdminRepo = RepositoryManager.getSuperAdminRepository();
        PengumumanRepository pengumumanRepo = RepositoryManager.getPengumumanRepository();
        
        SuperAdmin s1 = new SuperAdmin("S01", "Admin1", "admin@mail", "admin");
        superAdminRepo.add(s1);
        System.out.println("Stok dummy Super Admin berhasil dimuat!");
        
        Manajer m1 = new Manajer("M01", "Anti", "anti@mail", "anti123", "Programmer");
        Manajer m2 = new Manajer("M02", "Farrel", "farrel@mail", "farrel123", "QA Tester");
        managerRepo.add(m1);
        managerRepo.add(m2);
        //m2.setDiblokir(true);
        System.out.println("Stok dummy Manager berhasil dimuat!");
        
        Karyawan k1 = new Karyawan("K01", "Arthes", "arthes@mail", "arthes123", "UI/UX", 1100);
        Karyawan k2 = new Karyawan("K02", "Faiz", "faiz@mail", "faiz123", "Programmer", 1200);
        Karyawan k3 = new Karyawan("K03", "Zefa", "zefa@mail", "zefa123", "Programmer", 800);
        Karyawan k4 = new Karyawan("K04", "Aziz", "aziz@mail", "aziz123", "QA Tester", 900);
        Karyawan k5 = new Karyawan("K05", "Haikal", "haikal@mail", "haikal123", "UI/UX", 1050);
        Karyawan k6 = new Karyawan("K06", "Abdul", "abdul@mail", "abdul123", "QA Tester", 700);
        Karyawan k7 = new Karyawan("K07", "Bobi", "bobi@mail", "bobi123", "Programmer", 850);
        Karyawan k8 = new Karyawan("K08", "Hendra", "hendra@mail", "hendra123", "UI/UX", 600);
        karyawanRepo.add(k1);
        karyawanRepo.add(k2);
        karyawanRepo.add(k3);
        karyawanRepo.add(k4);
        karyawanRepo.add(k5);
        karyawanRepo.add(k6);
        karyawanRepo.add(k7);
        karyawanRepo.add(k8);
        //k8.setDiblokir(true);
        System.out.println("Stok dummy Karyawan berhasil dimuat!");
        
        Pengumuman p1 = new Pengumuman("1", "Pengumuman Rapat Divisi", "");
        Pengumuman p2 = new Pengumuman("2", "Pengumuman Pelatihan Keterampilan Komunikasi", "");
        Pengumuman p3 = new Pengumuman("3", "Peringatan Perbaikan Sistem", "");
        pengumumanRepo.add(p1);
        pengumumanRepo.add(p2);
        pengumumanRepo.add(p3);
        
    }
}