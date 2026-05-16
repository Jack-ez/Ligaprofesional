package ligaprofesional;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class ArchivoEquipos {

    public static ArrayList<Equipo> leerArchivo(
            String nombreArchivo) {

        ArrayList<Equipo> equipos =
                new ArrayList<>();

        try {

        	java.io.File archivo = new java.io.File("src/ligaprofesional/" + nombreArchivo);
            Scanner lector =
                    new Scanner(archivo);

            while (lector.hasNextLine()) {

                String nombre =
                        lector.nextLine();

                equipos.add(
                        new Equipo(nombre)
                );
            }

            lector.close();

        } catch (FileNotFoundException e) {

            System.out.println(
                    "ERROR: Archivo no encontrado."
            );
        }

        return equipos;
    }
}
