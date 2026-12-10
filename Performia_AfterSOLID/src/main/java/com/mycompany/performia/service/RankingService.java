/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.user.Karyawan;
import com.mycompany.performia.ranking.Ranking;
import com.mycompany.performia.ranking.Reward;
import com.mycompany.performia.contract.IRankingService;
import com.mycompany.performia.repository.KaryawanRepository;
import com.mycompany.performia.repository.RepositoryManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author faizd
 */
public class RankingService implements IRankingService{
    private KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    
    public RankingService(KaryawanRepository karyawanRepo){
        this.karyawanRepo = karyawanRepo;
    }
    
    @Override
    public List<Ranking> generateRanking(String divisi) {

        List<Karyawan> sortedKaryawan = new ArrayList<>();
        
        for (Karyawan k : karyawanRepo.getAll()) {
            if (k.getDivisi() != null && k.getDivisi().equalsIgnoreCase(divisi)) {
                sortedKaryawan.add(k);
            }
        }

        Collections.sort(sortedKaryawan, new Comparator<Karyawan>() {
                @Override
                public int compare( Karyawan k1, Karyawan k2) {
                    return Integer.compare(k2.getTotalXP(), k1.getTotalXP());
                }
            }
        );

        List<Ranking> hasilRanking = new ArrayList<>();

        for(int i=0; i<sortedKaryawan.size(); i++) {
            Reward reward;
            if(i == 0){
                reward = new Reward("R01", "Bonus Rp 1.000.000");
            }else if(i == 1){
                reward = new Reward("R02", "Bonus Rp 500.000");
            }else if(i == 2){
                reward = new Reward("R03", "Bonus Rp 300.000");
            }else{
                reward = new Reward("R00", "Tidak ada bonus");
            }
            LocalDate sekarang = LocalDate.now();
            String bulanTahun = sekarang.format(java.time.format.DateTimeFormatter.ofPattern("MMMM yyyy"));

            Ranking ranking = new Ranking(bulanTahun, sortedKaryawan.get(i).getNama(), sortedKaryawan.get(i).getTotalXP(), reward, sortedKaryawan.get(i).getDivisi());

            hasilRanking.add(ranking);
        }

        return hasilRanking;
    }
    
    @Override
    public boolean updateSkorKaryawan(String namaKaryawan, int skorBaru, String divisiManajer) {
    if (!isDivisiSesuai(namaKaryawan, divisiManajer) || skorBaru < 0) {
        return false;
    }

    for (Karyawan k : karyawanRepo.getAll()) {
        if (k.getNama() != null && k.getNama().equals(namaKaryawan)) {
            if(k.getDivisi() == null || !k.getDivisi().equalsIgnoreCase(divisiManajer)){
                return false;
            }
            k.setTotalXP(skorBaru);
            return true;
        }
    }
    return false;
    }
    
    @Override
    public boolean isKaryawanTerpilih(int selectedRow){
        return selectedRow >= 0;
    }
    
    @Override
    public boolean isDivisiSesuai (String namaKaryawan, String divisiManajer){
        if (namaKaryawan == null || namaKaryawan.isBlank()
            || divisiManajer == null || divisiManajer.isBlank()) {
        return false;
    }

    for (Karyawan k : karyawanRepo.getAll()) {
        if (k.getNama() != null && k.getNama().equals(namaKaryawan)) {
            return k.getDivisi() != null && k.getDivisi().equalsIgnoreCase(divisiManajer);
        }
    }
    return false;
    }
    
}
