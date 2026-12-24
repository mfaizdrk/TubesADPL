/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

import com.mycompany.performia.user.Karyawan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author faizd
 */
public class KaryawanRepository {
    private final List<Karyawan> dataKaryawan = Collections.synchronizedList(new ArrayList<>());
    private static final TugasRepository tugasRepo = new TugasRepository();
    private static final RiwayatPenugasanRepository riwayatTugasRepo = new RiwayatPenugasanRepository();
    
    public void add(Karyawan karyawan){
        dataKaryawan.add(karyawan);
    }

    public boolean remove(Karyawan karyawan) {
        return dataKaryawan.remove(karyawan);
    }
    
    public List<Karyawan> getAll() {
        return dataKaryawan;
    }

    public Karyawan getByIndex(int index) {
        if(index < 0 || index >= size()){
            return null;
        }
        return dataKaryawan.get(index);
    }

    public Karyawan getByNama(String nama) {
        for(Karyawan k : dataKaryawan){
            if(k.getNama().equalsIgnoreCase(nama)){
                return k;
            }
        }
        return null;
    }
    
    public int size(){
        return dataKaryawan.size();
    }
    
    public static TugasRepository getTugasRepository() {
        return tugasRepo;
    }

    public static RiwayatPenugasanRepository getRiwayatRepository() {
        return riwayatTugasRepo;
    }
    
}
