package com.example.tccapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.util.MenuLateral;
import com.google.android.material.navigation.NavigationView;

public class pagina_vendedor extends Activity {

    DrawerLayout drawerLayout;
    ImageView btnMenu, logoInicio;
    NavigationView navigationView;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.pagina_vendedor);

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        logoInicio = findViewById(R.id.logo_inicio);
        navigationView = findViewById(R.id.navigationView);

        // abrir menu
        btnMenu.setOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START)
        );

        // voltar para home
        logoInicio.setOnClickListener(v ->
                startActivity(new Intent(this, pagina_inicial.class))
        );

        // Barra de navegação do mennu lateral
        MenuLateral.configurar(
                navigationView,
                drawerLayout,
                this
        );
    }
}