package com.unifacisa.minispotify.service;

import com.unifacisa.minispotify.exception.RecursoNaoEncontradoException;
import com.unifacisa.minispotify.model.Musica;
import com.unifacisa.minispotify.model.Playlist;
import com.unifacisa.minispotify.repository.MusicaRepository;
import com.unifacisa.minispotify.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private MusicaRepository musicaRepository;

    public List<Playlist> listarTodos() {
        return playlistRepository.findAll();
    }

    public Playlist buscarPorId(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Playlist não encontrada com id: " + id));
    }

    public Playlist criar(Playlist playlist) {
        return playlistRepository.save(playlist);
    }

    public Playlist atualizar(Long id, Playlist dadosAtualizados) {
        Playlist playlist = buscarPorId(id);
        playlist.setNome(dadosAtualizados.getNome());
        playlist.setDescricao(dadosAtualizados.getDescricao());
        if (dadosAtualizados.getUsuario() != null) {
            playlist.setUsuario(dadosAtualizados.getUsuario());
        }
        return playlistRepository.save(playlist);
    }

    public void deletar(Long id) {
        Playlist playlist = buscarPorId(id);
        playlistRepository.delete(playlist);
    }


    public Playlist adicionarMusica(Long playlistId, Long musicaId) {
        Playlist playlist = buscarPorId(playlistId);
        Musica musica = musicaRepository.findById(musicaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Música não encontrada com id: " + musicaId));
        if (playlist.getMusicas() == null) {
            playlist.setMusicas(new java.util.ArrayList<>());
        }
        if (!playlist.getMusicas().contains(musica)) {
            playlist.getMusicas().add(musica);
        }
        return playlistRepository.save(playlist);
    }


    public Playlist removerMusica(Long playlistId, Long musicaId) {
        Playlist playlist = buscarPorId(playlistId);
        if (playlist.getMusicas() != null) {
            playlist.getMusicas().removeIf(m -> m.getId().equals(musicaId));
        }
        return playlistRepository.save(playlist);
    }
}
