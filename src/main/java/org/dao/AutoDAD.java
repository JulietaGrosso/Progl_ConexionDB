package org.dao;

import conexion.AdministradorConexion;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AutoDAD {

    private static Connection conn;

    public void insertarAuto(Auto auto) throws SQLException {

        conn = AdministradorConexion.obtenerConexion();
        //establecer conexion a la base de datos


        // Paso 2: crear String consulta SQL
        String sql =
                "INSERT INTO autos(idAuto,patente,color,anio,kilometraje,marca,modelo)" +
                        "VALUES (" + auto.getIdAuto() + "," +
                        "'" + auto.getPatente() + "," +
                        "," + auto.getColor() + "," +
                        "," + auto.getAnio() + "," +
                        "," + auto.getKilometraje() + "," +
                        "," + auto.getMarca() + "," +
                        "," + auto.getModelo() + ",";

        //Paso 3: crear instruccion
        Statement st = null;
        try {
            st = conn.createStatement();

            //paso 4
            st.execute(sql);

            //paso 5
            st.close();
            conn.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Auto> findAll() {
        //1 Conectar
        conn = AdministradorConexion.obtenerConexion();

        //2 crear consulta SQL
        String sql = "SELECT * FROM autos order by patente";

        //3 crear statement y result

        Statement st = null;
        ResultSet rs = null;
        List<Auto> listaAutos = new ArrayList<>();

        try {
            //paso 3 crear instruccion
            st = conn.createStatement();
            //paso 4 ejecutar consulta y guarda el resultado en result
            rs = st.executeQuery(sql);

            //paso 5 recorrer el resultset y guardar los autos en una lista
            while (rs.next()) {
                Auto auto = new Auto();
                auto.setIdAuto(rs.getInt("idAuto"));
                auto.setAnio(rs.getInt("anio"));
                auto.setPatente(rs.getString("patente"));
                auto.setColor(rs.getString("color"));
                auto.setKilometraje(rs.getInt("kilometraje"));
//                 auto.setMarca(Marca.valueOf(rs.getInt("marca")));
                //auto.setIdAuto(rs.getString("modelo"));

                listaAutos.add(auto);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

  return  listaAutos;
    }

}