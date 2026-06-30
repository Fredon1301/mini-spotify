package com.unifacisa.minispotify.controller;

import com.unifacisa.minispotify.model.Assinatura;
import com.unifacisa.minispotify.service.AssinaturaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assinaturas")
public class AssinaturaController {

    @Autowired
    private AssinaturaService assinaturaService;

    @GetMapping
    public List<Assinatura> listarTodos() {
        return assinaturaService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Assinatura> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(assinaturaService.buscarPorId(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Assinatura criar(@Valid @RequestBody Assinatura assinatura) {
        return assinaturaService.criar(assinatura);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Assinatura> atualizar(@PathVariable Long id, @Valid @RequestBody Assinatura assinatura) {
        return ResponseEntity.ok(assinaturaService.atualizar(id, assinatura));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        assinaturaService.deletar(id);
    }
}
