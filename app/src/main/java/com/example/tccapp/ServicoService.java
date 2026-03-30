package com.example.tccapp;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServicoService {

    private static final String baseUrl = "https://api-js-gamma.vercel.app/";
    public static ServicoApi getApi(){

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(baseUrl)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit.create(ServicoApi.class);
    }

}