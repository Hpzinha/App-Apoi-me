package com.example.tccapp.util;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.Chat;
import com.example.tccapp.R;
import com.example.tccapp.cadastro;
import com.example.tccapp.contato;
import com.example.tccapp.historico_servico;
import com.example.tccapp.pagina_inicial;
import com.example.tccapp.pagina_servicos;
import com.example.tccapp.sobre;
import com.example.tccapp.telaLogin;

public class MenuLateral {
    public static boolean trocarTela(
            int id,
            Activity activity,
            DrawerLayout drawerLayout,
            SharedPreferences prefs
    ) {
        if (id == R.id.nav_home) {
            abrirTela(activity, pagina_inicial.class);
        } else if (id == R.id.nav_sobre) {
            abrirTela(activity, sobre.class);
        } else if (id == R.id.nav_anunciar) {
            abrirTela(activity, pagina_servicos.class);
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
            editor.putBoolean("logado", false);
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
}