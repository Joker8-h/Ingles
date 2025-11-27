package com.arlys.englishlab.Controller;



import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;

public class Aprender_animales extends AppCompatActivity {

    MediaPlayer sonido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_aprender_animales);
    }
    public void sonarcastor(View view) {
        sonido = MediaPlayer.create(this, R.raw.castor);
        sonido.start();
    };
    public void sonarelefante(View view) {
        sonido = MediaPlayer.create(this, R.raw.elefante);
        sonido.start();
    };
    public void sonarmono(View view) {
        sonido = MediaPlayer.create(this, R.raw.mono);
        sonido.start();
    }

}