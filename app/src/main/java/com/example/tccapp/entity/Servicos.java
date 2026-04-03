package com.example.tccapp.entity;

import com.google.gson.annotations.SerializedName;

public class Servicos {
    private String nome;
    private String descricao;
    private int categoria;
    private String horario;
    private String data;
    @SerializedName("img")
    private String imagem;
    @SerializedName("prestador")
    private int idPrestador;
    @SerializedName("chave")
    private int codigo;

    public Servicos() {

    }

    public Servicos(String nome, String descricao, int categoria, String horario, String data, int idPrestador, int codigo) {
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.horario = horario;
        this.data = data;
        this.idPrestador = idPrestador;
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public int getIdPrestador() {
        return idPrestador;
    }

    public void setIdPrestador(int idPrestador) {
        this.idPrestador = idPrestador;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }
}