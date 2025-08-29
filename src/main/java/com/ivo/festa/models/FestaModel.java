package com.ivo.festa.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.lang.NonNull;

@Entity

public class FestaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;
    @NonNull
    private String nome;
    @NonNull
    private String idade;


    public FestaModel(int id, @NonNull String nome, @NonNull String idade) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
    }

    public FestaModel() {

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @NonNull
    public String getNome() {
        return nome;
    }

    public void setNome(@NonNull String nome) {
        this.nome = nome;
    }

    @NonNull
    public String getIdade() {
        return idade;
    }

    public void setIdade(@NonNull String idade) {
        this.idade = idade;
    }
}
