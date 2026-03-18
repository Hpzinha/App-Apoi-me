package com.example.tccapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class contato extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView btnMenu;
    ImageView logoInicio;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.contato);

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        navigationView = findViewById(R.id.navigationView);
        logoInicio = findViewById(R.id.logo_inicio);

        // abrir menu
        btnMenu.setOnClickListener(v -> {
            drawerLayout.openDrawer(GravityCompat.START);
        });

        // clicar no logo voltar para inicio
        logoInicio.setOnClickListener(v -> {
            startActivity(new Intent(this, pagina_inicial.class));
        });

        // verificar login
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
            else if (id == R.id.nav_cadastro) {

                startActivity(new Intent(this, cadastro.class));

            }
            else if (id == R.id.nav_login) {

                startActivity(new Intent(this, telaLogin.class));

            }
            else if (id == R.id.nav_contato) {

                Toast.makeText(this, "Você já está em Contato", Toast.LENGTH_SHORT).show();

            }
            else if (id == R.id.nav_sair) {

                // limpar login
                SharedPreferences.Editor editor = prefs.edit();
                editor.putBoolean("logado", false);
                editor.apply();

                Toast.makeText(this, "Você saiu da conta", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, pagina_inicial.class));
                finish();
            }
            else if (id == R.id.nav_historico) {

                startActivity(new Intent(this, historico_servico.class));

            }else if (id == R.id.nav_anunciar) {

                startActivity(new Intent(this, anuncio.class)); //colocar em tds as paginas

            }
            else if (id == R.id.nav_chat) {

                startActivity(new Intent(this, Chat.class));

            }

            else if (id == R.id.nav_contratar) {

                startActivity(new Intent(this, pagina_servicos.class)); //colocar em tds as paginas

            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

    }
}