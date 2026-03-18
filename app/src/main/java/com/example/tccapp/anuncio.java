package com.example.tccapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class anuncio extends Activity {

    DrawerLayout drawerLayout;
    ImageView btnMenu, logoInicio;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anuncio);

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        logoInicio = findViewById(R.id.logo_inicio);
        navigationView = findViewById(R.id.navigationView);

        // abrir menu
        btnMenu.setOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START)
        );

        // LOGO VOLTAR PARA HOME
        logoInicio.setOnClickListener(v -> {
            Intent intent = new Intent(this, pagina_inicial.class);
            startActivity(intent);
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
            else if (id == R.id.nav_anunciar) {

                Toast.makeText(this, "Você já está na página de Anuncio", Toast.LENGTH_SHORT).show();

            }
            else if (id == R.id.nav_sobre) {

                startActivity(new Intent(this, sobre.class)); //colocar em tds as paginas

            }
            else if (id == R.id.nav_cadastro) {

                startActivity(new Intent(this, cadastro.class));

            }
            else if (id == R.id.nav_login) {

                startActivity(new Intent(this, telaLogin.class));

            }
            else if (id == R.id.nav_contato) {

                startActivity(new Intent(this, contato.class));

            }
            else if (id == R.id.nav_historico) {

                startActivity(new Intent(this, historico_servico.class));

            }
            else if (id == R.id.nav_chat) {

                startActivity(new Intent(this, Chat.class));

            }
            else if (id == R.id.nav_contratar) {

                startActivity(new Intent(this, pagina_servicos.class));

            }
            else if (id == R.id.nav_sair) {

                // limpar login
                SharedPreferences.Editor editor = prefs.edit();
                editor.putBoolean("logado", false);
                editor.apply();

                Toast.makeText(this, "Você saiu da conta", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(this, pagina_inicial.class);
                startActivity(intent);
                finish();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }
}