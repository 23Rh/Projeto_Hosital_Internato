package com.internato.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Rodizio {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne private LocalEspecialidade localEspecialidade;
  @ManyToOne private Usuario preceptor;
  private LocalDateTime inicio;
  private LocalDateTime fim;
  @Enumerated(EnumType.STRING) private Turno turno;
  private Integer vagas;

  public Long getId(){return id;}
  public LocalEspecialidade getLocalEspecialidade(){return localEspecialidade;}
  public void setLocalEspecialidade(LocalEspecialidade le){this.localEspecialidade=le;}
  public Usuario getPreceptor(){return preceptor;}
  public void setPreceptor(Usuario p){this.preceptor=p;}
  public LocalDateTime getInicio(){return inicio;}
  public void setInicio(LocalDateTime i){this.inicio=i;}
  public LocalDateTime getFim(){return fim;}
  public void setFim(LocalDateTime f){this.fim=f;}
  public Turno getTurno(){return turno;}
  public void setTurno(Turno t){this.turno=t;}
  public Integer getVagas(){return vagas;}
  public void setVagas(Integer v){this.vagas=v;}
}
