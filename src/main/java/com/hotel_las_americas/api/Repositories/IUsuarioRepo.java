package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Usuario;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;@Repository
public interface IUsuarioRepo extends  JpaRepository<Usuario, UUID>{

    public List<Usuario> findByActivo(Boolean activo);

    Optional<Usuario>findByUserName(String username);

    public Boolean existsByUserName(String userName);
}