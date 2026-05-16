package ligaprofesional;

import java.util.ArrayList;
import java.util.Collections;

public class Sorteo {

    public static void generarPartidosRecursivo(
            ArrayList<Equipo> equipos,
            ArrayList<Partido> partidos) {

        if (equipos.size() == 0) {
            return;
        }

        Equipo e1 = equipos.remove(0);
        Equipo e2 = equipos.remove(0);

        Partido partido = new Partido(e1, e2);

        partidos.add(partido);

        generarPartidosRecursivo(equipos, partidos);
    }

    public static ArrayList<Equipo> simularEtapa(
            String etapa,
            ArrayList<Equipo> equipos) {

        System.out.println("\n========== "
                + etapa.toUpperCase()
                + " ==========");

        Collections.shuffle(equipos);

        ArrayList<Partido> partidos = new ArrayList<>();

        ArrayList<Equipo> copia =
                new ArrayList<>(equipos);

        generarPartidosRecursivo(copia, partidos);

        ArrayList<Equipo> ganadores =
                new ArrayList<>();

        int contador = 1;

        for (Partido p : partidos) {

            System.out.print("Partido "
                    + contador + ": ");

            p.mostrarPartido();

            Equipo ganador = p.getGanador();

            System.out.println(
                    "Ganador: "
                    + ganador.getNombre()
            );

            System.out.println();

            ganadores.add(ganador);

            contador++;
        }

        return ganadores;
    }
}
