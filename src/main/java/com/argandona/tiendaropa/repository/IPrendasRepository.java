package com.argandona.tiendaropa.repository;

import com.argandona.tiendaropa.dao.PrendasDaoException;
import com.argandona.tiendaropa.model.Prenda;

import java.util.List;

public interface IPrendasRepository {
    List<Prenda> obtenerPrendas() throws PrendasDaoException;
    Prenda obtenerPrendaPorId(Long id) throws PrendasDaoException;
    void crearPrenda(Prenda prenda) throws PrendasDaoException;
    void actualizarPrenda(Long id, Prenda prenda) throws PrendasDaoException;
    void eliminarPrendaPorId(Long id) throws PrendasDaoException;
}
