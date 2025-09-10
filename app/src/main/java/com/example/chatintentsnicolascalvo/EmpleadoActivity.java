package com.example.chatintentsnicolascalvo;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class EmpleadoActivity extends AppCompatActivity {

    private TextView tvHistorialEmpleado;
    private EditText etMensajeEmpleado;
    private Button btnEnviarEmpleado;
    private static String historial = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empleado);

        tvHistorialEmpleado = findViewById(R.id.tvHistorialEmpleado);
        etMensajeEmpleado = findViewById(R.id.etMensajeEmpleado);
        btnEnviarEmpleado = findViewById(R.id.btnEnviarEmpleado);

        // Recuperar historial del intent
        String recibido = getIntent().getStringExtra("HISTORIAL");
        if (recibido != null) {
            historial = recibido;
        }

        tvHistorialEmpleado.setText(historial);

        btnEnviarEmpleado.setOnClickListener(v -> {
            String mensaje = "Empleado: " + etMensajeEmpleado.getText().toString();
            historial += mensaje + "\n";
            etMensajeEmpleado.setText("");

            Intent intent = new Intent(EmpleadoActivity.this, ClienteActivity.class);
            intent.putExtra("HISTORIAL", historial);
            startActivity(intent);
        });
    }
}
