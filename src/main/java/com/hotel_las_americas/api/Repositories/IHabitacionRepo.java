package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Habitacion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;@Repository
public interface IHabitacionRepo extends  JpaRepository<Habitacion, String>{

  

    public List<Habitacion> findByEnServicio(Boolean enServicio);

    public List<Habitacion> findByLibre(Boolean libre);
   //  public List<Habitacion> finByLibreAndEnservicio(Boolean b);

    
}