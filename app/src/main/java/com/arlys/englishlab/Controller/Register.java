package com.arlys.englishlab.Controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.arlys.englishlab.R;
import com.arlys.englishlab.Model.Datos;
import com.arlys.englishlab.Model.Manager;

public class Register extends AppCompatActivity {

    Manager manager;
    EditText edtNombre, edtnickname, edtEdad, edtapellido ;
    Spinner spcolegio;
    RadioGroup rgSexo;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // ENLAZAR ELEMENTOS
        rgSexo = findViewById(R.id.rgSexo);
        edtNombre = findViewById(R.id.etNombre);
        edtnickname = findViewById(R.id.etnickname);
        edtEdad = findViewById(R.id.etedad);
        edtapellido = findViewById(R.id.etApellido);
        spcolegio = findViewById(R.id.spcolegio);
        btnGuardar = findViewById(R.id.btnRegistrar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent enviar = new Intent(Register.this, MenuInicio.class);
                startActivity(enviar);


                manager = new Manager(Register.this);

                // CAPTURAR DATOS
                String nombre = edtNombre.getText().toString();
                String nickname = edtnickname.getText().toString();
                String apellido = edtapellido.getText().toString();
                String colegio = spcolegio.getSelectedItem().toString();


                int edad = Integer.parseInt(edtEdad.getText().toString());

                int selectedId = rgSexo.getCheckedRadioButtonId();
                RadioButton radioButton = findViewById(selectedId);
                String sexo = radioButton.getText().toString();


                Datos datos = new Datos(nombre, apellido, nickname, edad, colegio, sexo);

                // INSERTAR EN BD
                long resultado = manager.insertData(datos);

                if (resultado > 0) {
                    Toast.makeText(Register.this, "Datos insertados correctamente", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Register.this, "Datos NO insertados", Toast.LENGTH_SHORT).show();
                }


            }
        });
    }
}
