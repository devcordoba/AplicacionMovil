    package com.ispc.holamundo;

    import android.content.Intent;
    import android.os.Bundle;
    import android.os.Handler;
    import android.os.Looper;

    import androidx.appcompat.app.AppCompatActivity;

    public class SplashActivity extends AppCompatActivity {

        // Tiempo de espera en milisegundos (2500 ms = 2,5 segundos)
        private static final int DURACION_SPLASH = 2500;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);

            // 1. Cargamos el layout de esta pantalla
            setContentView(R.layout.activity_splash);

            // 2. Programamos una tarea para dentro de 2,5 segundos
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                @Override
                public void run() {

                    // 3. Creamos el Intent explícito hacia LoginActivity
                    Intent intent = new Intent(SplashActivity.this, LoginActivity.class);
                    startActivity(intent);

                    // 4. Cerramos el Splash para que no vuelva con el botón Atrás
                    finish();
                }
            }, DURACION_SPLASH);
        }
    }