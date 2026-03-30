package com.example.tccapp.entity;

import com.google.gson.annotations.SerializedName;

public class Usuarios {
    private int id;
    private String email;
    private String nome;
    private String senha;
    private int chave;
    private String telefone;

    public Usuarios() {

    }

    public Usuarios(String email, String senha, int chave) {
        this.email = email;
        this.senha = senha;
        this.chave = chave;
    }

    public Usuarios(String email, String nome, String senha, String telefone) {
        this.email = email;
        this.nome = nome;
        this.senha = senha;
        this.telefone = telefone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}