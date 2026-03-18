package com.example.tccapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.core.view.GravityCompat;

import com.google.android.material.navigation.NavigationView;

public class sobre extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView btnMenu;
    ImageView logoInicio;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.sobre);

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        logoInicio = findViewById(R.id.logo_inicio);
        navigationView = findViewById(R.id.navigationView);

        // abrir menu
        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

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

                Intent intent = new Intent(this, pagina_inicial.class);
                startActivity(intent);

            }
            else if (id == R.id.nav_sobre) {

                Toast.makeText(this, "Você já está na página Sobre", Toast.LENGTH_SHORT).show();

            }
            else if (id == R.id.nav_cadastro) {

                Intent intent = new Intent(this, cadastro.class);
                startActivity(intent);

            }
            else if (id == R.id.nav_login) {

                Intent intent = new Intent(this, telaLogin.class);
                startActivity(intent);

            }
            else if (id == R.id.nav_contato) {

                Intent intent = new Intent(this, contato.class);
                startActivity(intent);

            }
            else if (id == R.id.nav_historico) {

                startActivity(new Intent(this, historico_servico.class));

            }
            else if (id == R.id.nav_chat) {

                startActivity(new Intent(this, Chat.class));

            }

            else if (id == R.id.nav_anunciar) {

                startActivity(new Intent(this, anuncio.class));

            }

            else if (id == R.id.nav_contratar) {

                startActivity(new Intent(this, pagina_servicos.class)); //colocar em tds as paginas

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