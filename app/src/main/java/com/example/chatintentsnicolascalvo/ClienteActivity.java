package com.example.chatintentsnicolascalvo;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class ClienteActivity extends AppCompatActivity {

    private TextView tvHistorialCliente;
    private EditText etMensajeCliente;
    private Button btnEnviarCliente;
    private static String historial = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cliente);

        tvHistorialCliente = findViewById(R.id.tvHistorialCliente);
        etMensajeCliente = findViewById(R.id.etMensajeCliente);
        btnEnviarCliente = findViewById(R.id.btnEnviarCliente);

        // Recuperar historial si viene desde el intent
        String recibido = getIntent().getStringExtra("HISTORIAL");
        if (recibido != null) {
            historial = recibido;
        }

        tvHistorialCliente.setText(historial);

        btnEnviarCliente.setOnClickListener(v -> {
            String mensaje = "Cliente: " + etMensajeCliente.getText().toString();
            historial += mensaje + "\n";
            etMensajeCliente.setText("");

            Intent intent = new Intent(ClienteActivity.this, EmpleadoActivity.class);
            intent.putExtra("HISTORIAL", historial);
            startActivity(intent);
        });
    }
}
