package com.example.tccapp;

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

import com.example.tccapp.entity.Usuarios;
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
                Toast.makeText(this,"As senhas não coincidem",Toast.LENGTH_SHORT).show();
                return;
            }

            Usuarios user = new Usuarios();

            user.setNome(nome);
            user.setEmail(email);
            user.setCelular(celular);
            user.setSenha(senha);
            user.setImagem("");

            btCadastrar2.setEnabled(false);
            btCadastrar2.setText("Enviando...");

            usuarioService.cadastrar(user, new UsuarioService.ServiceCallback() {

                @Override
                public void onSuccess(String mensagem) {

                    Toast.makeText(cadastro.this,"Cadastro realizado!",Toast.LENGTH_SHORT).show();

                    startActivity(new Intent(cadastro.this, telaLogin.class));

                    finish();
                }

                @Override
                public void onError(String erro) {

                    btCadastrar2.setEnabled(true);
                    btCadastrar2.setText("Cadastrar");

                    Toast.makeText(cadastro.this,erro,Toast.LENGTH_LONG).show();
                }

            });

        });

        // CONTROLE MENU

        SharedPreferences prefs = getSharedPreferences("usuario", MODE_PRIVATE);
        boolean logado = prefs.getBoolean("logado", false);

        if (logado) {

            navigationView.getMenu().findItem(R.id.nav_login).setVisible(false);
            navigationView.getMenu().findItem(R.id.nav_cadastro).setVisible(false);
            navigationView.getMenu().findItem(R.id.nav_sair).setVisible(true);

        } else {

            navigationView.getMenu().findItem(R.id.nav_login).setVisible(true);
            navigationView.getMenu().findItem(R.id.nav_cadastro).setVisible(true);
            navigationView.getMenu().findItem(R.id.nav_sair).setVisible(false);

        }

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {

                startActivity(new Intent(this, pagina_inicial.class));

            }
            else if (id == R.id.nav_sobre) {

                startActivity(new Intent(this, sobre.class));

            }
            else if (id == R.id.nav_login) {

                startActivity(new Intent(this, telaLogin.class));

            }
            else if (id == R.id.nav_contato) {

                startActivity(new Intent(this, contato.class));

            }
            else if (id == R.id.nav_cadastro) {

                Toast.makeText(this, "Você já está em cadastro", Toast.LENGTH_SHORT).show();

            }
            else if (id == R.id.nav_sair) {

                SharedPreferences.Editor editor = prefs.edit();
                editor.putBoolean("logado", false);
                editor.apply();

                Toast.makeText(this,"Você saiu da conta",Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, pagina_inicial.class));
                finish();
            }
            else if (id == R.id.nav_historico) {

                startActivity(new Intent(this, historico_servico.class));

            }
            else if (id == R.id.nav_chat) {

                startActivity(new Intent(this, Chat.class));

            }

            else if (id == R.id.nav_anunciar) {

                startActivity(new Intent(this, anuncio.class)); //colocar em tds as paginas

            }

            else if (id == R.id.nav_contratar) {

                startActivity(new Intent(this, pagina_servicos.class)); //colocar em tds as paginas

            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

    }
}