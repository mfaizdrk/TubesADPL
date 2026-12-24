/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

import com.mycompany.performia.user.Manajer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author faizd
 */
public class ManagerRepository {
    private final List<Manajer> dataManajer = Collections.synchronizedList(new ArrayList<>());
    
    public void add(Manajer manajer){
        dataManajer.add(manajer);
    }

    public boolean remove(Manajer manajer) {
        return dataManajer.remove(manajer);
    }
    
    public List<Manajer> getAll() {
        return dataManajer;
    }

    public Manajer getByIndex(int index){
        if(index < 0 || index >= size()){
            return null;
        }
        return dataManajer.get(index);
    }
    
    public int size(){
        return dataManajer.size();
    }
}
