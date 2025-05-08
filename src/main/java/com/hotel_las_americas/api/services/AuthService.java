/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Dtos.NewUserDto;
import com.hotel_las_americas.api.Dtos.UsuarioDTO;
import com.hotel_las_americas.api.Entities.Rol;
import com.hotel_las_americas.api.Entities.Usuario;
import com.hotel_las_americas.api.Enums.RolName;
import com.hotel_las_americas.api.Repositories.IRolRepo;
import com.hotel_las_americas.api.jwt.JwtUtil;
import java.util.Collection;
import javax.management.relation.RoleList;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;

import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author julianB
 */

@Service
public class AuthService {
    
    private final UsuarioService userService;
    
    private final IRolRepo roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;

    @Autowired
    public AuthService(UsuarioService userService, IRolRepo roleRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, AuthenticationManagerBuilder authenticationManagerBuilder) {
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManagerBuilder = authenticationManagerBuilder;
    }

    public String authenticate(String username, String password){
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username,password);
        Authentication authResult = authenticationManagerBuilder.getObject().authenticate(authenticationToken);
        SecurityContextHolder.getContext().setAuthentication(authResult);
        return jwtUtil.generateToken(authResult);
    }

    public void registerUser(NewUserDto newUserDto) throws Exception{
        if (userService.existsByUserName(newUserDto.getUserName())){
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }

        Rol roleUser = roleRepository.findByRolName(newUserDto.getRolName()).orElseThrow(()->new RuntimeException("Rol no encontrado"));
        Usuario user = new Usuario(newUserDto.getUserName(),passwordEncoder.encode(newUserDto.getPassword()),roleUser,true);
       /* Usuario u = Usuario.builder().activo(true)
                .password(passwordEncoder.encode(newUserDto.getPassword()))
                .rol(roleUser).build();*/
        userService.save(user);
    }
    
}
