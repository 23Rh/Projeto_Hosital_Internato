package com.internato.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Semestre {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String rotulo;
  private LocalDate inicio;
  private LocalDate fim;

  public Long getId(){return id;}
  public String getRotulo(){return rotulo;}
  public void setRotulo(String r){this.rotulo=r;}
  public LocalDate getInicio(){return inicio;}
  public void setInicio(LocalDate i){this.inicio=i;}
  public LocalDate getFim(){return fim;}
  public void setFim(LocalDate f){this.fim=f;}
}
