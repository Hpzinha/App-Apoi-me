package com.example.tccapp;

import android.content.Intent;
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
                    Toast.makeText(cadastro.this, "Verifique seu e-mail!", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(cadastro.this, verificarCodigo.class);
                    intent.putExtra("email", email);
                    startActivity(intent);
                    finish();
                }

                @Override
                public void onError(String erro) {
                    btCadastrar2.setEnabled(true);
                    btCadastrar2.setText("Cadastrar");
                    Toast.makeText(cadastro.this, erro, Toast.LENGTH_LONG).show();
                }
            });
        });

        // Barra de navegação do mennu lateral
        MenuLateral.configurar(
                navigationView,
                drawerLayout,
                this
        );
    }
}