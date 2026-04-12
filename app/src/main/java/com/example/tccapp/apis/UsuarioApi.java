package com.example.tccapp.apis;

import com.example.tccapp.services.UsuarioService;
import com.example.tccapp.entity.Usuario;

import java.util.Map;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface UsuarioApi {
    @POST("usuario")
    Call<ResponseBody> cadastrar(@Body Usuario usuario);

    @POST("login")
    Call<UsuarioService.LoginResponse> login(@Body Usuario user);

    @POST("verificar")
    Call<ResponseBody> verificarCodigo(@Body Map<String, String> dados);
}