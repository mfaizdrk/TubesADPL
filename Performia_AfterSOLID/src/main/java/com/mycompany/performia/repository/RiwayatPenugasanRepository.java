/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

import com.mycompany.performia.task.RiwayatPenugasan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author faizd
 */
public class RiwayatPenugasanRepository {
    private final List<RiwayatPenugasan> dataRiwayat = Collections.synchronizedList(new ArrayList<>());

    public void add(RiwayatPenugasan riwayat) {
        dataRiwayat.add(riwayat);
    }

    public List<RiwayatPenugasan> getByKaryawan(String idKaryawan) {
        List<RiwayatPenugasan> hasil = new ArrayList<>();
        for(RiwayatPenugasan r : dataRiwayat) {
            if(r.getIdKaryawan().equals(idKaryawan)) {
                hasil.add(r);
            }
        }

        return hasil;
    }
}
