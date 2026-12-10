/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.performia.contract;

import com.mycompany.performia.ranking.Ranking;
import java.util.List;

/**
 *
 * @author faizd
 */
public interface IRankingService {
    List<Ranking> generateRanking(String divisi);
    boolean updateSkorKaryawan(String namaKaryawan, int skorBaru, String divisiManajer);
    boolean isKaryawanTerpilih(int selectedRow);
    boolean isDivisiSesuai(String namaKaryawan, String divisiManajer);
}
