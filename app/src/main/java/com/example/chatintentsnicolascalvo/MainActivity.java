package com.example.chatintentsnicolascalvo;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnCliente, btnEmpleado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCliente = findViewById(R.id.btnCliente);
        btnEmpleado = findViewById(R.id.btnEmpleado);

        btnCliente.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ClienteActivity.class);
            startActivity(i);
        });

        btnEmpleado.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, EmpleadoActivity.class);
            startActivity(i);
        });
    }
}
