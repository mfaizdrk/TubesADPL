/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.performia.service;

import com.mycompany.performia.contract.IEditRoleService;
import com.mycompany.performia.repository.KaryawanRepository;
import com.mycompany.performia.repository.ManagerRepository;
import com.mycompany.performia.repository.RepositoryManager;
import com.mycompany.performia.user.Karyawan;
import com.mycompany.performia.user.Manajer;
import com.mycompany.performia.user.Pengguna;

/**
 *
 * @author Zefa
 */
public class EditRoleService implements IEditRoleService{
    private final KaryawanRepository karyawanRepo = RepositoryManager.getKaryawanRepository();
    private final ManagerRepository managerRepo = RepositoryManager.getManagerRepository();
    
    @Override
    public boolean ubahRole(Pengguna pengguna, String roleBaru) {
        if (pengguna == null) {
            throw new IllegalArgumentException("Pengguna harus dipilih.");
        }

        if ("Manager".equals(roleBaru) && pengguna instanceof Karyawan karyawan) {
            Manajer manajerBaru = new Manajer(
                    karyawan.getIdUser(),
                    karyawan.getNama(),
                    karyawan.getEmail(),
                    karyawan.getPassword(),
                    karyawan.getDivisi());
            salinStatusAkun(karyawan, manajerBaru);
            if (!karyawanRepo.remove(karyawan)) {
                throw new IllegalStateException("Data karyawan tidak ditemukan.");
            }
            managerRepo.add(manajerBaru);
            return true;
        }

        if ("Karyawan".equals(roleBaru) && pengguna instanceof Manajer manajer) {
            Karyawan karyawanBaru = new Karyawan(
                    manajer.getIdUser(),
                    manajer.getNama(),
                    manajer.getEmail(),
                    manajer.getPassword(),
                    manajer.getDivisi(),
                    0);
            salinStatusAkun(manajer, karyawanBaru);
            if (!managerRepo.remove(manajer)) {
                throw new IllegalStateException("Data manager tidak ditemukan.");
            }
            karyawanRepo.add(karyawanBaru);
            return true;
        }

        if (("Karyawan".equals(roleBaru) && pengguna instanceof Karyawan)
                || ("Manager".equals(roleBaru) && pengguna instanceof Manajer)) {
            return false;
        }

        throw new IllegalArgumentException("Role baru tidak valid untuk pengguna ini.");
    }

    private void salinStatusAkun(Pengguna sumber, Pengguna tujuan) {
        tujuan.setDiblokir(sumber.getDiblokir());
        tujuan.setProsesResetPassword(sumber.getProsesResetPassword());
    }
}
