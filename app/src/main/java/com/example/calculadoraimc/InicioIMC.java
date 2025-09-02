package com.example.calculadoraimc;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class InicioIMC extends AppCompatActivity {

    private EditText et_usuario, et_contrasena;
    private Button btn_iniciar_sesion;

    // Usuario y contraseña definidos
    private final String USUARIO_VALIDO = "John";
    private final String CONTRASENA_VALIDA = "1202";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_imc);

        et_usuario = (EditText) findViewById(R.id.et_usuario);
        et_contrasena = (EditText) findViewById(R.id.et_contrasena);
        btn_iniciar_sesion = (Button) findViewById(R.id.btn_iniciar_sesion);

        btn_iniciar_sesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validarLogin();
            }
        });
    }

    private void validarLogin() {
        String usuarioIngresado = et_usuario.getText().toString().trim();
        String contrasenaIngresada = et_contrasena.getText().toString().trim();

        // Validar que no estén vacíos
        if (usuarioIngresado.isEmpty() || contrasenaIngresada.isEmpty()) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validar usuario y contraseña
        if (!usuarioIngresado.equals(USUARIO_VALIDO) || !contrasenaIngresada.equals(CONTRASENA_VALIDA)) {
            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Si son correctos, más adelante pondremos qué hacer
        Toast.makeText(this, "Datos correctos", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(InicioIMC.this, MainActivity.class);
        intent.putExtra("USUARIO", usuarioIngresado); //  enviamos el usuario
        startActivity(intent);
    }
}
