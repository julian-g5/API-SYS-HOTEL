/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.Usuario;
import com.hotel_las_americas.api.Repositories.IUsuarioRepo;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.userdetails.User;

/**
 *
 * @author julianB
 */
@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    IUsuarioRepo iUsuarioRepo;

    public List<Usuario> getUsuarios() {
        return iUsuarioRepo.findAll();
    }

    public Optional<Usuario> getById(UUID id) {
        return iUsuarioRepo.findById(id);
    }

    public Usuario save(Usuario usuario) throws Exception {
        return iUsuarioRepo.save(usuario);
    }

    public List<Usuario> finByActivo(Boolean activo) {
        return iUsuarioRepo.findByActivo(activo);
    }

    public void delete(UUID id) throws Exception {
        iUsuarioRepo.deleteById(id);
    }

    public void delete(Usuario usuario) {
        iUsuarioRepo.delete(usuario);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario user = iUsuarioRepo.findByUserName(username)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(user.getRol().getRolName().toString());
        return new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(), Collections.singleton(authority));

    }

    boolean existsByUserName(String userName) {
       return iUsuarioRepo.existsByUserName(userName) ;// Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
