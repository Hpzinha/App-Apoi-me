package com.example.tccapp.entity;

import com.google.gson.annotations.SerializedName;

public class Usuarios {
    private String nome;
    private String email;
    private String senha;

    private String telefone;

    private String imagem;

    @SerializedName("chave")
    private int chave;

    public Usuarios() {

    }

    public Usuarios(int chave, String email, String senha){
        this.chave = chave;
        this.email = email;
        this.senha = senha;
    }

    public Usuarios(String nome, String email, String telefone, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.telefone = telefone;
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

    // IMAGEM
    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getChave() {
        return chave;
    }

    public void setChave(int chave) {
        this.chave = chave;
    }
}