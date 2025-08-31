package com.internato.web;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import com.internato.model.*;
import com.internato.repo.*;
import com.internato.service.CheckinService;

@RestController
@RequestMapping("/api")
public class CheckinController {
  private final UsuarioRepo userRepo;
  private final RodizioRepo rodRepo;
  private final CheckinRepo checkRepo;
  private final CheckinService service;

  public CheckinController(UsuarioRepo u, RodizioRepo r, CheckinRepo c, CheckinService s){
    this.userRepo=u; this.rodRepo=r; this.checkRepo=c; this.service=s;
  }

  public static record CheckinReq(Long usuarioId, Long rodizioId, double lat, double lon){}

  @PostMapping("/checkins") @ResponseStatus(HttpStatus.CREATED)
  public Checkin checkin(@RequestBody CheckinReq req){
    Usuario u = userRepo.findById(req.usuarioId()).orElseThrow();
    Rodizio r = rodRepo.findById(req.rodizioId()).orElseThrow();
    return service.checkin(u, r, req.lat(), req.lon());
  }

  @PostMapping("/checkins/{id}/checkout")
  public Checkin checkout(@PathVariable Long id){ return service.checkout(id); }
}
