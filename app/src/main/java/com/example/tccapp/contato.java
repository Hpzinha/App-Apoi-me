package com.example.tccapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.util.MenuLateral;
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

        // Barra de navegação do mennu lateral
        MenuLateral.configurar(
                navigationView,
                drawerLayout,
                this
        );
    }
}