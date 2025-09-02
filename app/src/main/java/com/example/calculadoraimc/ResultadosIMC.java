package com.example.calculadoraimc;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.ImageView;

public class ResultadosIMC extends AppCompatActivity {

    private TextView tvImc, tvUsuario, tvRecomendacion;
    private ImageView imgEstado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados_imc);

        tvImc = findViewById(R.id.tv_imc);
        tvUsuario = findViewById(R.id.tv_usuario);
        tvRecomendacion = findViewById(R.id.tv_recomendacion);
        imgEstado = findViewById(R.id.img_estado);

        // Obtener datos del Intent
        String imcStr = getIntent().getStringExtra("IMC");
        String usuario = getIntent().getStringExtra("USUARIO");
        String recomendacion = getIntent().getStringExtra("RECOMENDACION");

        // Mostrar datos en los TextView
        tvImc.setText("Tu Índice de Masa Corporal (IMC) es de: " + imcStr);
        tvUsuario.setText("Gracias " + usuario + " por usar nuestra Calculadora IMC");
        tvRecomendacion.setText("Nuestras recomendaciones para ti: " + recomendacion);

        // Convertir IMC a número para decidir imagen
        double imc = Double.parseDouble(imcStr);

        if (imc < 18.5) {
            imgEstado.setImageResource(R.drawable.imc_bajopeso);
        } else if (imc >= 18.5 && imc < 24.9) {
            imgEstado.setImageResource(R.drawable.imc_normal);
        } else if (imc >= 25 && imc < 29.9) {
            imgEstado.setImageResource(R.drawable.imc_sobrepeso);
        } else {
            imgEstado.setImageResource(R.drawable.imc_obesidad);
        }
    }
}
