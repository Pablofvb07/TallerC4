package com.example.sri_ant_backend.service;
import com.example.sri_ant_backend.model.Persona;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SriService {

    private final RestTemplate restTemplate = new RestTemplate();

    public Boolean existeRuc(String ruc) {
        String url = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/existePorNumeroRuc?numeroRuc=" + ruc;
        return restTemplate.getForObject(url, Boolean.class);
    }

    public Persona obtenerDatosPersona(String ruc) {
        String url = "https://srienlinea.sri.gob.ec/sri-catastro-sujeto-servicio-internet/rest/ConsolidadoContribuyente/obtenerPorNumerosRuc?&ruc=" + ruc;
        return restTemplate.getForObject(url, Persona.class);
    }
}
