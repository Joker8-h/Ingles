package com.arlys.englishlab.Controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;

public class MenuInicio extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_menu_inicio);



    };
    public void irAprender(View view) {
        Intent siguiente = new Intent(MenuInicio.this, menuaprender.class);
        startActivity(siguiente);
    };
    public void irjugar(View view) {
        Intent siguiente = new Intent(MenuInicio.this, Juega_english.class);
        startActivity(siguiente);
    };

}