package com.hotel_las_americas.api.Repositories;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Cliente;
import com.hotel_las_americas.api.Entities.Habitacion;
import com.hotel_las_americas.api.Entities.Hospedaje;
import com.hotel_las_americas.api.Entities.Usuario;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;@Repository
public interface IHospedajeRepo extends  JpaRepository<Hospedaje, UUID>{

    public List<Hospedaje> findByClienteId(Long clienteId);

    public List<Hospedaje> findByFechaIngreso(LocalDateTime fechaIngreso);

    public List<Hospedaje> findByFechaSalida(LocalDateTime fechaSalida);

    public List<Hospedaje> findByCliente(Cliente cliente);

    public List<Hospedaje> findByUsuarioId(UUID usuarioId);

    public List<Hospedaje> findByUsuario(Usuario usuario);

    public List<Hospedaje> findByHabitacionId(String habitacionId);

    public List<Hospedaje> findByHabitacion(Habitacion habitacion);

    public List<Hospedaje> findByClienteIdAndHabitacionId(Long clienteId,String habitacionId);

    public List<Hospedaje> findByUsuarioIdAndClienteId(UUID usuarioId, Long clienteId);
}