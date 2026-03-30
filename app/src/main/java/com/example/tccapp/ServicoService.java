package com.example.tccapp;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServicoService {

    private final String BASE_URL = "https://api-js-gamma.vercel.app/";
    private Retrofit retrofit = null;

    public ServicoApi getApi() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ServicoApi.class);
    }
}