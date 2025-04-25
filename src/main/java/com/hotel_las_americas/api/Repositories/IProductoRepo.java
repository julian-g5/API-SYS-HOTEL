package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;@Repository
public interface IProductoRepo extends  JpaRepository<Producto, Long>{
    List<Producto> findByCategoriaId(Integer categoriaId );

   
}