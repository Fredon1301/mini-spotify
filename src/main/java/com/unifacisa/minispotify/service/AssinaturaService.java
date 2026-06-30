package com.unifacisa.minispotify.service;

import com.unifacisa.minispotify.exception.RecursoNaoEncontradoException;
import com.unifacisa.minispotify.model.Assinatura;
import com.unifacisa.minispotify.repository.AssinaturaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssinaturaService {

    @Autowired
    private AssinaturaRepository assinaturaRepository;

    public List<Assinatura> listarTodos() {
        return assinaturaRepository.findAll();
    }

    public Assinatura buscarPorId(Long id) {
        return assinaturaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Assinatura não encontrada com id: " + id));
    }

    public Assinatura criar(Assinatura assinatura) {
        return assinaturaRepository.save(assinatura);
    }

    public Assinatura atualizar(Long id, Assinatura dadosAtualizados) {
        Assinatura assinatura = buscarPorId(id);
        assinatura.setTipo(dadosAtualizados.getTipo());
        assinatura.setDataInicio(dadosAtualizados.getDataInicio());
        assinatura.setDataFim(dadosAtualizados.getDataFim());
        if (dadosAtualizados.getUsuario() != null) {
            assinatura.setUsuario(dadosAtualizados.getUsuario());
        }
        return assinaturaRepository.save(assinatura);
    }

    public void deletar(Long id) {
        Assinatura assinatura = buscarPorId(id);
        assinaturaRepository.delete(assinatura);
    }
}
