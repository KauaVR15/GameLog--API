package com.sistema.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Título não pode ser vazio.")
    private String titulo;

    @NotBlank(message = "Desenvolvedora não pode ser vazia.")
    private String desenvolvedora;

    private String plataforma;
    private Integer anoLancamento;
    private Double horasCampanha;

    @Enumerated(EnumType.STRING)
    private Status status = Status.Backlog;

    private String anotacao;

    public Game(){}

    public Game(String titulo, String desenvolvedora, String plataforma, Integer anoLancamento,
                Double horasCampanha, String anotacao){

        this.titulo = titulo;
        this.desenvolvedora = desenvolvedora;
        this.plataforma = plataforma;
        this.anoLancamento = anoLancamento;
        this.horasCampanha = horasCampanha;
        this.anotacao = anotacao;
    }

    public Integer getId(){
        return id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getDesenvolvedora(){
        return desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora){
        this.desenvolvedora = desenvolvedora;
    }

    public String getPlataforma(){
        return plataforma;
    }

    public void setPlataforma(String plataforma){
        this.plataforma = plataforma;
    }

    public Integer getAnoLancamento(){
        return anoLancamento;
    }

    public void setAnoLancamento(Integer anoLancamento){
        this.anoLancamento = anoLancamento;
    }

    public Double getHorasCampanha(){
        return horasCampanha;
    }

    public void setHorasCampanha(Double horasCampanha){
        this.horasCampanha = horasCampanha;
    }

    public Status getStatus(){
        return status;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    public String getAnotacao(){
        return anotacao;
    }

    public void setAnotacao(String anotacao){
        this.anotacao = anotacao;
    }

    public String toString(){
        return  "|" + titulo + "\n|Desenvolvedora: " + desenvolvedora + "\n|Plataforma: " + plataforma + "\n|Campanha: " + horasCampanha + "\n|Data de lançamento: " +
                anoLancamento + "\n|Status: " + status + "\n|Notas: " + anotacao;

    }
}
