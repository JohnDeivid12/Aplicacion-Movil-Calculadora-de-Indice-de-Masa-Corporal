package com.example.calculadoraimc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText et_peso;
    private EditText et_altura;
    private Button btn_calcular;
    private  String usuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Crear la conexion entre la parte logica y grafica
        et_peso= (EditText) findViewById(R.id.text_peso); // R. Hace mapeo de la carpeta res para buscar id
        et_altura= (EditText) findViewById(R.id.text_altura);
        // Recibir usuario desde el login
        usuario = getIntent().getStringExtra("USUARIO");
    }
    public void CalcularImc(View view) {
        double altura = Double.parseDouble(et_altura.getText().toString());
        double peso = Double.parseDouble(et_peso.getText().toString());
        double imc = peso /(altura * altura);

        String imcFormateado = String.format("%.2f", imc);

        String recomendacion;

        if(imc < 18.5) {
            recomendacion = "¡Peso bajo! (Peso Pluma), debes consumir más proteína, algo de carbohidratos";
        } else if(imc >= 18.5 && imc < 24.9) {
            recomendacion = "¡Peso Normal! (Saludable), sigue así";
        } else if(imc >= 25 && imc < 29.9) {
            recomendacion = "¡Sobrepeso! (llenito de amor), se recomienda hacer más ejercicio";
        } else {
            recomendacion = "¡Obesidad! (Aceptando el reto), debes cambiar tus hábitos, ir al medico";
        }

        // Lanzar la activity de resultados
        Intent intent = new Intent(MainActivity.this, ResultadosIMC.class);
        intent.putExtra("IMC", imcFormateado);
        intent.putExtra("USUARIO", usuario);
        intent.putExtra("RECOMENDACION", recomendacion);
        startActivity(intent);
    }
}