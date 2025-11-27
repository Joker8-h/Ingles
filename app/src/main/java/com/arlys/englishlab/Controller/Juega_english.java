package com.arlys.englishlab.Controller;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

import com.arlys.englishlab.R;

public class Juega_english extends AppCompatActivity {

    RadioGroup rgFastestAnimal;
    CheckBox cbEagle, cbPenguin, cbBat;
    Spinner spnMoo;
    Button btnCheck;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juega_english);

        rgFastestAnimal =findViewById(R.id.rgFastestAnimal);

        cbEagle = findViewById(R.id.cbEagle);
        cbPenguin = findViewById(R.id.cbPenguin);
        cbBat = findViewById(R.id.cbBat);

        spnMoo = findViewById(R.id.spnMoo);
        btnCheck = findViewById(R.id.btnCheck);
        txtResult = findViewById(R.id.txtResult);

        // Opciones del spinner
        String[] animals = {"Cat", "Lion", "Cow", "Sheep"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, animals);

        spnMoo.setAdapter(adapter);

        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswers();
            }
        });
    }

    private void checkAnswers() {
        int score = 0;

        // 🔹 Pregunta 1 (RadioButton): fastest animal
        int selected = rgFastestAnimal.getCheckedRadioButtonId();
        if (selected == R.id.rbCheetah)
            score++;

        // 🔹 Pregunta 2 (CheckBox): animals that can fly
        if (cbEagle.isChecked() && cbBat.isChecked() && !cbPenguin.isChecked())
            score++;

        // 🔹 Pregunta 3 (Spinner): who says Moo?
        String selectedAnimal = spnMoo.getSelectedItem().toString();
        if (selectedAnimal.equals("Cow"))
            score++;

        // Mostrar resultado
        txtResult.setText("You scored: " + score + " / 3");
    }
}