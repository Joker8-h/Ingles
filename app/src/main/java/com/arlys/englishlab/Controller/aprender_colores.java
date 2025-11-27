package com.arlys.englishlab.Controller;


import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;

public class aprender_colores extends AppCompatActivity {

    MediaPlayer sonido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_aprender_colores);

    }

    public void sonarazul(View view) {
        sonido = MediaPlayer.create(this, R.raw.azul);
        sonido.start();
    }

    ;

    public void sonarverde(View view) {
        sonido = MediaPlayer.create(this, R.raw.verde);
        sonido.start();
    }

    ;

    public void sonaramarillo(View view) {
        sonido = MediaPlayer.create(this, R.raw.amarillo);
        sonido.start();
    }

    ;

    public void sonarrojo(View view) {
        sonido = MediaPlayer.create(this, R.raw.rojo);
        sonido.start();
    }
}