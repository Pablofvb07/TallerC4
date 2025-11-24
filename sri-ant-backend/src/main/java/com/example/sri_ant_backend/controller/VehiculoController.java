package com.example.sri_ant_backend.controller;

import com.example.sri_ant_backend.model.Vehiculo;
import com.example.sri_ant_backend.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000") //
@RestController
@RequestMapping("/api/vehiculo")
public class VehiculoController {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping("/{placa}")
    public ResponseEntity<?> obtenerVehiculo(@PathVariable String placa) {
        Vehiculo vehiculo = vehiculoService.obtenerVehiculo(placa);
        return ResponseEntity.ok(vehiculo);
    }
}