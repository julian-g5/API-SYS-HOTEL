package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Factura;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;@Repository
public interface IFacturaRepo extends  JpaRepository<Factura, UUID>{
}