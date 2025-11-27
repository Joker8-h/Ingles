package com.arlys.englishlab.Controller;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;

public class menuaprender extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.menuaprender);


    }

    ;

    public void IrColores(View view) {
        Intent siguiente = new Intent(menuaprender.this, aprender_colores.class);
        startActivity(siguiente);
    };
    public void IrAnimales(View view) {
        Intent siguiente = new Intent(menuaprender.this, Aprender_animales.class);
        startActivity(siguiente);
    };
    public void IrFiguras(View view) {
        Intent siguiente = new Intent( menuaprender.this, aprender_figuras.class);
        startActivity(siguiente);
    };
    public void IrNumeros(View view) {
        Intent siguiente = new Intent(menuaprender.this, aprender_numeros.class);
        startActivity(siguiente);
    };

}
