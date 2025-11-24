package com.example.sri_ant_backend.service;
import com.example.sri_ant_backend.model.Vehiculo;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class VehiculoService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Vehiculo obtenerVehiculo(String placa) {
        String url = "https://srienlinea.sri.gob.ec/sri-matriculacion-vehicular-recaudacion-servicio-internet/rest/BaseVehiculo/obtenerPorNumeroPlacaOPorNumeroCampvOPorNumeroCpn?numeroPlacaCampvCpn=" + placa;
        return restTemplate.getForObject(url, Vehiculo.class);
    }
}