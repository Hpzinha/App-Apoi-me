package com.example.tccapp.services;

import com.example.tccapp.apis.ServicoApi;
import com.example.tccapp.entity.Categoria;
import com.example.tccapp.entity.Servico;

import java.util.List;

import okhttp3.OkHttpClient;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServicoService {

    private final String BASE_URL = "https://api-js-gamma.vercel.app/";
    private Retrofit retrofit = null;

    ServicoApi api;
    public ServicoService() {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(HttpLoggingInterceptor.Level.BODY);

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(logging)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        api = retrofit.create(ServicoApi.class);
    }

    public interface ServiceCallback<T> {
        void onSuccess(T resultado);

        void onError(String erro);
    }

    public void addServico(Servico servico, ServiceCallback<String> callback) {
        api.adicionarServico(servico).enqueue(new Callback<ResponseBody>() {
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

    public void listarCategorias(ServiceCallback<List<Categoria>> callback) {
        api.categorias().enqueue(new Callback<List<Categoria>>() {
            @Override
            public void onResponse(Call<List<Categoria>> call, Response<List<Categoria>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Erro ao carregar categorias.");
                }
            }

            @Override
            public void onFailure(Call<List<Categoria>> call, Throwable t) {
                callback.onError("Erro de conexão: " + t.getMessage());
            }
        });
    }
}