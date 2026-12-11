package com.example.queenapp;

import android.app.Activity;
import android.content.Intent;

public class Navegacion {

    public static void irA(Activity pantalla, int posicion, int posicionActual) {
        if (posicion == 0 || posicion == posicionActual) {
            return;
        }

        Intent intent = null;

        if (posicion == 1) {
            intent = new Intent(pantalla, OpcionesActivity.class);
        } else if (posicion == 2) {
            intent = new Intent(pantalla, HistoriaActivity.class);
        } else if (posicion == 3) {
            intent = new Intent(pantalla, GrupoActivity.class);
        } else if (posicion == 4) {
            intent = new Intent(pantalla, DiscosActivity.class);
        } else if (posicion == 5) {
            intent = new Intent(pantalla, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        }

        pantalla.startActivity(intent);
    }
}