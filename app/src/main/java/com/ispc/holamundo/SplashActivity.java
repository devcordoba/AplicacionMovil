package com.ispc.holamundo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Temporizador para cambiar la pantalla automaticamente pasados 2.5 segundos.
        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {
                // Crear el intent explicito hacia LoginActivity.xml
                Intent intent = new Intent(
                        SplashActivity.this,
                        LoginActivity.class
                );

                startActivity(intent);

                // Cerrar el SplashActivity para que el usuario
                // no pueda volver al presionar el boton de volver atras
                finish();
            }
        }, 2500);
    }
}