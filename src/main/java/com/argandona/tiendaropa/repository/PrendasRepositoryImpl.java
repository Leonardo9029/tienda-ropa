package com.argandona.tiendaropa.repository;

import com.argandona.tiendaropa.dao.IPrendasDao;
import com.argandona.tiendaropa.dao.PrendasDaoException;
import com.argandona.tiendaropa.dao.PrendasDaoImpl;
import com.argandona.tiendaropa.model.Prenda;

import java.util.List;

public class PrendasRepositoryImpl implements IPrendasRepository {
    IPrendasDao dao;

    public PrendasRepositoryImpl() {
        this.dao = new PrendasDaoImpl();
    }

    @Override
    public List<Prenda> obtenerPrendas() throws PrendasDaoException {
        return this.dao.obtenerPrendas();
    }

    @Override
    public Prenda obtenerPrendaPorId(Long id) throws PrendasDaoException {
        return this.dao.obtenerPrendaPorId(id);
    }

    @Override
    public void crearPrenda(Prenda prenda) throws PrendasDaoException {
        this.dao.crearPrenda(prenda);
    }

    @Override
    public void actualizarPrenda(Long id, Prenda prenda) throws PrendasDaoException {
        this.dao.actualizarPrenda(id, prenda);
    }

    @Override
    public void eliminarPrendaPorId(Long id) throws PrendasDaoException {
        this.dao.eliminarPrendaPorId(id);
    }
}
