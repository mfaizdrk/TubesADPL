/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.performia.contract;

/**
 *
 * @author Zefa
 */
public interface IResetPasswordService {

    String generatePassword();
    boolean apakahUserDiblokir();
    boolean chxBukaBlokirAkun();
    boolean passwordTerpakai();
}
