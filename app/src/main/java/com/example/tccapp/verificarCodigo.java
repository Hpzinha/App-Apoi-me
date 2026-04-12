package com.example.tccapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.tccapp.services.UsuarioService;

public class verificarCodigo extends Activity {
    private String email;
    private TextView txtVerificar;
    private Button btnVerificar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.codigo_verificar);

        SharedPreferences prefs = getSharedPreferences("Email", MODE_PRIVATE);
        email = prefs.getString("email", "");
        txtVerificar = findViewById(R.id.txtVerificar);
        btnVerificar = findViewById(R.id.btnVerificar);

        btnVerificar.setOnClickListener(v->{
            String codigo = txtVerificar.getText().toString();

            new UsuarioService().verificarCodigo(email, codigo, new UsuarioService.ServiceCallback<String>() {
                @Override
                public void onSuccess(String mensagem) {
                    Toast.makeText(verificarCodigo.this, mensagem, Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(verificarCodigo.this, telaLogin.class));
                    finish();
                }

                @Override
                public void onError(String erro) {
                    Toast.makeText(verificarCodigo.this, erro, Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}