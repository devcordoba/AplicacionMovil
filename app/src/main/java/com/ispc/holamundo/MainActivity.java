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

        tvBienvenida = findViewById(R.id.tvBienvenida);

        // Recibir el nombre de usuario enviado desde LoginActivity
        String nombreUsuario = getIntent().getStringExtra("EXTRA_USUARIO");

        if (nombreUsuario == null || nombreUsuario.isEmpty()) {
            nombreUsuario = "Usuario";
        }

        tvBienvenida.setText("¡Hola, " + nombreUsuario + "!");
    }
}