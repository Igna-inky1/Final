package database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "WikiGames.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "usuario TEXT," +
                "password TEXT)");

        db.execSQL("CREATE TABLE notas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "texto TEXT)");

        db.execSQL("INSERT INTO usuarios(usuario, password) VALUES('admin', '1234')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        db.execSQL("DROP TABLE IF EXISTS notas");
        onCreate(db);
    }

    // LOGIN
    public boolean checkUser(String usuario, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM usuarios WHERE usuario=? AND password=?",
                new String[]{usuario, password});
        boolean existe = cursor.getCount() > 0;
        cursor.close();
        return existe;
    }

    // INSERTAR NOTA
    public boolean insertarNota(String texto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("texto", texto);
        long result = db.insert("notas", null, cv);
        return result != -1;
    }

    // OBTENER NOTAS
    public Cursor obtenerNotas() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM notas", null);
    }

    // ELIMINAR NOTA
    public boolean eliminarNota(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int filas = db.delete("notas", "id=?", new String[]{String.valueOf(id)});
        return filas > 0;
    }
}