package com.ispc.holamundo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvBienvenida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Enlazamos el TextView con su componente del XML
        tvBienvenida = findViewById(R.id.tvBienvenida);

        // 2. Recuperamos el dato enviado desde LoginActivity
        if (getIntent() != null && getIntent().hasExtra(LoginActivity.EXTRA_USUARIO)) {

            String nombreUsuario = getIntent().getStringExtra(LoginActivity.EXTRA_USUARIO);

            // 3. Mostramos el mensaje personalizado
            tvBienvenida.setText("¡Bienvenido/a, " + nombreUsuario + "!");
        }
    }
}