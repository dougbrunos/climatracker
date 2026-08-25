package com.github.dougbrunos.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.dougbrunos.dao.CidadeDAO;
import com.github.dougbrunos.dao.CidadeDAOImpl;
import com.github.dougbrunos.dao.RegistroClimaDAO;
import com.github.dougbrunos.dao.RegistroClimaDAOImpl;
import com.github.dougbrunos.model.Cidade;
import com.github.dougbrunos.model.RegistroClima;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class ApiService {

    public RegistroClima getClima(String nomeCidade, String uf) throws IOException, InterruptedException {
        String chaveApi = "chave";

        String localidade = nomeCidade + "," + uf;
        String localidadeFormatada = URLEncoder.encode(localidade, StandardCharsets.UTF_8);

        String url = String.format("https://api.hgbrasil.com/weather?city_name=%s&key=%s", localidadeFormatada, chaveApi);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();

        JsonNode rootNode = mapper.readTree(response.body());

        JsonNode climaNode = rootNode.path("results");

        Cidade cidade = mapper.treeToValue(climaNode, Cidade.class);
        CidadeDAO cidadeDAO = new CidadeDAOImpl();

        Cidade cidadeExistente = cidadeDAO.buscarPorNome(cidade.getNome());

        long id;
        if (cidadeExistente != null) {
            id = cidadeExistente.getId();
        } else {
            id = cidadeDAO.salvar(cidade);
        }

        RegistroClima registroClima = mapper.treeToValue(climaNode, RegistroClima.class);
        registroClima.setCidadeId(id);

        RegistroClimaDAO registroClimaDAO = new RegistroClimaDAOImpl();
        registroClimaDAO.salvar(registroClima);

        return registroClima;
    }


}
