/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.performia.contract;

import java.time.LocalDate;

/**
 *
 * @author faizd
 */
public interface ITugasService {
    void buatTugas (String namaKaryawan, String idTugas, String judulTugas, LocalDate tanggalBatas, int skorXP);
    void submitTugas (String idKaryawan, int indexTugas);
}
