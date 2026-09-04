package com.ispc.holamundo;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends AppCompatActivity {
    // Declaramos los componentes
    private EditText etUsuario;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 1. Enlazar componentes de Java con su ID XML
        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        // 2. Crear el evento que escucha los clics del XML
        btnLogin.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                // Consultamos la informacion que tengan los campos de texto, y luego los sanitizamos.
                String Usuario = etUsuario.getText().toString().trim();
                String Password = etPassword.getText().toString().trim();

                // Validemos que los campos no esten vacios
                if(!Usuario.isEmpty() && !Password.isEmpty()) {
                    // Crear intent para ir al MainActivity
                    Intent intent = new Intent(
                            LoginActivity.this,
                            MainActivity.class
                    );

                    intent.putExtra(
                            "EXTRA_USUARIO",
                            Usuario
                    );

                    startActivity(intent);
                    // Cerremos la pantalla del login al finalizar
                    finish();
                }
                else {
                    // Mostremos un mensaje de advertencia en caso de fallar la validacion
                    Toast.makeText(
                            LoginActivity.this,
                            "Por favor completa todos los campos requeridos.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}