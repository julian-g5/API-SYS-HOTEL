package com.hotel_las_americas.api.services;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service ;
import com.hotel_las_americas.api.Repositories.ICategoriaRepo;
import java.util.List;
import java.util.Optional;
@Service
 public class CategoriaService{
     
@Autowired     
ICategoriaRepo iCategoriaRepo;
 
public List<Categoria> getCategorias(){
    return iCategoriaRepo.findAll();
}

public Optional<Categoria> getById(Integer id){
    return iCategoriaRepo.findById(id);
}

public Categoria save(Categoria categoria) throws Exception{
    return iCategoriaRepo.save(categoria);
}

    public void delete(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }




 
}