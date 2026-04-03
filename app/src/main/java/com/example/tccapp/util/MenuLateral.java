package com.example.tccapp.util;

import static android.content.Context.MODE_PRIVATE;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.*; // Importa todas as suas activities
import com.google.android.material.navigation.NavigationView;

public class MenuLateral {

    public static void configurar(NavigationView navigationView, DrawerLayout drawerLayout, Activity activity) {
        SharedPreferences prefs = activity.getSharedPreferences("usuario", MODE_PRIVATE);
        boolean logado = prefs.getBoolean("logado", false);
        atualizarVisibilidade(navigationView, logado);

        navigationView.setNavigationItemSelectedListener(item -> {
            return executarAcao(item.getItemId(), activity, drawerLayout, navigationView);
        });
    }

    private static boolean executarAcao(int id, Activity activity, DrawerLayout drawerLayout, NavigationView view) {
        SharedPreferences prefs = activity.getSharedPreferences("usuario", MODE_PRIVATE);

        if (id == R.id.nav_home) {
            abrirTela(activity, pagina_inicial.class);
        } else if (id == R.id.nav_sobre) {
            abrirTela(activity, sobre.class);
        } else if (id == R.id.nav_anunciar) {
            abrirTela(activity, anuncio.class);
        } else if (id == R.id.nav_cadastro) {
            abrirTela(activity, cadastro.class);
        } else if (id == R.id.nav_historico) {
            abrirTela(activity, historico_servico.class);
        } else if (id == R.id.nav_chat) {
            abrirTela(activity, Chat.class);
        } else if (id == R.id.nav_contratar) {
            abrirTela(activity, pagina_servicos.class);
        } else if (id == R.id.nav_login) {
            abrirTela(activity, telaLogin.class);
        } else if (id == R.id.nav_contato) {
            abrirTela(activity, contato.class);
        } else if (id == R.id.nav_sair) {
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(activity, "Você saiu da conta", Toast.LENGTH_SHORT).show();
            activity.startActivity(new Intent(activity, pagina_inicial.class));
            activity.finish();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private static void abrirTela(Activity activity, Class<?> destino) {
        if (activity.getClass().equals(destino)) {
            Toast.makeText(activity, "Você já está nesta página", Toast.LENGTH_SHORT).show();
        } else {
            activity.startActivity(new Intent(activity, destino));
        }
    }

    private static void atualizarVisibilidade(NavigationView navegacao, boolean logado) {
        if (navegacao == null) return;

        navegacao.getMenu().findItem(R.id.nav_login).setVisible(!logado);
        navegacao.getMenu().findItem(R.id.nav_cadastro).setVisible(!logado);
        navegacao.getMenu().findItem(R.id.nav_sair).setVisible(logado);
        navegacao.getMenu().findItem(R.id.nav_anunciar).setVisible(logado);
        navegacao.getMenu().findItem(R.id.nav_contratar).setVisible(logado);
        navegacao.getMenu().findItem(R.id.nav_historico).setVisible(logado);
        navegacao.getMenu().findItem(R.id.nav_chat).setVisible(logado);
    }
}