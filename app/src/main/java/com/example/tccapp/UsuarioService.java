package com.example.tccapp;

import com.example.tccapp.entity.Usuarios;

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

    private String baseUrl = "https://api-js-gamma.vercel.app/usuario";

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

    public interface ServiceCallback {
        void onSuccess(String mensagem);
        void onError(String erro);
    }

    // CADASTRO
    public void cadastrar(Usuarios user, ServiceCallback callback) {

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
    public void login(Usuarios user, ServiceCallback callback) {

        api.login(user).enqueue(new Callback<ResponseBody>() {

            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    if (response.isSuccessful()) {
                        String resposta = response.body().string();
                        callback.onSuccess(resposta);
                    } else {
                        String erro = response.errorBody().string();
                        callback.onError("Erro: teste" + erro);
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

}