package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;@Repository
public interface IClienteRepo extends  JpaRepository<Cliente, Long>{
}