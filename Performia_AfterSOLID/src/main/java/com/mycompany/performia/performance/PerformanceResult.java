/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.performance;

/**
 *
 * @author faizd
 */
public class PerformanceResult {
    private int tugasSelesai;
    private int tugasProgres;
    private int tugasOverdue;
    private int totalTugas;
    private int totalXP;
    private float onTimeRate;
    private int tugasOnTime;

    public PerformanceResult(int tugasSelesai, int tugasProgres, int tugasOverdue, 
            int totalTugas, int totalXP, float onTimeRate, int tugasOnTime){
        this.tugasSelesai = tugasSelesai;
        this.tugasProgres = tugasProgres;
        this.tugasOverdue = tugasOverdue;
        this.totalTugas = totalTugas;
        this.totalXP = totalXP;
        this.onTimeRate = onTimeRate;
        this.tugasOnTime = tugasOnTime;
    }

    public int getTugasSelesai(){
        return tugasSelesai;
    }

    public int getTugasProgres(){
        return tugasProgres;
    }

    public int getTugasOverdue(){
        return tugasOverdue;
    }

    public int getTotalTugas(){
        return totalTugas;
    }

    public int getTotalXP(){
        return totalXP;
    }
    
    public float getOnTimeRate(){
        return onTimeRate;
    }
    
    public int getTugasOnTime(){
        return tugasOnTime;
    }
}
