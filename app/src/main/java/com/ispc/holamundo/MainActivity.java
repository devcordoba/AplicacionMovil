package com.ispc.holamundo;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        TextView tvSaludo = findViewById(R.id.tvSaludo);

        String usuarioLogeado = getIntent().getStringExtra("usuarioLogeado");

        if (usuarioLogeado != null && !usuarioLogeado.isEmpty()) {
            tvSaludo.setText(getString(R.string.hello_user, usuarioLogeado));
        } else {
            tvSaludo.setText(getString(R.string.hello_generic));

        }
    }
}