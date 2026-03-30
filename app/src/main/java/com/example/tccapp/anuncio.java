package com.example.tccapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.entity.Servicos;
import com.example.tccapp.util.MenuLateral;
import com.google.android.material.navigation.NavigationView;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class anuncio extends Activity {

    DrawerLayout drawerLayout;
    ImageView btnMenu, logoInicio;
    NavigationView navigationView;
    EditText nome, descricao, categoria, data, horario, imagem;
    Button btnCriar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anuncio);

        nome = findViewById(R.id.txtNome);
        descricao = findViewById(R.id.txtDescricao);
        categoria = findViewById(R.id.txtCategoria);
        data = findViewById(R.id.txtData);
        horario = findViewById(R.id.txtHorario);
        imagem = findViewById(R.id.txtImg);

        btnCriar = findViewById(R.id.btnCriar);

        btnCriar.setOnClickListener(v -> cadastrarServico());

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        logoInicio = findViewById(R.id.logo_inicio);

        navigationView = findViewById(R.id.navigationView);

        horario.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();

            new TimePickerDialog(this, (view, h, m) -> {
                horario.setText(h + ":" + m + ":00");
            },
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    true
            ).show();
        });

        data.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();

            new DatePickerDialog(this, (view, y, m, d) -> {
                data.setText(y + "-" + (m+1) + "-" + d);
            },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });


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
            return MenuLateral.trocarTela(
                    item.getItemId(),
                    this,
                    drawerLayout,
                    getSharedPreferences("app_prefs", MODE_PRIVATE)
            );
        });
    }

    private void cadastrarServico() {
        if (nome.getText().toString().isEmpty()) {
            nome.setError("Digite o nome");
            return;
        }

        if (descricao.getText().toString().isEmpty()) {
            descricao.setError("Digite a descrição");
            return;
        }

        btnCriar.setEnabled(false);
        btnCriar.setText("Enviando...");

        Servicos servico = new Servicos();

        servico.setNome(nome.getText().toString());
        servico.setDescricao(descricao.getText().toString());
        servico.setCategoria(1);
        servico.setData(data.getText().toString());
        servico.setHorario(horario.getText().toString());
        servico.setImagem(imagem.getText().toString());

        SharedPreferences prefs = getSharedPreferences("usuario", MODE_PRIVATE);
        int idPrestador = prefs.getInt("id", 0);
        int chave = prefs.getInt("chave", 0);

        if (chave == 0) {
            Toast.makeText(this, "Erro: usuário inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        servico.setIdPrestador(idPrestador);
        servico.setCodigo(chave);

        ServicoApi api = new ServicoService().getApi();

        api.adicionarServico(servico).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                btnCriar.setEnabled(true);
                btnCriar.setText("Criar");

                if (response.isSuccessful()) {
                    Toast.makeText(getApplicationContext(), "Serviço cadastrado!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), "Erro ao cadastrar", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {

                btnCriar.setEnabled(true);
                btnCriar.setText("Criar");

                Toast.makeText(getApplicationContext(), "Erro: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}