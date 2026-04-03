package com.example.tccapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.text.InputType;
import android.view.Menu;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.tccapp.entity.Categoria;
import com.example.tccapp.entity.Servico;
import com.example.tccapp.services.ServicoService;
import com.example.tccapp.util.MenuLateral;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

public class anuncio extends Activity {
    private List<Categoria> categorias;

    private DrawerLayout drawerLayout;
    private ImageView btnMenu, logoInicio;
    private NavigationView navigationView;
    private EditText nome, descricao, data, horario, imagem;

    private Spinner categoria;
    private Button btnCriar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.anuncio);

        nome = findViewById(R.id.txtNome);
        descricao = findViewById(R.id.txtDescricao);
        categoria = findViewById(R.id.spnCategorias);
        imagem = findViewById(R.id.txtImg);

        data = findViewById(R.id.txtData);
        data.setInputType(InputType.TYPE_NULL);

        horario = findViewById(R.id.txtHorario);
        horario.setInputType(InputType.TYPE_NULL);

        btnCriar = findViewById(R.id.btnCriar);
        btnCriar.setOnClickListener(v -> cadastrarServico());

        drawerLayout = findViewById(R.id.drawerLayout);
        btnMenu = findViewById(R.id.btnMenu);
        logoInicio = findViewById(R.id.logo_inicio);

        navigationView = findViewById(R.id.navigationView);

        this.carregarCategoriasNoSpinner();

        horario.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            int horaAtual = cal.get(Calendar.HOUR_OF_DAY);
            int minutoAtual = cal.get(Calendar.MINUTE);

            TimePickerDialog timePicker = new TimePickerDialog(this, (view, h, m) -> {
                String horaFormatada = String.format("%02d:%02d:00", h, m);
                horario.setText(horaFormatada);
            }, horaAtual, minutoAtual, true);

            timePicker.show();
        });

        data.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            int ano = cal.get(Calendar.YEAR);
            int mes = cal.get(Calendar.MONTH);
            int dia = cal.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(this, (view, y, m, d) -> {
                String dataFormatada = String.format("%d-%02d-%02d", y, (m + 1), d);
                data.setText(dataFormatada);
            }, ano, mes, dia);

            datePicker.show();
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

        // Barra de navegação do mennu lateral
        MenuLateral.configurar(
                navigationView,
                drawerLayout,
                this
        );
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

        int posicaoLogica = categoria.getSelectedItemPosition();

        if (posicaoLogica == 0) {
            Toast.makeText(this, "Selecione uma categoria válida", Toast.LENGTH_SHORT).show();
            return;
        }

        btnCriar.setEnabled(false);
        btnCriar.setText("Enviando...");

        Servico servico = new Servico();

        servico.setNome(nome.getText().toString());
        servico.setDescricao(descricao.getText().toString());
        Categoria escolhida = categorias.get(posicaoLogica - 1);
        servico.setCategoria(escolhida.getId());
        servico.setImagem(imagem.getText().toString());

        String salvarData = "";
        if (!data.getText().toString().isEmpty()) {
            salvarData = data.getText().toString();
        }

        String hora = "";
        if (!horario.getText().toString().isEmpty()) {
            hora = horario.getText().toString();
        }

        servico.setData(salvarData);
        servico.setHorario(hora);

        SharedPreferences prefs = getSharedPreferences("usuario", MODE_PRIVATE);
        int idPrestador = prefs.getInt("id", 0);
        int chave = prefs.getInt("chave", 0);

        if (idPrestador == 0) {
            Toast.makeText(this, "Erro: usuário inválido", Toast.LENGTH_SHORT).show();
            return;
        }

        servico.setIdPrestador(idPrestador);
        servico.setCodigo(chave);

        ServicoService service = new ServicoService();

        btnCriar.setEnabled(false);
        btnCriar.setText("Enviando...");

        service.addServico(servico, new ServicoService.ServiceCallback<String>() {
            @Override
            public void onSuccess(String mensagem) {
                Toast.makeText(anuncio.this, "Anuncio feito com sucesso!", Toast.LENGTH_SHORT).show();

                startActivity(new Intent(anuncio.this, anuncio.class));

                finish();
            }

            @Override
            public void onError(String erro) {
                btnCriar.setEnabled(true);
                btnCriar.setText("Criar");

                Toast.makeText(anuncio.this, erro, Toast.LENGTH_LONG).show();
            }
        });
    }

    private void carregarCategoriasNoSpinner() {
        ServicoService service = new ServicoService();

        service.listarCategorias(new ServicoService.ServiceCallback<List<Categoria>>() {
            @Override
            public void onSuccess(List<Categoria> listaRecebida) {
                categorias = listaRecebida;
                List<String> nomesParaExibir = new ArrayList();
                nomesParaExibir.add("Categorias");

                for (Categoria c : listaRecebida) {
                    nomesParaExibir.add(c.getNome());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(anuncio.this,
                        android.R.layout.simple_spinner_item, nomesParaExibir);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                categoria.setAdapter(adapter);
            }

            @Override
            public void onError(String erro) {
                Toast.makeText(anuncio.this, erro, Toast.LENGTH_SHORT).show();
            }
        });
    }
}