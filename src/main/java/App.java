import conexion.AdministradorConexion;
import org.dao.Auto;
import org.dao.AutoDAD;
import org.dao.Marca;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class App {

    public static void main( String[] args ) {
        System.out.println("Hello World!");


        Connection miConexion = AdministradorConexion.obtenerConexion();

        Auto auto = new Auto("aaaa", "Blanco", 2025, 897, Marca.Chevrolet,"" );

        //guardo en la bd
        AutoDAD autoDAD = new AutoDAD();
        try {
            autoDAD.insertarAuto(auto);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        List<Auto> miLista = autoDAD.findAll();
        if(!miLista.isEmpty()){
            for(Auto auto1 : miLista){
                System.out.println(auto1.toString());
            }
        }

    }

}
