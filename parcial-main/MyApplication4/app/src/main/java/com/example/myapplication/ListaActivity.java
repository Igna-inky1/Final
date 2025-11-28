package com.example.myapplication;

import android.content.DialogInterface;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import database.DBHelper;

import java.util.ArrayList;

public class ListaActivity extends AppCompatActivity {

    ListView listNotas;
    DBHelper dbHelper;
    ArrayList<String> lista;
    ArrayList<Integer> ids;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        listNotas = findViewById(R.id.listNotas);
        dbHelper = new DBHelper(this);

        cargarNotas();

        listNotas.setOnItemClickListener((parent, view, position, id) -> {

            int idNota = ids.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Eliminar nota")
                    .setMessage("¿Desea eliminar esta nota?")
                    .setPositiveButton("Sí", (dialog, which) -> {
                        dbHelper.eliminarNota(idNota);
                        cargarNotas();
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }

    private void cargarNotas() {
        Cursor cursor = dbHelper.obtenerNotas();
        lista = new ArrayList<>();
        ids = new ArrayList<>();

        while (cursor.moveToNext()) {
            ids.add(cursor.getInt(0));
            lista.add(cursor.getString(1));
        }

        listNotas.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista));
    }
}
