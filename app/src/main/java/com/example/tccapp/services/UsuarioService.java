package com.example.tccapp.services;

import com.example.tccapp.apis.UsuarioApi;
import com.example.tccapp.entity.Usuario;
import com.example.tccapp.util.LinkApi;

import java.util.HashMap;
import java.util.Map;

import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class UsuarioService {

    private UsuarioApi api;

    private String baseUrl = LinkApi.getAPI_URL();

    public UsuarioService() {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        api = retrofit.create(UsuarioApi.class);
    }

    public interface ServiceCallback<T> {
        void onSuccess(T resultado);

        void onError(String erro);
    }

    // CADASTRO
    public void cadastrar(Usuario user, ServiceCallback<String> callback) {
        api.cadastrar(user).enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful()) {
                        String resposta = response.body().string();
                        callback.onSuccess(resposta);
                    } else {
                        String erro = response.errorBody().string();
                        callback.onError("Erro: " + erro);
                    }
                } catch (Exception e) {
                    callback.onError(e.getMessage());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                callback.onError("Erro de conexão: " + t.getMessage());
            }
        });
    }

    // LOGIN
    public void login(Usuario user, ServiceCallback<LoginResponse> callback) {
        api.login(user).enqueue(new Callback<LoginResponse>() {

            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful()) {
                    callback.onSuccess(response.body());
                } else if (response.code() == 403) {
                    callback.onError("VERIFICACAO_PENDENTE");
                } else {
                    callback.onError("Login falhou.");
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                callback.onError("Erro de conexão: " + t.getMessage());
            }
        });
    }

    // LoginResponse.java
    public class LoginResponse {
        private String mensagem;
        private Usuario usuario;

        public String getMensagem() {
            return mensagem;
        }

        public Usuario getUsuario() {
            return usuario;
        }
    }

    public interface LoginCallback {
        void onSuccess(LoginResponse response);

        void onError(String erro);
    }

    public interface CadastroCallback {
        void onSuccess(String mensagem);

        void onError(String erro);
    }

    // Dentro de UsuarioService.java
    public void verificarCodigo(String email, String codigo, ServiceCallback<String> callback) {
        Map<String, String> dados = new HashMap<>();
        dados.put("email", email);
        dados.put("codigo", codigo);

        api.verificarCodigo(dados).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful()) {
                        callback.onSuccess("E-mail verificado com sucesso!");
                    } else {
                        callback.onError("Código incorreto ou expirado.");
                    }
                } catch (Exception e) {
                    callback.onError(e.getMessage());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                callback.onError("Erro de conexão.");
            }
        });
    }
}