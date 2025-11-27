package com.arlys.englishlab.Controller;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;

public class aprender_numeros extends AppCompatActivity {

    MediaPlayer sonido;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_aprender_numeros);

    }
    public void sonarcero (View view ){
        sonido = MediaPlayer.create(this, R.raw.cero);
        sonido.start();
    };
    public void sonaruno (View view ){
        sonido = MediaPlayer.create(this, R.raw.uno);
        sonido.start();
    };
    public void sonardos (View view ){
        sonido = MediaPlayer.create(this, R.raw.dos);
        sonido.start();
    };
    public void sonartres (View view ){
        sonido = MediaPlayer.create(this, R.raw.tres);
        sonido.start();
    };
    public void sonarcuatro (View view ){
        sonido = MediaPlayer.create(this, R.raw.cuatro);
        sonido.start();
    };
    public void sonarcinco (View view ){
        sonido = MediaPlayer.create(this, R.raw.cinco);
        sonido.start();
    };
    public void sonarseis (View view ){
        sonido = MediaPlayer.create(this, R.raw.seis);
        sonido.start();
    };
    public void sonarsiete (View view ){
        sonido = MediaPlayer.create(this, R.raw.siete);
        sonido.start();
    };
    public void sonaroche (View view ){
        sonido = MediaPlayer.create(this, R.raw.ocho);
        sonido.start();
    };
    public void sonarueve (View view ){
        sonido = MediaPlayer.create(this, R.raw.nueve);
        sonido.start();
    };

}
