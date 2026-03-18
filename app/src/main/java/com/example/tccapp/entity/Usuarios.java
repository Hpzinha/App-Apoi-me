package com.example.tccapp.entity;

import com.google.gson.annotations.SerializedName;

public class Usuarios {
    private String nome;
    private String email;
    private String senha;
    @SerializedName("telefone")
    private String celular;

    @SerializedName("img")
    private String imagem;

    @SerializedName("chave")
    private String chave;

    public Usuarios() {

    }

    public Usuarios(String email, String senha, String chave) {
        this.email = email;
        this.senha = senha;
        this.chave = chave;
    }

    // NOME
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // EMAIL
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // SENHA
    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    // CELULAR
    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    // IMAGEM
    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }
}