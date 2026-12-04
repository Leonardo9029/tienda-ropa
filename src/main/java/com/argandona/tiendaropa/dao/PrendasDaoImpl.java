package com.argandona.tiendaropa.dao;


import com.argandona.tiendaropa.database.ConexionDB;
import com.argandona.tiendaropa.model.Pantalon;
import com.argandona.tiendaropa.model.Polera;
import com.argandona.tiendaropa.model.Prenda;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PrendasDaoImpl implements IPrendasDao {

    private static final String LISTAR = "SELECT "
            + "id, descripcion, esDeTemporada, stock, precio, esMangaLarga, talla, tieneBolsillos, corte, tipo "
            + "FROM prendas";

    private static final String CREAR = "INSERT INTO prendas " +
            "(descripcion, esDeTemporada, stock, precio, esMangaLarga, talla, tieneBolsillos, corte, tipo) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String ACTUALIZAR = "UPDATE prendas SET " +
            "descripcion = ?, esDeTemporada = ?, stock = ?, precio = ?, " +
            "esMangaLarga = ?, talla = ?, tieneBolsillos = ?, corte = ?, tipo = ? " +
            "WHERE id = ?";

    private static final String ELIMINAR = "DELETE FROM prendas WHERE id = ?";

    private static final String BUSCAR_POR_ID = "SELECT "
            + "id, descripcion, esDeTemporada, stock, precio, esMangaLarga, talla, tieneBolsillos, corte, tipo "
            + "FROM prendas WHERE id = ?";

    @Override
    public List<Prenda> obtenerPrendas() throws PrendasDaoException {
        List<Prenda> listadoDePrendas = new ArrayList<>();
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(LISTAR);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String tipoPrenda = rs.getString("tipo");
                long id = rs.getLong("id");
                String descripcion = rs.getString("descripcion");
                boolean esDeTemporada = rs.getBoolean("esDeTemporada");
                int stock = rs.getInt("stock");
                double precio = rs.getDouble("precio");
                boolean esMangaLarga = rs.getBoolean("esMangaLarga");
                String talla = rs.getString("talla");
                boolean tieneBolsillos = rs.getBoolean("tieneBolsillos");
                String corte = rs.getString("corte");

                if (tipoPrenda.equals("polera")) {
                    Polera p = new Polera(id, esDeTemporada, descripcion, stock, precio, esMangaLarga, talla);
                    listadoDePrendas.add(p);
                } else if (tipoPrenda.equals("pantalon")) {
                    Pantalon p = new Pantalon(id, esDeTemporada, descripcion, stock, precio, tieneBolsillos, corte);
                    listadoDePrendas.add(p);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new PrendasDaoException("Error SQL:" + ex.getMessage());
        }
        return listadoDePrendas;
    }

    @Override
    public Prenda obtenerPrendaPorId(Long id) throws PrendasDaoException {
        Prenda p = null;
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(BUSCAR_POR_ID);
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String tipoPrenda = rs.getString("tipo");
                long idPrenda = rs.getLong("id");
                String descripcion = rs.getString("descripcion");
                boolean esDeTemporada = rs.getBoolean("esDeTemporada");
                int stock = rs.getInt("stock");
                double precio = rs.getDouble("precio");
                boolean esMangaLarga = rs.getBoolean("esMangaLarga");
                String talla = rs.getString("talla");
                boolean tieneBolsillos = rs.getBoolean("tieneBolsillos");
                String corte = rs.getString("corte");

                if (tipoPrenda.equals("polera")) {
                    p = new Polera(idPrenda, esDeTemporada, descripcion, stock, precio, esMangaLarga, talla);
                } else if (tipoPrenda.equals("pantalon")) {
                    p = new Pantalon(idPrenda, esDeTemporada, descripcion, stock, precio, tieneBolsillos, corte);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new PrendasDaoException("Error SQL:" + ex.getMessage());
        }
        return p;
    }

    @Override
    public void crearPrenda(Prenda prenda) throws PrendasDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(CREAR);
            if (prenda instanceof Polera) {
                Polera p = (Polera) prenda;
                ps.setString(1, p.getDescripcion());
                ps.setBoolean(2, p.isEsDeTemporada());
                ps.setInt(3, p.getStock());
                ps.setDouble(4, p.getPrecio());
                ps.setBoolean(5, p.isEsMangaLarga());
                ps.setString(6, p.getTalla());
                ps.setBoolean(7, false);
                ps.setNull(8, Types.VARCHAR);
                ps.setString(9, "polera");
                ps.executeUpdate();

            } else if (prenda instanceof Pantalon) {
                Pantalon p = (Pantalon) prenda;
                ps.setString(1, p.getDescripcion());
                ps.setBoolean(2, p.isEsDeTemporada());
                ps.setInt(3, p.getStock());
                ps.setDouble(4, p.getPrecio());
                ps.setBoolean(5, false);
                ps.setNull(6, Types.VARCHAR);
                ps.setBoolean(7, p.isTieneBolsillos());
                ps.setString(8, p.getCorte());
                ps.setString(9, "pantalon");
                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new PrendasDaoException("Error SQL:" + ex.getMessage());
        }
    }

    @Override
    public void actualizarPrenda(Long id, Prenda prenda) throws PrendasDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(ACTUALIZAR);
            if (prenda instanceof Polera) {
                Polera p = (Polera) prenda;
                ps.setString(1, p.getDescripcion());
                ps.setBoolean(2, p.isEsDeTemporada());
                ps.setInt(3, p.getStock());
                ps.setDouble(4, p.getPrecio());
                ps.setBoolean(5, p.isEsMangaLarga());
                ps.setString(6, p.getTalla());
                ps.setBoolean(7, false);
                ps.setNull(8, Types.VARCHAR);
                ps.setString(9, "polera");

                ps.setLong(10, id);
                ps.executeUpdate();

            } else if (prenda instanceof Pantalon) {
                Pantalon p = (Pantalon) prenda;
                ps.setString(1, p.getDescripcion());
                ps.setBoolean(2, p.isEsDeTemporada());
                ps.setInt(3, p.getStock());
                ps.setDouble(4, p.getPrecio());
                ps.setBoolean(5, false);
                ps.setNull(6, Types.VARCHAR);
                ps.setBoolean(7, p.isTieneBolsillos());
                ps.setString(8, p.getCorte());
                ps.setString(9, "pantalon");

                ps.setLong(10, id);
                ps.executeUpdate();
            }

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new PrendasDaoException("Error SQL:" + ex.getMessage());
        }
    }

    @Override
    public void eliminarPrendaPorId(Long id) throws PrendasDaoException {
        try {
            Connection con = ConexionDB.obtenerConexion();
            PreparedStatement ps = con.prepareStatement(ELIMINAR);

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("Error SQL:" + ex.getMessage());
            throw new PrendasDaoException("Error SQL:" + ex.getMessage());
        }
    }

    /* Solo para test */
    public static void main(String[] args) {
        IPrendasDao dao = new PrendasDaoImpl();
        // Polera n = new Polera(0, true, "Polera basica algodon", 20, 9990, false, "M");
        // Pantalon n = new Pantalon(0, false, "Jeans clasico", 10, 24990, true, "Slim");
        // dao.crearPrenda(n);

        // dao.eliminarPrendaPorId(1L);
        List<Prenda> listado = dao.obtenerPrendas();

        for (Prenda p: listado) {
            System.out.println(p.toString());
        }

        /*System.out.println("-------");
        Prenda p1 = dao.obtenerPrendaPorId(1L);
        System.out.println(p1);*/
    }
}
