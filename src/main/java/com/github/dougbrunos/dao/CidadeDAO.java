package com.github.dougbrunos.dao;

import com.github.dougbrunos.model.Cidade;

public interface CidadeDAO {

    long salvar(Cidade cidade);
    Cidade buscarPorId(long id);
    Cidade buscarPorNome(String nome);

}