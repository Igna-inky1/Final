package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import database.DBHelper;

public class MainActivity extends AppCompatActivity {

    EditText inputUser, inputPass;
    Button btnIngresar;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputUser = findViewById(R.id.Username);
        inputPass = findViewById(R.id.Password);
        btnIngresar = findViewById(R.id.Button);

        dbHelper = new DBHelper(this);

        btnIngresar.setOnClickListener(v -> {
            String u = inputUser.getText().toString();
            String p = inputPass.getText().toString();

            if (dbHelper.checkUser(u, p)) {
                startActivity(new Intent(MainActivity.this, activity_principal.class));
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
