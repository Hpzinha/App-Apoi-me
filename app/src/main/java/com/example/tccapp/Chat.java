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
import com.example.tccapp.util.MenuLateral;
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

        // Barra de navegação do mennu lateral
        MenuLateral.configurar(
                navigationView,
                drawerLayout,
                this
        );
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