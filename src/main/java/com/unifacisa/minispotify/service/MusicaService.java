package com.unifacisa.minispotify.service;

import com.unifacisa.minispotify.exception.RecursoNaoEncontradoException;
import com.unifacisa.minispotify.model.Musica;
import com.unifacisa.minispotify.repository.MusicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MusicaService {

    @Autowired
    private MusicaRepository musicaRepository;

    public List<Musica> listarTodos() {
        return musicaRepository.findAll();
    }

    public Musica buscarPorId(Long id) {
        return musicaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Música não encontrada com id: " + id));
    }

    public Musica criar(Musica musica) {
        return musicaRepository.save(musica);
    }

    public Musica atualizar(Long id, Musica dadosAtualizados) {
        Musica musica = buscarPorId(id);
        musica.setTitulo(dadosAtualizados.getTitulo());
        musica.setDuracaoSegundos(dadosAtualizados.getDuracaoSegundos());
        if (dadosAtualizados.getAlbum() != null) {
            musica.setAlbum(dadosAtualizados.getAlbum());
        }
        return musicaRepository.save(musica);
    }

    public void deletar(Long id) {
        Musica musica = buscarPorId(id);
        musicaRepository.delete(musica);
    }
}
