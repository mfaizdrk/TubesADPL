/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.task;

import java.time.LocalDate;

/**
 *
 * @author faizd
 */
public class TugasFactory {
    
    public static Tugas createNewTask(String idTugas, String idKaryawan, String judul, LocalDate batas, int skorXP){
        return new Tugas(idTugas, idKaryawan, judul, LocalDate.now(), batas, "On-Going", skorXP);
    }
    
}
