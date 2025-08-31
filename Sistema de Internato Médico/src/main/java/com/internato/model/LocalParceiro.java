package com.internato.model;

import jakarta.persistence.*;

@Entity
public class LocalParceiro {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String nome;
  private String sigla;
  private String endereco;
  private String cidade;
  private String cep;
  private Double latitude;
  private Double longitude;

  public Long getId(){return id;}
  public String getNome(){return nome;}
  public void setNome(String n){this.nome=n;}
  public String getSigla(){return sigla;}
  public void setSigla(String s){this.sigla=s;}
  public String getEndereco(){return endereco;}
  public void setEndereco(String e){this.endereco=e;}
  public String getCidade(){return cidade;}
  public void setCidade(String c){this.cidade=c;}
  public String getCep(){return cep;}
  public void setCep(String c){this.cep=c;}
  public Double getLatitude(){return latitude;}
  public void setLatitude(Double lat){this.latitude=lat;}
  public Double getLongitude(){return longitude;}
  public void setLongitude(Double lon){this.longitude=lon;}
}
