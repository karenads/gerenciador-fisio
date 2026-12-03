package com.example.gerenciadorfisio.application.ports;

import com.example.gerenciadorfisio.infra.dto.ViaCepResponse;

public interface IViaCepExternalRepository {

    ViaCepResponse buscarEnderecoViaCepPorCep(String cep);
}
