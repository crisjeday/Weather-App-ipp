package com.example.teclabweatherapp;

import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainList), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String[] ciudades = {"Buenos Aires", "Tokio", "Nueva York", "París", "Sídney"};
        String[] paises = {"Argentina", "Japón", "Estados Unidos", "Francia", "Australia"};
        String[] emojis = {"🌎", "🌏", "🗽", "🗼", "🦘"};
        String[] temperaturas = {"18°C", "22°C", "15°C", "12°C", "20°C"};

        ListView lvCiudades = findViewById(R.id.lvCiudades);
        MyAdapter adapter = new MyAdapter(this, ciudades, paises, emojis, temperaturas);
        lvCiudades.setAdapter(adapter);
    }
}
