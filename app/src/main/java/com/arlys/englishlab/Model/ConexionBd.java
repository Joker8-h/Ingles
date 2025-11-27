package com.arlys.englishlab.Model;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ConexionBd extends SQLiteOpenHelper {

    public ConexionBd(Context context) {
        super(context, Constante.NAME_BD, null, Constante.VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE DATOS (" +
                        "NOMBRE TEXT, " +
                        "APELLIDO TEXT, " +
                        "NICKNAME TEXT, " +
                        "EDAD INTEGER, " +
                        "COLEGIO TEXT, " +
                        "SEXO TEXT)"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS DATOS");
        onCreate(db);
    }
}
