package com.example.controlservicios.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ServicioDao_Impl implements ServicioDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Servicio> __insertionAdapterOfServicio;

  private final EntityDeletionOrUpdateAdapter<Servicio> __deletionAdapterOfServicio;

  private final EntityDeletionOrUpdateAdapter<Servicio> __updateAdapterOfServicio;

  private final SharedSQLiteStatement __preparedStmtOfEliminarPorCliente;

  public ServicioDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfServicio = new EntityInsertionAdapter<Servicio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `servicios` (`id`,`clienteId`,`clienteNombre`,`tipoServicio`,`estado`,`descripcion`,`manoObra`,`materiales`,`fecha`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Servicio entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getClienteId());
        if (entity.getClienteNombre() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getClienteNombre());
        }
        if (entity.getTipoServicio() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTipoServicio());
        }
        if (entity.getEstado() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getEstado());
        }
        if (entity.getDescripcion() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDescripcion());
        }
        statement.bindDouble(7, entity.getManoObra());
        statement.bindDouble(8, entity.getMateriales());
        if (entity.getFecha() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getFecha());
        }
      }
    };
    this.__deletionAdapterOfServicio = new EntityDeletionOrUpdateAdapter<Servicio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `servicios` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Servicio entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfServicio = new EntityDeletionOrUpdateAdapter<Servicio>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `servicios` SET `id` = ?,`clienteId` = ?,`clienteNombre` = ?,`tipoServicio` = ?,`estado` = ?,`descripcion` = ?,`manoObra` = ?,`materiales` = ?,`fecha` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Servicio entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getClienteId());
        if (entity.getClienteNombre() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getClienteNombre());
        }
        if (entity.getTipoServicio() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getTipoServicio());
        }
        if (entity.getEstado() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getEstado());
        }
        if (entity.getDescripcion() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getDescripcion());
        }
        statement.bindDouble(7, entity.getManoObra());
        statement.bindDouble(8, entity.getMateriales());
        if (entity.getFecha() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getFecha());
        }
        statement.bindLong(10, entity.getId());
      }
    };
    this.__preparedStmtOfEliminarPorCliente = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM servicios WHERE clienteId = ?";
        return _query;
      }
    };
  }

  @Override
  public void insertar(final Servicio servicio) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfServicio.insert(servicio);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void eliminar(final Servicio servicio) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfServicio.handle(servicio);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void actualizar(final Servicio servicio) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfServicio.handle(servicio);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void eliminarPorCliente(final int clienteId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfEliminarPorCliente.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, clienteId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfEliminarPorCliente.release(_stmt);
    }
  }

  @Override
  public List<Servicio> listar() {
    final String _sql = "SELECT * FROM servicios ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfClienteId = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteId");
      final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
      final int _cursorIndexOfTipoServicio = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoServicio");
      final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
      final int _cursorIndexOfDescripcion = CursorUtil.getColumnIndexOrThrow(_cursor, "descripcion");
      final int _cursorIndexOfManoObra = CursorUtil.getColumnIndexOrThrow(_cursor, "manoObra");
      final int _cursorIndexOfMateriales = CursorUtil.getColumnIndexOrThrow(_cursor, "materiales");
      final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
      final List<Servicio> _result = new ArrayList<Servicio>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Servicio _item;
        final int _tmpClienteId;
        _tmpClienteId = _cursor.getInt(_cursorIndexOfClienteId);
        final String _tmpClienteNombre;
        if (_cursor.isNull(_cursorIndexOfClienteNombre)) {
          _tmpClienteNombre = null;
        } else {
          _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
        }
        final String _tmpTipoServicio;
        if (_cursor.isNull(_cursorIndexOfTipoServicio)) {
          _tmpTipoServicio = null;
        } else {
          _tmpTipoServicio = _cursor.getString(_cursorIndexOfTipoServicio);
        }
        final String _tmpEstado;
        if (_cursor.isNull(_cursorIndexOfEstado)) {
          _tmpEstado = null;
        } else {
          _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
        }
        final String _tmpDescripcion;
        if (_cursor.isNull(_cursorIndexOfDescripcion)) {
          _tmpDescripcion = null;
        } else {
          _tmpDescripcion = _cursor.getString(_cursorIndexOfDescripcion);
        }
        final double _tmpManoObra;
        _tmpManoObra = _cursor.getDouble(_cursorIndexOfManoObra);
        final double _tmpMateriales;
        _tmpMateriales = _cursor.getDouble(_cursorIndexOfMateriales);
        final String _tmpFecha;
        if (_cursor.isNull(_cursorIndexOfFecha)) {
          _tmpFecha = null;
        } else {
          _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
        }
        _item = new Servicio(_tmpClienteId,_tmpClienteNombre,_tmpTipoServicio,_tmpEstado,_tmpDescripcion,_tmpManoObra,_tmpMateriales,_tmpFecha);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Servicio> listarPorCliente(final int clienteId) {
    final String _sql = "SELECT * FROM servicios WHERE clienteId = ? ORDER BY id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, clienteId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfClienteId = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteId");
      final int _cursorIndexOfClienteNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "clienteNombre");
      final int _cursorIndexOfTipoServicio = CursorUtil.getColumnIndexOrThrow(_cursor, "tipoServicio");
      final int _cursorIndexOfEstado = CursorUtil.getColumnIndexOrThrow(_cursor, "estado");
      final int _cursorIndexOfDescripcion = CursorUtil.getColumnIndexOrThrow(_cursor, "descripcion");
      final int _cursorIndexOfManoObra = CursorUtil.getColumnIndexOrThrow(_cursor, "manoObra");
      final int _cursorIndexOfMateriales = CursorUtil.getColumnIndexOrThrow(_cursor, "materiales");
      final int _cursorIndexOfFecha = CursorUtil.getColumnIndexOrThrow(_cursor, "fecha");
      final List<Servicio> _result = new ArrayList<Servicio>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Servicio _item;
        final int _tmpClienteId;
        _tmpClienteId = _cursor.getInt(_cursorIndexOfClienteId);
        final String _tmpClienteNombre;
        if (_cursor.isNull(_cursorIndexOfClienteNombre)) {
          _tmpClienteNombre = null;
        } else {
          _tmpClienteNombre = _cursor.getString(_cursorIndexOfClienteNombre);
        }
        final String _tmpTipoServicio;
        if (_cursor.isNull(_cursorIndexOfTipoServicio)) {
          _tmpTipoServicio = null;
        } else {
          _tmpTipoServicio = _cursor.getString(_cursorIndexOfTipoServicio);
        }
        final String _tmpEstado;
        if (_cursor.isNull(_cursorIndexOfEstado)) {
          _tmpEstado = null;
        } else {
          _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
        }
        final String _tmpDescripcion;
        if (_cursor.isNull(_cursorIndexOfDescripcion)) {
          _tmpDescripcion = null;
        } else {
          _tmpDescripcion = _cursor.getString(_cursorIndexOfDescripcion);
        }
        final double _tmpManoObra;
        _tmpManoObra = _cursor.getDouble(_cursorIndexOfManoObra);
        final double _tmpMateriales;
        _tmpMateriales = _cursor.getDouble(_cursorIndexOfMateriales);
        final String _tmpFecha;
        if (_cursor.isNull(_cursorIndexOfFecha)) {
          _tmpFecha = null;
        } else {
          _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
        }
        _item = new Servicio(_tmpClienteId,_tmpClienteNombre,_tmpTipoServicio,_tmpEstado,_tmpDescripcion,_tmpManoObra,_tmpMateriales,_tmpFecha);
        final int _tmpId;
        _tmpId = _cursor.getInt(_cursorIndexOfId);
        _item.setId(_tmpId);
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int contarPendientes() {
    final String _sql = "SELECT COUNT(*) FROM servicios WHERE estado = 'Pendiente'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public double calcularIngresos() {
    final String _sql = "SELECT COALESCE(SUM(manoObra + materiales), 0) FROM servicios WHERE estado = 'Completado'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final double _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getDouble(0);
      } else {
        _result = 0.0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
