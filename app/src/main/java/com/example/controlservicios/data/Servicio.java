package com.example.controlservicios.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Entidad secundaria: representa un servicio asociado a un cliente.
 * Toda instancia de Servicio debe estar vinculada al id de un Cliente existente.
 */
@Entity(tableName = "servicios")
public class Servicio {

    @PrimaryKey(autoGenerate = true)
    private int id;

    /** ID del cliente (entidad primaria) al que pertenece este servicio. */
    private int clienteId;

    /** Nombre del cliente, guardado de forma redundante para mostrarlo fácilmente en las listas. */
    private String clienteNombre;

    @NonNull
    private String tipoServicio;

    @NonNull
    private String estado;

    private String descripcion;
    private double manoObra;
    private double materiales;
    private String fecha;

    public Servicio(int clienteId, String clienteNombre, @NonNull String tipoServicio,
                     @NonNull String estado, String descripcion, double manoObra,
                     double materiales, String fecha) {
        this.clienteId = clienteId;
        this.clienteNombre = clienteNombre;
        this.tipoServicio = tipoServicio;
        this.estado = estado;
        this.descripcion = descripcion;
        this.manoObra = manoObra;
        this.materiales = materiales;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    @NonNull
    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(@NonNull String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    @NonNull
    public String getEstado() {
        return estado;
    }

    public void setEstado(@NonNull String estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getManoObra() {
        return manoObra;
    }

    public void setManoObra(double manoObra) {
        this.manoObra = manoObra;
    }

    public double getMateriales() {
        return materiales;
    }

    public void setMateriales(double materiales) {
        this.materiales = materiales;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /** Monto total = mano de obra + materiales. */
    public double getMontoTotal() {
        return manoObra + materiales;
    }
}
