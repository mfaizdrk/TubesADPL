/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

import com.mycompany.performia.task.Tugas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author faizd
 */
public class TugasRepository {
    private final List<Tugas> dataTugas = Collections.synchronizedList(new ArrayList<>());
    
    public void add(Tugas tugas) {
        dataTugas.add(tugas);
    }

    public List<Tugas> getAll() {
        return dataTugas;
    }

    public List<Tugas> getByKaryawan(String idKaryawan) {
        List<Tugas> hasil = new ArrayList<>();
        for(Tugas t : dataTugas) {
            if(t.getIdKaryawan().equals(idKaryawan)) {
                hasil.add(t);
            }
        }
        return hasil;
    }

    public Tugas getById(String idTugas) {
        for(Tugas t : dataTugas) {
            if(t.getIdTugas().equals(idTugas)) {
                return t;
            }
        }
        return null;
    }
    
}
