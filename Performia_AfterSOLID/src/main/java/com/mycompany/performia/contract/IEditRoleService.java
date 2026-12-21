/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.performia.contract;

import com.mycompany.performia.user.Pengguna;

/**
 *
 * @author Zefa
 */
public interface IEditRoleService {
    boolean ubahRole(Pengguna pengguna, String roleBaru);
}
