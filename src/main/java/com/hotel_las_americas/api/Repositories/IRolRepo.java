package com.hotel_las_americas.api.Repositories;


import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Rol;
import com.hotel_las_americas.api.Enums.RolName;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface IRolRepo extends  JpaRepository<Rol, Integer>{
    Optional<Rol> findByRolName(RolName name);

    public Rol getByRolName(RolName rolName);
}