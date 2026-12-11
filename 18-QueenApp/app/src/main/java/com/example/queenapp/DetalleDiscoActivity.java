package com.example.queenapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetalleDiscoActivity extends AppCompatActivity {

    private TextView textoValoracion;
    private String titulo, anio;
    private ActivityResultLauncher<Intent> lanzador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalle_disco);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView textoTitulo = findViewById(R.id.textoTitulo);
        TextView textoAnio = findViewById(R.id.textoAnio);
        TextView textoDescripcion = findViewById(R.id.textoDescripcion);
        textoValoracion = findViewById(R.id.textoValoracion);

        titulo = getIntent().getStringExtra("titulo");
        anio = getIntent().getStringExtra("anio");
        String descripcion = getIntent().getStringExtra("descripcion");

        if (titulo == null) titulo = "Sin título";
        if (anio == null) anio = "Desconocido";
        if (descripcion == null) descripcion = "Sin descripción";

        String lineaAnio = "Año: " + anio;
        textoTitulo.setText(titulo);
        textoAnio.setText(lineaAnio);
        textoDescripcion.setText(descripcion);

        lanzador = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), resultado -> {
            if (resultado.getResultCode() == RESULT_OK && resultado.getData() != null) {
                int estrellas = resultado.getData().getIntExtra("valoracion", 0);
                String texto = "Tu valoración: " + estrellas + " estrellas";
                textoValoracion.setText(texto);
            }
        });
    }

    public void valorar(View v) {
        Intent intent = new Intent(this, ValoracionActivity.class);
        intent.putExtra("titulo", titulo);
        lanzador.launch(intent);
    }

    public void compartir(View v) {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, "Escuchando " + titulo + " (" + anio + ") de Queen");
        startActivity(Intent.createChooser(intent, "Compartir con"));
    }
}