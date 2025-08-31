package com.internato.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.internato.model.*;
import com.internato.repo.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CheckinService {
  private final CheckinRepo checkins;
  private final RodizioAlunoRepo raRepo;

  public CheckinService(CheckinRepo c, RodizioAlunoRepo r){
    this.checkins=c; this.raRepo=r;
  }

  private static double haversine(double lat1,double lon1,double lat2,double lon2){
    double R=6371000;
    double dLat=Math.toRadians(lat2-lat1);
    double dLon=Math.toRadians(lon2-lon1);
    double a=Math.sin(dLat/2)*Math.sin(dLat/2)+Math.cos(Math.toRadians(lat1))*Math.cos(Math.toRadians(lat2))*Math.sin(dLon/2)*Math.sin(dLon/2);
    double c=2*Math.atan2(Math.sqrt(a),Math.sqrt(1-a));
    return R*c;
  }

  @Transactional
  public Checkin checkin(Usuario aluno, Rodizio rodizio, double lat, double lon){
    LocalDateTime agora=LocalDateTime.now();
    boolean janelaOk=agora.isAfter(rodizio.getInicio().minusMinutes(15)) && agora.isBefore(rodizio.getInicio().plusMinutes(15));
    double dist=haversine(lat,lon, rodizio.getLocalEspecialidade().getLocal().getLatitude(), rodizio.getLocalEspecialidade().getLocal().getLongitude());
    boolean perto=dist<=100.0;
    boolean escalado=false;
    for(RodizioAluno ra: raRepo.findByRodizioId(rodizio.getId())){
      if(ra.getAluno().getId().equals(aluno.getId())) { escalado=true; break; }
    }
    Checkin ci=new Checkin();
    ci.setUsuario(aluno);
    ci.setRodizio(rodizio);
    ci.setCheckinAt(agora);
    ci.setLat(lat); ci.setLon(lon);
    ci.setPresente(escalado && janelaOk && perto);
    ci.setValido(ci.isPresente());
    return checkins.save(ci);
  }

  @Transactional
  public Checkin checkout(Long checkinId){
    Optional<Checkin> o=checkins.findById(checkinId);
    if(o.isEmpty()) throw new IllegalArgumentException("checkin não encontrado");
    Checkin ci=o.get();
    ci.setCheckoutAt(LocalDateTime.now());
    return checkins.save(ci);
  }
}
