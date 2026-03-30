package com.example.tccapp;

import com.example.tccapp.entity.Servicos;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ServicoApi {
    @GET("servico")
    Call<List<Servicos>> listarServicos();

    @POST("servico")
    Call<ResponseBody> adicionarServico(@Body Servicos servico);
}