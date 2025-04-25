package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ICategoriaRepo extends  JpaRepository<Categoria, Integer>{
}