package com.ispc.holamundo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    // Clave con la que viaja el dato hacia MainActivity
    public static final String EXTRA_USUARIO = "EXTRA_USUARIO";

    // Declaramos los componentes de la interfaz
    private EditText etUsuario;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // 1. Enlazamos cada variable Java con su componente del XML
        etUsuario  = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnLogin   = findViewById(R.id.btnLogin);

        // 2. Quedamos a la escucha del clic sobre el botón
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // 3. Leemos lo que el usuario escribió
                String usuario  = etUsuario.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                // 4. Validamos que ningún campo esté vacío
                if (!usuario.isEmpty() && !password.isEmpty()) {

                    // 5. Creamos el Intent hacia MainActivity
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);

                    // 6. Adjuntamos el nombre de usuario al Intent
                    intent.putExtra(EXTRA_USUARIO, usuario);

                    // 7. Abrimos la nueva pantalla
                    startActivity(intent);

                    // 8. Cerramos el Login
                    finish();

                } else {
                    // Si falta algún dato, mostramos un aviso
                    Toast.makeText(
                            LoginActivity.this,
                            "Por favor complete todos los campos",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}