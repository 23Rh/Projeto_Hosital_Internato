package com.internato.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Checkin {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @ManyToOne private Usuario usuario;
  @ManyToOne private Rodizio rodizio;
  private LocalDateTime checkinAt;
  private LocalDateTime checkoutAt;
  private boolean presente;
  private boolean valido;
  private Double lat;
  private Double lon;

  public Long getId(){return id;}
  public Usuario getUsuario(){return usuario;}
  public void setUsuario(Usuario u){this.usuario=u;}
  public Rodizio getRodizio(){return rodizio;}
  public void setRodizio(Rodizio r){this.rodizio=r;}
  public LocalDateTime getCheckinAt(){return checkinAt;}
  public void setCheckinAt(LocalDateTime t){this.checkinAt=t;}
  public LocalDateTime getCheckoutAt(){return checkoutAt;}
  public void setCheckoutAt(LocalDateTime t){this.checkoutAt=t;}
  public boolean isPresente(){return presente;}
  public void setPresente(boolean p){this.presente=p;}
  public boolean isValido(){return valido;}
  public void setValido(boolean v){this.valido=v;}
  public Double getLat(){return lat;}
  public void setLat(Double lat){this.lat=lat;}
  public Double getLon(){return lon;}
  public void setLon(Double lon){this.lon=lon;}
}
