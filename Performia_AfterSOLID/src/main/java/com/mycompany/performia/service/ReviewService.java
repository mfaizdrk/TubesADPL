/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.user.Karyawan;
import com.mycompany.performia.task.RiwayatPenugasan;
import com.mycompany.performia.task.Tugas;
import com.mycompany.performia.contract.IReviewService;
import com.mycompany.performia.repository.KaryawanRepository;
import com.mycompany.performia.repository.RepositoryManager;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author faizd
 */
public class ReviewService implements IReviewService{
    private KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    public ReviewService(KaryawanRepository karyawanRepo){
        this.karyawanRepo = karyawanRepo;
    }
    
    @Override
    public void reviewTugas(int indexKaryawan, int indexTugas, String feedback) {
        Karyawan k = karyawanRepo.getByIndex(indexKaryawan);

        if(k == null){
            return;
        }
        
        List<Tugas> tugasKaryawan =KaryawanRepository.getTugasRepository().getByKaryawan(k.getIdUser());
        
        if(indexTugas < 0 ||
           indexTugas >= tugasKaryawan.size()){
           return;
        }
        
        Tugas t =  tugasKaryawan.get(indexTugas);
        t.setStatus("Done");
        k.tambahXP(t.getSkorXP());

        RiwayatPenugasan riwayatBaru = new RiwayatPenugasan(k.getIdUser(), LocalDate.now().toString(), t.getJudul(), t.getSkorXP());

        KaryawanRepository.getRiwayatRepository().add(riwayatBaru);
    }
    
}
