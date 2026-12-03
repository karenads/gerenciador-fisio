package com.example.gerenciadorfisio.application.services;

import com.example.gerenciadorfisio.application.DTOs.EnderecoResponse;
import com.example.gerenciadorfisio.application.ports.IViaCepExternalRepository;
import com.example.gerenciadorfisio.infra.dto.ViaCepResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ViaCepService {

    @Autowired
    private IViaCepExternalRepository viaCepExternalRepository;

    public EnderecoResponse buscarEndereco(String cep) {
        ViaCepResponse endereco = viaCepExternalRepository.buscarEnderecoViaCepPorCep(cep);
        return new EnderecoResponse(endereco.getCep(), endereco.getLogradouro(),
                endereco.getBairro(), endereco.getLocalidade(), endereco.getUf());
    }
}
