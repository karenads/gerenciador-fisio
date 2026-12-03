package com.example.gerenciadorfisio.infra.external;

import com.example.gerenciadorfisio.application.ports.IViaCepExternalRepository;
import com.example.gerenciadorfisio.infra.dto.ViaCepResponse;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Component
public class ViaCepExternalRepository implements IViaCepExternalRepository {

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    private final JsonMapper jsonMapper = JsonMapper.builder().build();

    @Override
    public ViaCepResponse buscarEnderecoViaCepPorCep(String cep) {
        String cepNumeros = cep == null ? "" : cep.replaceAll("\\D", "");
        if (!cepNumeros.matches("\\d{8}")) {
            throw new IllegalArgumentException("CEP inválido!");
        }

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://viacep.com.br/ws/" + cepNumeros + "/json/"))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> resposta;
        try {
            resposta = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalArgumentException("Consulta de CEP interrompida!", e);
        } catch (IOException e) {
            throw new IllegalArgumentException("Não foi possível consultar o CEP!", e);
        }

        if (resposta.statusCode() != 200) {
            throw new IllegalArgumentException("Erro ao consultar CEP!");
        }

        ViaCepResponse endereco;
        try {
            endereco = jsonMapper.readValue(resposta.body(), ViaCepResponse.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Resposta inválida do ViaCEP!", e);
        }

        if (endereco == null || Boolean.TRUE.equals(endereco.getErro())) {
            throw new IllegalArgumentException("CEP não encontrado!");
        }

        return endereco;
    }
}
