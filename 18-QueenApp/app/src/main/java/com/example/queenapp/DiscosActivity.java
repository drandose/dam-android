package com.example.queenapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DiscosActivity extends AppCompatActivity {

    private Spinner spinnerDestinos, spinnerAlbumes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_discos);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spinnerAlbumes = findViewById(R.id.spinnerAlbumes);
        spinnerDestinos = findViewById(R.id.spinnerDestinos);
        spinnerDestinos.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Navegacion.irA(DiscosActivity.this, position, 4);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        spinnerDestinos.setSelection(0);
    }

    public void verDetalle(View v) {
        int posicion = spinnerAlbumes.getSelectedItemPosition();

        Intent intent = new Intent(this, DetalleDiscoActivity.class);
        intent.putExtra("titulo", getResources().getStringArray(R.array.albumes)[posicion]);
        intent.putExtra("anio", getResources().getStringArray(R.array.anios)[posicion]);
        intent.putExtra("descripcion", getResources().getStringArray(R.array.descripciones)[posicion]);
        startActivity(intent);
    }
}