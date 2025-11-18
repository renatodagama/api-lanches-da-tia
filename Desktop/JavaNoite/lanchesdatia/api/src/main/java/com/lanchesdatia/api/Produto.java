package com.lanchesdatia.api;

public class Produto {
    private Long id;
    private String descricao;
    private String nome;
    private Double preco;
    private String categoria;
    private Boolean disponivel;
    private Integer tempoPreparo;

    public Produto(){}

    public Produto(Long id, String descricao, String nome, Double preco, String categoria, Boolean disponivel, Integer tempoPreparo){

        this.id = id;
        this.descricao = descricao;
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
        this.disponivel = disponivel;
        this.tempoPreparo = tempoPreparo;
    }


    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }



    public String getDescricao(){
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }



    public String getNome(){
        return nome;
    }


    public void setNome(String nome){
        this.nome = nome;
    }




    public Double getPreco(){
        return preco;
    }


    public void setPreco(Double preco){
        this.preco = preco;
    }




    public String getCategoria(){
        return categoria;
    }


    public void setCategoria(String categoria){
        this.categoria = categoria;
    }




    public Boolean getDisponivel(){
        return disponivel;
    }


    public void setDisponivel(Boolean disponivel){
        this.disponivel = disponivel;
    }



     public Integer getTempoPreparo(){
        return tempoPreparo;
    }


    public void setTempoPreparo(Integer tempoPreparo){
        this.tempoPreparo = tempoPreparo;
    }

}
