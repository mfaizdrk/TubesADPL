/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

import com.mycompany.performia.announcement.Pengumuman;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author faizd
 */
public class PengumumanRepository {
    private final List<Pengumuman> dataPengumuman = Collections.synchronizedList(new ArrayList<>());
    
    public void add(Pengumuman pengumuman){
        dataPengumuman.add(pengumuman);
    }
    
    public List<Pengumuman> getAll() {
        return dataPengumuman;
    }

    public Pengumuman getByIndex(int index){
        if(index < 0 || index >= dataPengumuman.size()){
            return null;
        }
        return dataPengumuman.get(index);
    }
    
}
