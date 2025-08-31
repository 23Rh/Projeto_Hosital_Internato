package com.internato.model;

import jakarta.persistence.*;

@Entity
public class PeriodoCarga {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Enumerated(EnumType.STRING)
  private PeriodoAcademico periodo;
  @ManyToOne private Especialidade especialidade;
  private Integer horasObrigatorias;

  public Long getId(){return id;}
  public PeriodoAcademico getPeriodo(){return periodo;}
  public void setPeriodo(PeriodoAcademico p){this.periodo=p;}
  public Especialidade getEspecialidade(){return especialidade;}
  public void setEspecialidade(Especialidade e){this.especialidade=e;}
  public Integer getHorasObrigatorias(){return horasObrigatorias;}
  public void setHorasObrigatorias(Integer h){this.horasObrigatorias=h;}
}
