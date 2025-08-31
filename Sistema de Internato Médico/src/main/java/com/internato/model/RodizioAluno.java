package com.internato.model;

import jakarta.persistence.*;

@Entity
public class RodizioAluno {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne private Rodizio rodizio;
  @ManyToOne private Usuario aluno;
  @Enumerated(EnumType.STRING) private StatusRodizioAluno status=StatusRodizioAluno.ESCALADO;

  public Long getId(){return id;}
  public Rodizio getRodizio(){return rodizio;}
  public void setRodizio(Rodizio r){this.rodizio=r;}
  public Usuario getAluno(){return aluno;}
  public void setAluno(Usuario a){this.aluno=a;}
  public StatusRodizioAluno getStatus(){return status;}
  public void setStatus(StatusRodizioAluno s){this.status=s;}
}
