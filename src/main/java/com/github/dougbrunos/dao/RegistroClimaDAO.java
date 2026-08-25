package com.github.dougbrunos.dao;

import com.github.dougbrunos.model.RegistroClima;

import java.util.List;

public interface RegistroClimaDAO {

    void salvar(RegistroClima registro);
    List<RegistroClima> listarTodos();

}