package com.example.queenapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ValoracionActivity extends AppCompatActivity {

    private RatingBar barraValoracion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_valoracion);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView textoTitulo = findViewById(R.id.textoTitulo);
        barraValoracion = findViewById(R.id.barraValoracion);
        textoTitulo.setText(getIntent().getStringExtra("titulo"));
    }

    public void enviarValoracion(View v) {
        Intent datos = new Intent();
        datos.putExtra("valoracion", (int) barraValoracion.getRating());
        setResult(RESULT_OK, datos);
        finish();
    }
}