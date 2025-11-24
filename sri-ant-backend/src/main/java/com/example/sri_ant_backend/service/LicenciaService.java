package com.example.sri_ant_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.concurrent.TimeUnit;

@Service
public class LicenciaService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    private final RestTemplate restTemplate = new RestTemplate();

    public String consultarLicencia(String cedula, String placa) {
        String key = "ANT_" + cedula + "_" + placa;
        String cached = redisTemplate.opsForValue().get(key);
        if (cached != null) return cached;

        String url = "https://consultaweb.ant.gob.ec/PortalWEB/paginas/clientes/clp_grid_citaciones.jsp?ps_tipo_identificacion=CED&ps_identificacion=" + cedula + "&ps_placa=" + placa;
        String respuestaANT = restTemplate.getForObject(url, String.class);

        redisTemplate.opsForValue().set(key, respuestaANT, 1, TimeUnit.DAYS);
        return respuestaANT;
    }
}