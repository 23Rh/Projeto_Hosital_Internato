package com.internato.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Usuario {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @NotBlank private String nome;
  @Enumerated(EnumType.STRING) @NotNull
  private Role role;
  @Enumerated(EnumType.STRING)
  private PeriodoAcademico periodo; // apenas quando ALUNO
  @ManyToOne
  private Especialidade especialidade; // opcional para preceptor

  public Long getId(){return id;}
  public String getNome(){return nome;}
  public void setNome(String n){this.nome=n;}
  public Role getRole(){return role;}
  public void setRole(Role r){this.role=r;}
  public PeriodoAcademico getPeriodo(){return periodo;}
  public void setPeriodo(PeriodoAcademico p){this.periodo=p;}
  public Especialidade getEspecialidade(){return especialidade;}
  public void setEspecialidade(Especialidade e){this.especialidade=e;}
}
