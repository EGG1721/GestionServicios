package com.example.controlservicios.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ServicioDao {

    @Insert
    void insertar(Servicio servicio);

    @Update
    void actualizar(Servicio servicio);

    @Delete
    void eliminar(Servicio servicio);

    @Query("DELETE FROM servicios WHERE clienteId = :clienteId")
    void eliminarPorCliente(int clienteId);

    @Query("SELECT * FROM servicios ORDER BY id DESC")
    List<Servicio> listar();

    @Query("SELECT * FROM servicios WHERE clienteId = :clienteId ORDER BY id DESC")
    List<Servicio> listarPorCliente(int clienteId);

    @Query("SELECT COUNT(*) FROM servicios WHERE estado = 'Pendiente'")
    int contarPendientes();

    @Query("SELECT COALESCE(SUM(manoObra + materiales), 0) FROM servicios WHERE estado = 'Completado'")
    double calcularIngresos();
}
