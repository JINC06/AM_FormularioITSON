package mx.edu.itson.primerproyecto;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etIdentificador;
    private EditText etContrasenia;
    private Button btnIniciarSesion;

    //Método inicial
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Inicializar los campos
        etIdentificador = findViewById(R.id.etIdentificador);
        etContrasenia = findViewById(R.id.etContrasenia);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);

        //Accion al boton
        btnIniciarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                //Obtengo los valores almacenados en los campos de texto
                String id = etIdentificador.getText().toString();
                String contra = etContrasenia.getText().toString();
                String saludo = "Hola " + id + " con contraseña " + contra;

                Toast.makeText(MainActivity.this, saludo, Toast.LENGTH_LONG).show();
            }
        });

    }

}