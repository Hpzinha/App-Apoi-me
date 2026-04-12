package com.example.tccapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.entity.Usuario;
import com.example.tccapp.services.UsuarioService;
import com.example.tccapp.util.MenuLateral;
import com.google.android.material.navigation.NavigationView;

import org.json.JSONObject;

public class cadastro extends AppCompatActivity {

    private UsuarioService usuarioService;

    DrawerLayout drawerLayout;
    ImageView btnMenu;
    ImageView logoInicio;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.cadastro);

        usuarioService = new UsuarioService();

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        navigationView = findViewById(R.id.navigationView);
        logoInicio = findViewById(R.id.logo_inicio);

        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // clicar no logo voltar para inicio
        logoInicio.setOnClickListener(v -> {
            startActivity(new Intent(this, pagina_inicial.class));
        });

        EditText edtNomeCad = findViewById(R.id.edtNomeCad);
        EditText edtEmailCad = findViewById(R.id.edtEmailCad);
        EditText edtCell = findViewById(R.id.edtCelular);

        EditText edtSenhaCad = findViewById(R.id.senhaCad);
        EditText edtSenhaCad2 = findViewById(R.id.senhaCad2);

        Button btCadastrar2 = findViewById(R.id.btCadastrar2);

        btCadastrar2.setOnClickListener(v -> {

            String nome = edtNomeCad.getText().toString().trim();
            String email = edtEmailCad.getText().toString().trim();
            String celular = edtCell.getText().toString().trim();

            String senha = edtSenhaCad.getText().toString();
            String senha2 = edtSenhaCad2.getText().toString();

            if (!senha.equals(senha2)) {
                Toast.makeText(this, "As senhas não coincidem", Toast.LENGTH_SHORT).show();
                return;
            }

            Usuario user = new Usuario(email, nome, senha, celular);

            btCadastrar2.setEnabled(false);
            btCadastrar2.setText("Enviando...");

            usuarioService.cadastrar(user, new UsuarioService.ServiceCallback<String>() {
                @Override
                public void onSuccess(String mensagem) {
                    // Cadastro novo: vai para verificação
                    irParaVerificacao(email);
                }

                @Override
                public void onError(String erroJson) {
                    btCadastrar2.setEnabled(true);
                    btCadastrar2.setText("Cadastrar");

                    try {
                        JSONObject json = new JSONObject(erroJson.replace("Erro: ", ""));

                        if (json.has("validar") && json.getBoolean("validar")) {
                            Toast.makeText(cadastro.this, "Finalize sua verificação!", Toast.LENGTH_SHORT).show();
                            irParaVerificacao(json.getString("email"));
                        } else {
                            Toast.makeText(cadastro.this, json.getString("erro"), Toast.LENGTH_LONG).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(cadastro.this, erroJson, Toast.LENGTH_LONG).show();
                    }
                }
            });
        });

        MenuLateral.configurar(
                navigationView,
                drawerLayout,
                this
        );
    }

    private void irParaVerificacao(String email) {
        SharedPreferences prefs = getSharedPreferences("Email", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("email", email);
        editor.apply();

        Intent intent = new Intent(cadastro.this, verificarCodigo.class);
        startActivity(intent);
    }
}