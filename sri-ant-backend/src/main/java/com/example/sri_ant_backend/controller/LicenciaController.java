package com.example.sri_ant_backend.controller;
import com.example.sri_ant_backend.service.LicenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/licencia")
public class LicenciaController {

    @Autowired
    private LicenciaService licenciaService;

    @GetMapping("/{cedula}/{placa}")
    public ResponseEntity<?> consultarLicencia(@PathVariable String cedula, @PathVariable String placa) {
        String datos = licenciaService.consultarLicencia(cedula, placa);
        return ResponseEntity.ok(datos);
    }
}