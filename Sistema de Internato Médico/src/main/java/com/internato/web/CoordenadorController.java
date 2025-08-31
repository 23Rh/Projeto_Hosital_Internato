package com.internato.web;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import com.internato.model.*;
import com.internato.repo.*;

@RestController
@RequestMapping("/api")
public class CoordenadorController {
  private final SemestreRepo semestreRepo;
  private final LocalParceiroRepo localRepo;
  private final EspecialidadeRepo espRepo;
  private final LocalEspecialidadeRepo leRepo;
  private final UsuarioRepo userRepo;
  private final RodizioRepo rodRepo;
  private final RodizioAlunoRepo raRepo;
  private final PeriodoCargaRepo pcRepo;

  public CoordenadorController(SemestreRepo s, LocalParceiroRepo l, EspecialidadeRepo e, LocalEspecialidadeRepo le, UsuarioRepo u, RodizioRepo r, RodizioAlunoRepo ra, PeriodoCargaRepo pc){
    this.semestreRepo=s; this.localRepo=l; this.espRepo=e; this.leRepo=le; this.userRepo=u; this.rodRepo=r; this.raRepo=ra; this.pcRepo=pc;
  }

  @PostMapping("/semestres") @ResponseStatus(HttpStatus.CREATED)
  public Semestre novoSemestre(@RequestBody Semestre s){ return semestreRepo.save(s); }

  @PostMapping("/locais") @ResponseStatus(HttpStatus.CREATED)
  public LocalParceiro novoLocal(@RequestBody LocalParceiro l){ return localRepo.save(l); }

  @PostMapping("/especialidades") @ResponseStatus(HttpStatus.CREATED)
  public Especialidade novaEspecialidade(@RequestBody Especialidade e){ return espRepo.save(e); }

  @PostMapping("/locais/especialidades") @ResponseStatus(HttpStatus.CREATED)
  public LocalEspecialidade novaOferta(@RequestBody LocalEspecialidade le){ return leRepo.save(le); }

  @PostMapping("/usuarios") @ResponseStatus(HttpStatus.CREATED)
  public Usuario novoUsuario(@RequestBody Usuario u){ return userRepo.save(u); }

  @PostMapping("/periodo-carga") @ResponseStatus(HttpStatus.CREATED)
  public PeriodoCarga novaCarga(@RequestBody PeriodoCarga pc){ return pcRepo.save(pc); }

  @PostMapping("/rodizios") @ResponseStatus(HttpStatus.CREATED)
  public Rodizio novoRodizio(@RequestBody Rodizio r){ 
    if(r.getVagas()==null && r.getLocalEspecialidade()!=null) r.setVagas(r.getLocalEspecialidade().getVagasPorTurno());
    return rodRepo.save(r); 
  }

  @PostMapping("/rodizios/{id}/alunos/{alunoId}") @ResponseStatus(HttpStatus.CREATED)
  public RodizioAluno adicionarAluno(@PathVariable Long id, @PathVariable Long alunoId){
    long ocupadas = raRepo.countByRodizioId(id);
    Rodizio r = rodRepo.findById(id).orElseThrow();
    if(ocupadas >= r.getVagas()) throw new IllegalStateException("sem vagas");
    Usuario aluno = userRepo.findById(alunoId).orElseThrow();
    RodizioAluno ra = new RodizioAluno();
    ra.setRodizio(r); ra.setAluno(aluno);
    return raRepo.save(ra);
  }
}
