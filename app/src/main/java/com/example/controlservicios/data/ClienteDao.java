package com.example.controlservicios.data;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ClienteDao {

    @Insert
    long insertar(Cliente cliente);

    @Update
    void actualizar(Cliente cliente);

    @Delete
    void eliminar(Cliente cliente);

    @Query("SELECT * FROM clientes ORDER BY nombre ASC")
    List<Cliente> listar();

    @Query("SELECT * FROM clientes WHERE nombre LIKE '%' || :filtro || '%' ORDER BY nombre ASC")
    List<Cliente> buscar(String filtro);

    @Query("SELECT COUNT(*) FROM clientes")
    int contarClientes();
}
