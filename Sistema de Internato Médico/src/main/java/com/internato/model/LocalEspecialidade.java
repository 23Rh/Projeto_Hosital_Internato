package com.internato.model;

import jakarta.persistence.*;

@Entity
public class LocalEspecialidade {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne private LocalParceiro local;
  @ManyToOne private Especialidade especialidade;
  private Integer vagasPorTurno;
  private Integer semestreLetivo; // ex: 20251

  public Long getId(){return id;}
  public LocalParceiro getLocal(){return local;}
  public void setLocal(LocalParceiro l){this.local=l;}
  public Especialidade getEspecialidade(){return especialidade;}
  public void setEspecialidade(Especialidade e){this.especialidade=e;}
  public Integer getVagasPorTurno(){return vagasPorTurno;}
  public void setVagasPorTurno(Integer v){this.vagasPorTurno=v;}
  public Integer getSemestreLetivo(){return semestreLetivo;}
  public void setSemestreLetivo(Integer s){this.semestreLetivo=s;}
}
