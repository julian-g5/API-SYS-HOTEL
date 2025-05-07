package com.hotel_las_americas.api.controllers;

import com.hotel_las_americas.api.Dtos.ClienteDTO;
import com.hotel_las_americas.api.Entities.Cliente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/getClientes")
    public ResponseEntity<List<Cliente>> listarClientes() {
        List<Cliente> clientes = clienteService.getClientes();
        return ResponseEntity.ok(clientes);
    }

    @GetMapping("getById/{id}")
    public ResponseEntity<ClienteDTO> getById(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteService.getById(id);
        if(cliente.isEmpty()){
           return ResponseEntity.notFound().build();
        }else{
            Cliente user= cliente.get(); 
            ClienteDTO nuevoCliente = ClienteDTO.fromEntity(user);
            return ResponseEntity.ok(nuevoCliente);
        }
    }

    @PostMapping("/save")
    public ResponseEntity<ClienteDTO> crearCliente(@RequestBody Cliente cliente) {
        ClienteDTO nuevoCliente = ClienteDTO.fromEntity(cliente);
        return ResponseEntity.ok(nuevoCliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteDTO> actualizarCliente( @RequestBody Cliente cliente) {
        Cliente clienteActualizado;
        try {
            clienteActualizado = clienteService.save( cliente);
            ClienteDTO userDto= ClienteDTO.fromEntity(clienteActualizado); 
            return ResponseEntity.ok(userDto);
        } catch (Exception ex) {
           return ResponseEntity.badRequest().build();
        }
            
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Long id) {
        try {
            clienteService.delete(id);
        } catch (Exception ex) {
             return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}