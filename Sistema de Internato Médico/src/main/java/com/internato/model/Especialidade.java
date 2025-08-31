package com.internato.model;

import jakarta.persistence.*;

@Entity
public class Especialidade {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String nome;

  public Long getId(){return id;}
  public String getNome(){return nome;}
  public void setNome(String n){this.nome=n;}
}
