package com.example.tccapp;

import com.example.tccapp.entity.Usuarios;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface UsuarioApi {
    @POST("usuario")
    Call<ResponseBody> cadastrar(@Body Usuarios usuarios);

    @POST("login")
    Call<UsuarioService.LoginResponse> login(@Body Usuarios user);
}