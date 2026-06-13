package com.example.controlservicios.data;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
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
public final class ClienteDao_Impl implements ClienteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Cliente> __insertionAdapterOfCliente;

  private final EntityDeletionOrUpdateAdapter<Cliente> __deletionAdapterOfCliente;

  private final EntityDeletionOrUpdateAdapter<Cliente> __updateAdapterOfCliente;

  public ClienteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCliente = new EntityInsertionAdapter<Cliente>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `clientes` (`id`,`nombre`,`telefono`,`email`,`direccion`,`municipio`,`notas`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Cliente entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombre());
        }
        if (entity.getTelefono() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTelefono());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEmail());
        }
        if (entity.getDireccion() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDireccion());
        }
        if (entity.getMunicipio() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getMunicipio());
        }
        if (entity.getNotas() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotas());
        }
      }
    };
    this.__deletionAdapterOfCliente = new EntityDeletionOrUpdateAdapter<Cliente>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `clientes` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Cliente entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfCliente = new EntityDeletionOrUpdateAdapter<Cliente>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `clientes` SET `id` = ?,`nombre` = ?,`telefono` = ?,`email` = ?,`direccion` = ?,`municipio` = ?,`notas` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Cliente entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getNombre() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getNombre());
        }
        if (entity.getTelefono() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTelefono());
        }
        if (entity.getEmail() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getEmail());
        }
        if (entity.getDireccion() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getDireccion());
        }
        if (entity.getMunicipio() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getMunicipio());
        }
        if (entity.getNotas() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotas());
        }
        statement.bindLong(8, entity.getId());
      }
    };
  }

  @Override
  public long insertar(final Cliente cliente) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfCliente.insertAndReturnId(cliente);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void eliminar(final Cliente cliente) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfCliente.handle(cliente);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void actualizar(final Cliente cliente) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfCliente.handle(cliente);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<Cliente> listar() {
    final String _sql = "SELECT * FROM clientes ORDER BY nombre ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
      final int _cursorIndexOfTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono");
      final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
      final int _cursorIndexOfDireccion = CursorUtil.getColumnIndexOrThrow(_cursor, "direccion");
      final int _cursorIndexOfMunicipio = CursorUtil.getColumnIndexOrThrow(_cursor, "municipio");
      final int _cursorIndexOfNotas = CursorUtil.getColumnIndexOrThrow(_cursor, "notas");
      final List<Cliente> _result = new ArrayList<Cliente>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Cliente _item;
        final String _tmpNombre;
        if (_cursor.isNull(_cursorIndexOfNombre)) {
          _tmpNombre = null;
        } else {
          _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
        }
        final String _tmpTelefono;
        if (_cursor.isNull(_cursorIndexOfTelefono)) {
          _tmpTelefono = null;
        } else {
          _tmpTelefono = _cursor.getString(_cursorIndexOfTelefono);
        }
        final String _tmpEmail;
        if (_cursor.isNull(_cursorIndexOfEmail)) {
          _tmpEmail = null;
        } else {
          _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
        }
        final String _tmpDireccion;
        if (_cursor.isNull(_cursorIndexOfDireccion)) {
          _tmpDireccion = null;
        } else {
          _tmpDireccion = _cursor.getString(_cursorIndexOfDireccion);
        }
        final String _tmpMunicipio;
        if (_cursor.isNull(_cursorIndexOfMunicipio)) {
          _tmpMunicipio = null;
        } else {
          _tmpMunicipio = _cursor.getString(_cursorIndexOfMunicipio);
        }
        final String _tmpNotas;
        if (_cursor.isNull(_cursorIndexOfNotas)) {
          _tmpNotas = null;
        } else {
          _tmpNotas = _cursor.getString(_cursorIndexOfNotas);
        }
        _item = new Cliente(_tmpNombre,_tmpTelefono,_tmpEmail,_tmpDireccion,_tmpMunicipio,_tmpNotas);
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
  public List<Cliente> buscar(final String filtro) {
    final String _sql = "SELECT * FROM clientes WHERE nombre LIKE '%' || ? || '%' ORDER BY nombre ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (filtro == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, filtro);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNombre = CursorUtil.getColumnIndexOrThrow(_cursor, "nombre");
      final int _cursorIndexOfTelefono = CursorUtil.getColumnIndexOrThrow(_cursor, "telefono");
      final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
      final int _cursorIndexOfDireccion = CursorUtil.getColumnIndexOrThrow(_cursor, "direccion");
      final int _cursorIndexOfMunicipio = CursorUtil.getColumnIndexOrThrow(_cursor, "municipio");
      final int _cursorIndexOfNotas = CursorUtil.getColumnIndexOrThrow(_cursor, "notas");
      final List<Cliente> _result = new ArrayList<Cliente>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Cliente _item;
        final String _tmpNombre;
        if (_cursor.isNull(_cursorIndexOfNombre)) {
          _tmpNombre = null;
        } else {
          _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
        }
        final String _tmpTelefono;
        if (_cursor.isNull(_cursorIndexOfTelefono)) {
          _tmpTelefono = null;
        } else {
          _tmpTelefono = _cursor.getString(_cursorIndexOfTelefono);
        }
        final String _tmpEmail;
        if (_cursor.isNull(_cursorIndexOfEmail)) {
          _tmpEmail = null;
        } else {
          _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
        }
        final String _tmpDireccion;
        if (_cursor.isNull(_cursorIndexOfDireccion)) {
          _tmpDireccion = null;
        } else {
          _tmpDireccion = _cursor.getString(_cursorIndexOfDireccion);
        }
        final String _tmpMunicipio;
        if (_cursor.isNull(_cursorIndexOfMunicipio)) {
          _tmpMunicipio = null;
        } else {
          _tmpMunicipio = _cursor.getString(_cursorIndexOfMunicipio);
        }
        final String _tmpNotas;
        if (_cursor.isNull(_cursorIndexOfNotas)) {
          _tmpNotas = null;
        } else {
          _tmpNotas = _cursor.getString(_cursorIndexOfNotas);
        }
        _item = new Cliente(_tmpNombre,_tmpTelefono,_tmpEmail,_tmpDireccion,_tmpMunicipio,_tmpNotas);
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
  public int contarClientes() {
    final String _sql = "SELECT COUNT(*) FROM clientes";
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
