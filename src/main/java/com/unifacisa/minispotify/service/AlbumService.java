package com.unifacisa.minispotify.service;

import com.unifacisa.minispotify.exception.RecursoNaoEncontradoException;
import com.unifacisa.minispotify.model.Album;
import com.unifacisa.minispotify.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    public List<Album> listarTodos() {
        return albumRepository.findAll();
    }

    public Album buscarPorId(Long id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Álbum não encontrado com id: " + id));
    }

    public Album criar(Album album) {
        return albumRepository.save(album);
    }

    public Album atualizar(Long id, Album dadosAtualizados) {
        Album album = buscarPorId(id);
        album.setTitulo(dadosAtualizados.getTitulo());
        album.setAnoLancamento(dadosAtualizados.getAnoLancamento());
        if (dadosAtualizados.getArtista() != null) {
            album.setArtista(dadosAtualizados.getArtista());
        }
        return albumRepository.save(album);
    }

    public void deletar(Long id) {
        Album album = buscarPorId(id);
        albumRepository.delete(album);
    }
}
