package com.example.controlservicios.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

/**
 * Base de datos local de la aplicación, implementada con Room sobre SQLite.
 * Contiene las entidades Cliente (primaria) y Servicio (secundaria).
 */
@Database(entities = {Cliente.class, Servicio.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instancia;

    public abstract ClienteDao clienteDao();

    public abstract ServicioDao servicioDao();

    public static AppDatabase getInstancia(Context context) {
        if (instancia == null) {
            synchronized (AppDatabase.class) {
                if (instancia == null) {
                    instancia = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "gestion_servicios_db")
                            // Se permiten consultas en el hilo principal para mantener
                            // el código simple, dado el bajo volumen de datos esperado.
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return instancia;
    }
}
