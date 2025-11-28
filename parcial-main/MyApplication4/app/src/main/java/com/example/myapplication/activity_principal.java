package com.example.myapplication;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import database.DBHelper;

public class activity_principal extends AppCompatActivity {

    EditText inputTexto;
    Button btnGuardar, btnVerLista;
    TextView txtRegistros;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);

        inputTexto = findViewById(R.id.inputTexto);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerLista = findViewById(R.id.btnVerLista);

        txtRegistros = findViewById(R.id.txtRegistros);

        dbHelper = new DBHelper(this);

        btnGuardar.setOnClickListener(v -> {
            String texto = inputTexto.getText().toString();

            if (texto.isEmpty()) {
                Toast.makeText(this, "Ingrese un texto", Toast.LENGTH_SHORT).show();
                return;
            }

            if (dbHelper.insertarNota(texto)) {
                Toast.makeText(this, "Nota guardada", Toast.LENGTH_SHORT).show();
                mostrarRegistros();
            }
        });

        btnVerLista.setOnClickListener(v -> {
            Intent i = new Intent(activity_principal.this, ListaActivity.class);
            startActivity(i);
        });

        mostrarRegistros();
    }

    private void mostrarRegistros() {
        Cursor cursor = dbHelper.obtenerNotas();
        StringBuilder builder = new StringBuilder();

        while (cursor.moveToNext()) {
            builder.append(cursor.getInt(0))
                    .append(" - ")
                    .append(cursor.getString(1))
                    .append("\n");
        }

        txtRegistros.setText(builder.toString());
    }
}