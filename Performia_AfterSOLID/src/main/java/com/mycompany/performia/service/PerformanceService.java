/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.user.Karyawan;
import com.mycompany.performia.performance.PerformanceResult;
import com.mycompany.performia.task.Tugas;
import com.mycompany.performia.contract.IPerformanceService;
import com.mycompany.performia.repository.KaryawanRepository;
import com.mycompany.performia.repository.RepositoryManager;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author faizd
 */
public class PerformanceService implements IPerformanceService{
    private KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    
    public PerformanceService(KaryawanRepository karyawanRepo){
        this.karyawanRepo = karyawanRepo;
    }
    
    @Override
    public PerformanceResult hitungPerforma(int indexKaryawan) {

        Karyawan k = karyawanRepo.getByIndex(indexKaryawan);
        if(k == null){
            return null;
        }
        
        List<Tugas> tugasKaryawan = KaryawanRepository.getTugasRepository().getByKaryawan(k.getIdUser());

        int totalTugas = tugasKaryawan.size();
        int tugasSelesai = 0;
        int tugasOverdue = 0;
        int tugasOnTime = 0;

        LocalDate hariIni = LocalDate.now();

        for(Tugas t : tugasKaryawan){
            if(t.getStatus().equalsIgnoreCase("Done")){
                tugasSelesai++;
                if(t.getTanggalDikumpulkan() != null && !t.getTanggalDikumpulkan().isAfter(t.getTanggalBatas())){
                    tugasOnTime++;
                }
            }

            if(t.getTanggalBatas().isBefore(hariIni)){
                tugasOverdue++;
            }
        }

        int tugasProgres = totalTugas - tugasSelesai;
        float onTimeRate;
        
        if (totalTugas == 0){
            onTimeRate = 0;
        } else{
            onTimeRate = ((float)tugasSelesai / totalTugas) * 100;
        }
        
        return new PerformanceResult(tugasSelesai, tugasProgres, tugasOverdue, totalTugas, k.getTotalXP(), onTimeRate, tugasOnTime);
    }
    
}
