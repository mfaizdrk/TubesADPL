/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.repository;

import com.mycompany.performia.user.SuperAdmin;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author ARTHES
 */
public class SuperAdminRepository {
    private final List<SuperAdmin> dataSuperAdmin = Collections.synchronizedList(new ArrayList<>());
    public void add(SuperAdmin sa) { dataSuperAdmin.add(sa); }
    public List<SuperAdmin> getAll() { return dataSuperAdmin; }
}
