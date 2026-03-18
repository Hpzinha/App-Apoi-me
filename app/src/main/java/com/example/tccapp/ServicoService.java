package com.example.tccapp;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServicoService {

    private static final String BASE_URL =
            "https://SEU_PROJETO.supabase.co/";

    public static ServicoApi getApi(){

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(ServicoApi.class);
    }

}