package com.example.tccapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.entity.Usuarios;
import com.example.tccapp.util.MenuLateral;
import com.google.android.material.navigation.NavigationView;

public class telaLogin extends AppCompatActivity {

    private UsuarioService usuarioService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tela_login);

        usuarioService = new UsuarioService();

        // MENU
        DrawerLayout drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        ImageView btnMenu = findViewById(R.id.btnMenu);
        ImageView logoInicio = findViewById(R.id.logo_inicio);

        // ABRIR MENU
        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // LOGO VOLTAR PARA HOME
        logoInicio.setOnClickListener(v -> {
            Intent intent = new Intent(telaLogin.this, pagina_inicial.class);
            startActivity(intent);
            finish();
        });

        // CAMPOS
        EditText edtLogin = findViewById(R.id.txtEmail);
        EditText edtSenha = findViewById(R.id.txtSenha);
        EditText edtCodigo = findViewById(R.id.txtAcesso);

        Button btLogin = findViewById(R.id.btnCriar);
        Button btCadastrarL = findViewById(R.id.btCadastrarL);

        TextView txtEsqueciSenha = findViewById(R.id.esqueciSenha);

        // BOTÃO LOGIN
        btLogin.setOnClickListener(v -> {
            String email = edtLogin.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();
            String codigoStr = edtCodigo.getText().toString().trim();

            if (email.isEmpty()) {
                edtLogin.setError("Digite o email");
                return;
            }
            if (senha.isEmpty()) {
                edtSenha.setError("Digite a senha");
                return;
            }
            if (codigoStr.isEmpty()) {
                edtCodigo.setError("Digite o código");
                return;
            }

            int codigo = Integer.parseInt(codigoStr);
            Usuarios userRequest = new Usuarios(email, senha, codigo);

            btLogin.setEnabled(false);
            btLogin.setText("Entrando...");

            // Usando o ServiceCallback com o tipo LoginResponse
            usuarioService.login(userRequest, new UsuarioService.ServiceCallback<UsuarioService.LoginResponse>() {
                @Override
                public void onSuccess(UsuarioService.LoginResponse resposta) {
                    Usuarios userLogado = resposta.getUsuario();

                    Toast.makeText(telaLogin.this, "Bem-vindo, " + userLogado.getNome(), Toast.LENGTH_SHORT).show();

                    SharedPreferences prefs = getSharedPreferences("usuario", MODE_PRIVATE);
                    SharedPreferences.Editor editor = prefs.edit();

                    editor.putBoolean("logado", true);
                    editor.putInt("id", userLogado.getId());
                    editor.putString("nome", userLogado.getNome());
                    editor.putString("email", userLogado.getEmail());
                    editor.putInt("chave", userLogado.getChave());
                    editor.apply();

                    startActivity(new Intent(telaLogin.this, pagina_inicial.class));
                    finish();
                }

                @Override
                public void onError(String erro) {
                    btLogin.setEnabled(true);
                    btLogin.setText("Entrar");
                    Toast.makeText(telaLogin.this, erro, Toast.LENGTH_LONG).show();
                }
            });
        });

        // BOTÃO CADASTRAR
        btCadastrarL.setOnClickListener(v -> {
            Intent intent = new Intent(telaLogin.this, cadastro.class);
            startActivity(intent);
        });

        // ESQUECI SENHA
        txtEsqueciSenha.setOnClickListener(v -> {
            Intent intent = new Intent(telaLogin.this, PaginaEsqueciSenha.class);
            startActivity(intent);
        });

        // VERIFICAR LOGIN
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

        // CLIQUES DO MENU
        navigationView.setNavigationItemSelectedListener(item -> {
            return MenuLateral.trocarTela(
                    item.getItemId(),
                    this,
                    drawerLayout,
                    getSharedPreferences("app_prefs", MODE_PRIVATE)
            );
        });
    }
}