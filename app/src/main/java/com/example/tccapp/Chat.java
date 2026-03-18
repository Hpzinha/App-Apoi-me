package com.example.tccapp;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

//import com.example.tccapp.adapter.MensagemAdapter;
//import com.example.tccapp.entity.Mensagem;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class Chat extends Activity {

    DrawerLayout drawerLayout;
    ImageView btnMenu;
    ImageView logoInicio;
    NavigationView navigationView;

    RecyclerView recyclerView;
    EditText editMsg;
    ImageButton btEnviar;
//
//    List<Mensagem> listaMensagens;
//    MensagemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        logoInicio = findViewById(R.id.logo_inicio);
        navigationView = findViewById(R.id.navigationView);

        recyclerView = findViewById(R.id.Mensagens);
        editMsg = findViewById(R.id.editMsg);
        btEnviar = findViewById(R.id.btEnviarMsg);

//        listaMensagens = new ArrayList<>();
//        adapter = new MensagemAdapter(listaMensagens);

//        recyclerView.setLayoutManager(new LinearLayoutManager(this));
//        recyclerView.setAdapter(adapter);

//        btEnviar.setOnClickListener(v -> enviarMensagem());

        // abrir menu
        btnMenu.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // clicar no logo
        logoInicio.setOnClickListener(v -> {
            Toast.makeText(this, "Você já está no Início", Toast.LENGTH_SHORT).show();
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

            } else if (id == R.id.nav_sobre) {

                startActivity(new Intent(this, sobre.class));

            } else if (id == R.id.nav_cadastro) {

                startActivity(new Intent(this, cadastro.class));

            } else if (id == R.id.nav_login) {

                startActivity(new Intent(this, telaLogin.class));

            } else if (id == R.id.nav_contato) {

                startActivity(new Intent(this, contato.class));

            } else if (id == R.id.nav_anunciar) {

                startActivity(new Intent(this, anuncio.class)); //colocar em tds as paginas

            }else if (id == R.id.nav_historico) {

                startActivity(new Intent(this, historico_servico.class));

            } else if (id == R.id.nav_chat) {

                Toast.makeText(this, "Você já está no Chat", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_contratar) {

                startActivity(new Intent(this, pagina_servicos.class));

            } else if (id == R.id.nav_sair) {

                SharedPreferences.Editor editor = prefs.edit();
                editor.putBoolean("logado", false);
                editor.apply();

                Toast.makeText(this, "Você saiu da conta", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(this, pagina_inicial.class));
                finish();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

//    private void enviarMensagem() {
//
//        String texto = editMsg.getText().toString();
//
//        if (texto.isEmpty()) return;
//
//        Mensagem msg = new Mensagem(texto, "Você", "agora");
//
//        listaMensagens.add(msg);
//
//        adapter.notifyItemInserted(listaMensagens.size() - 1);
//
//        recyclerView.scrollToPosition(listaMensagens.size() - 1);
//
//        editMsg.setText("");
//    }
}