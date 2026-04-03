package com.example.tccapp.apis;

import com.example.tccapp.entity.Categoria;
import com.example.tccapp.entity.Servico;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ServicoApi {
    @GET("servico")
    Call<List<Servico>> listarServicos();

    @POST("servico")
    Call<ResponseBody> adicionarServico(@Body Servico servico);

    @GET("categoria")
    Call<List<Categoria>> categorias();
}