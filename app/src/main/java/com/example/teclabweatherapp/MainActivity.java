package com.example.teclabweatherapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvBienvenida = findViewById(R.id.tvBienvenida);
        Button btnPronosticoActual = findViewById(R.id.btnPronosticoActual);
        Button btnListadoCiudades = findViewById(R.id.btnListadoCiudades);

        tvBienvenida.setText(Constantes.BIENVENIDA);
        btnPronosticoActual.setText(Constantes.BTN_PRONOSTICO_ACTUAL);
        btnListadoCiudades.setText(Constantes.BTN_LISTADO_CIUDADES);

        btnListadoCiudades.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListActivity.class);
            startActivity(intent);
        });
    }
}
