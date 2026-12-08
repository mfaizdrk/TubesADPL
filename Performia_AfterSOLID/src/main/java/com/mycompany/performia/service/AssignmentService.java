/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.user.Karyawan;
import com.mycompany.performia.task.Tugas;
import com.mycompany.performia.contract.ITugasService;
import com.mycompany.performia.repository.KaryawanRepository;
import com.mycompany.performia.repository.RepositoryManager;
import com.mycompany.performia.task.TugasFactory;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author faizd
 */
public class AssignmentService implements ITugasService{
    private KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    
    public AssignmentService(KaryawanRepository karyawanRepo){
        this.karyawanRepo = karyawanRepo;
    }
    
    @Override
    public void buatTugas(String namaKaryawan, String idTugas, String judulTugas, LocalDate tanggalBatas, int skorXP) {
        Karyawan k = karyawanRepo.getByNama(namaKaryawan);
        if(k == null){
            return;
        }
        Tugas tugas = TugasFactory.createNewTask(idTugas, k.getIdUser(), judulTugas, tanggalBatas, skorXP);
        KaryawanRepository.getTugasRepository().add(tugas);
        
    }

    @Override
    public void submitTugas(String idKaryawan, int indexTugas) {
        List<Tugas> tugasKaryawan = KaryawanRepository.getTugasRepository().getByKaryawan(idKaryawan);
        if(tugasKaryawan == null || tugasKaryawan.isEmpty()){
            return;
        }
        
        if(indexTugas < 0 || indexTugas >= tugasKaryawan.size()){
            return;
        }
        Tugas t = tugasKaryawan.get(indexTugas);
        t.setStatus("Waiting for Review");
        t.setTanggalDikumpulkan();
    }
    
}
