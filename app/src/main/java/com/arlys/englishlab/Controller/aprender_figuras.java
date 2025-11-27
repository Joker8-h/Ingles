package com.arlys.englishlab.Controller;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;

public class aprender_figuras extends AppCompatActivity {

    MediaPlayer sonido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_aprender_figuras);
    }

    public void sonarcuadrado(View view) {
        sonido = MediaPlayer.create(this, R.raw.cuadrado);
        sonido.start();
    }

    ;

    public void sonarcirculo(View view) {
        sonido = MediaPlayer.create(this, R.raw.circulo);
        sonido.start();
    }

    ;

    public void sonartriangulo(View view) {
        sonido = MediaPlayer.create(this, R.raw.triangulo);
        sonido.start();
    }

    ;

    public void sonarrectangulo(View view) {
        sonido = MediaPlayer.create(this, R.raw.rectangulo);
        sonido.start();
    }
}

