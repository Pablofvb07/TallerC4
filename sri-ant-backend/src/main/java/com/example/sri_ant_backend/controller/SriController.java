package com.example.sri_ant_backend.controller;

import com.example.sri_ant_backend.model.Persona;
import com.example.sri_ant_backend.service.SriService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000") // <- Habilita CORS para React
@RestController
@RequestMapping("/api/sri")
public class SriController {

    @Autowired
    private SriService sriService;

    @GetMapping("/verificar/{ruc}")
    public ResponseEntity<?> verificarRuc(@PathVariable String ruc) {

        // RUC de prueba para desarrollo
        if (ruc.equals("1790016305001")) {
            Persona personaPrueba = new Persona();
            personaPrueba.setTipoPersona("NATURAL");
            personaPrueba.setNombreRazonSocial("Juan Perez");
            personaPrueba.setRuc("1790016305001");
            personaPrueba.setEstado("ACTIVO");
            personaPrueba.setFechaInscripcion("01/01/2010");
            return ResponseEntity.ok(personaPrueba);
        }

        // Lógica original para todos los demás RUC
        Boolean existe = sriService.existeRuc(ruc);
        if (!existe) return ResponseEntity.status(404).body("RUC no existe");

        Persona persona = sriService.obtenerDatosPersona(ruc);
        if (!"NATURAL".equalsIgnoreCase(persona.getTipoPersona()))
            return ResponseEntity.status(400).body("No es persona natural");

        return ResponseEntity.ok(persona);
    }
}
