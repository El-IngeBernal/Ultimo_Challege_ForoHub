package com.example.foroHub.controller;

import com.example.foroHub.domain.Topico;
import com.example.foroHub.repository.TopicoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Topico crear(@RequestBody Topico topico) {
        return repository.save(topico);
    }

    @GetMapping
    public List<Topico> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Topico obtener(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Topico actualizar(@PathVariable Long id, @RequestBody Topico topico) {
        Topico existente = repository.findById(id).orElseThrow();
        existente.setTitulo(topico.getTitulo());
        existente.setMensaje(topico.getMensaje());
        existente.setStatus(topico.getStatus());
        existente.setAutor(topico.getAutor());
        existente.setCurso(topico.getCurso());
        return repository.save(existente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
