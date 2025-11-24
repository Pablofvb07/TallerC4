package com.example.sri_ant_backend.model;

public class Persona {
    private String tipoPersona;
    private String nombreRazonSocial;
    private String ruc;
    private String estado;
    private String fechaInscripcion;

    public Persona() {}

    public String getTipoPersona() { return tipoPersona; }
    public void setTipoPersona(String tipoPersona) { this.tipoPersona = tipoPersona; }

    public String getNombreRazonSocial() { return nombreRazonSocial; }
    public void setNombreRazonSocial(String nombreRazonSocial) { this.nombreRazonSocial = nombreRazonSocial; }

    public String getRuc() { return ruc; }
    public void setRuc(String ruc) { this.ruc = ruc; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaInscripcion() { return fechaInscripcion; }
    public void setFechaInscripcion(String fechaInscripcion) { this.fechaInscripcion = fechaInscripcion; }

    @Override
    public String toString() {
        return "Persona{" +
                "tipoPersona='" + tipoPersona + '\'' +
                ", nombreRazonSocial='" + nombreRazonSocial + '\'' +
                ", ruc='" + ruc + '\'' +
                ", estado='" + estado + '\'' +
                ", fechaInscripcion='" + fechaInscripcion + '\'' +
                '}';
    }
}
