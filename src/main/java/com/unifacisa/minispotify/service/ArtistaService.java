package com.unifacisa.minispotify.service;

import com.unifacisa.minispotify.exception.RecursoNaoEncontradoException;
import com.unifacisa.minispotify.model.Artista;
import com.unifacisa.minispotify.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository artistaRepository;

    public List<Artista> listarTodos() {
        return artistaRepository.findAll();
    }

    public Artista buscarPorId(Long id) {
        return artistaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Artista não encontrado com id: " + id));
    }

    public Artista criar(Artista artista) {
        return artistaRepository.save(artista);
    }

    public Artista atualizar(Long id, Artista dadosAtualizados) {
        Artista artista = buscarPorId(id);
        artista.setNome(dadosAtualizados.getNome());
        artista.setPaisOrigem(dadosAtualizados.getPaisOrigem());
        return artistaRepository.save(artista);
    }

    public void deletar(Long id) {
        Artista artista = buscarPorId(id);
        artistaRepository.delete(artista);
    }
}
