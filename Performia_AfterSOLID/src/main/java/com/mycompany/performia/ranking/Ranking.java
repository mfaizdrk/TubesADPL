/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.ranking;

/**
 *
 * @author ARTHES
 */
public class Ranking {
    private String periode;
    private String namaKaryawan;
    private int skorAkhir;
    private Reward reward;
    private String divisi;

    public Ranking(String periode, String namaKaryawan, int skorAkhir, Reward reward, String divisi) {
        this.periode = periode;
        this.namaKaryawan = namaKaryawan;
        this.skorAkhir = skorAkhir;
        this.reward = reward;
        this.divisi = divisi;
    }

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public String getPeriode() {
        return periode;
    }

    public int getSkorAkhir() {
        return skorAkhir;
    }
    
    public Reward getReward(){
        return reward;
    }
    
    public String getDivisi(){
        return divisi;
    }
    
//    public void setSkorAkhir(int skor){
//        this.skorAkhir = skor;
//    }

}
