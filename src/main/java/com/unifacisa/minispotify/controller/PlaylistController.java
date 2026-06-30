package com.unifacisa.minispotify.controller;

import com.unifacisa.minispotify.model.Playlist;
import com.unifacisa.minispotify.service.PlaylistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @GetMapping
    public List<Playlist> listarTodos() {
        return playlistService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlist> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(playlistService.buscarPorId(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Playlist criar(@Valid @RequestBody Playlist playlist) {
        return playlistService.criar(playlist);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Playlist> atualizar(@PathVariable Long id, @Valid @RequestBody Playlist playlist) {
        return ResponseEntity.ok(playlistService.atualizar(id, playlist));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        playlistService.deletar(id);
    }

    // Endpoints extras para gerenciar o relacionamento Muitos-para-Muitos
    @PostMapping("/{playlistId}/musicas/{musicaId}")
    public ResponseEntity<Playlist> adicionarMusica(@PathVariable Long playlistId, @PathVariable Long musicaId) {
        return ResponseEntity.ok(playlistService.adicionarMusica(playlistId, musicaId));
    }

    @DeleteMapping("/{playlistId}/musicas/{musicaId}")
    public ResponseEntity<Playlist> removerMusica(@PathVariable Long playlistId, @PathVariable Long musicaId) {
        return ResponseEntity.ok(playlistService.removerMusica(playlistId, musicaId));
    }
}
