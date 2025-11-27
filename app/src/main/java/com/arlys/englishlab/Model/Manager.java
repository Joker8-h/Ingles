package com.arlys.englishlab.Model;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class Manager {
    private ConexionBd conexionBd;
    private SQLiteDatabase db;

    public Manager(Context context) {
        conexionBd = new ConexionBd(context);
    }

    public void openBdWr() {
        db=conexionBd.getWritableDatabase();
    }
    public void openBdRd() {
        db=conexionBd.getReadableDatabase();
    };
    public void closeBd() {
        db.close();
    }

    public long insertData(Datos datos){
        openBdWr();
        ContentValues values=new ContentValues();
        values.put("NOMBRE",datos.getNombre());
        values.put("APELLIDO",datos.getApellido());
        values.put("NICKNAME",datos.getNickname());
        values.put("EDAD",datos.getEdad());
        values.put("COLEGIO",datos.getColegio());
        values.put("SEXO",datos.getSexo());


        long id=db.insert("DATOS",null,values);

        return id;
    }


};




