package ligaprofesional;

import java.util.ArrayList;
import java.util.Scanner;

public class LigaProfesional {

    static Scanner sc = new Scanner(System.in);

    public static ArrayList<Equipo>
    ingresarEquiposManual(int cantidad) {

        ArrayList<Equipo> equipos =
                new ArrayList<>();

        System.out.println(
                "\nIngrese los equipos:"
        );

        for (int i = 1; i <= cantidad; i++) {

            System.out.print(
                    "Equipo " + i + ": "
            );

            String nombre = sc.nextLine();

            equipos.add(
                    new Equipo(nombre)
            );
        }

        return equipos;
    }

    public static ArrayList<Equipo>
    obtenerEquipos(int cantidad) {

        System.out.println(
                "\nDesea ingresar los equipos manualmente (M)"
        );

        System.out.println(
                "o leerlos desde un archivo (A)?"
        );

        String opcion = sc.nextLine();

        if (opcion.equalsIgnoreCase("M")) {

            return ingresarEquiposManual(cantidad);

        } else if (opcion.equalsIgnoreCase("A")) {

            System.out.print(
                    "Ingrese el nombre del archivo: "
            );

            String archivo = sc.nextLine();

            return ArchivoEquipos.leerArchivo(
                    archivo
            );

        } else {

            System.out.println("Opción inválida.");

            return new ArrayList<>();
        }
    }

    public static void torneoCompleto() {

        ArrayList<Equipo> equipos =
                obtenerEquipos(16);

        if (equipos.size() != 16) {

            System.out.println(
                    "Deben existir 16 equipos."
            );

            return;
        }

        ArrayList<Equipo> octavos =
                Sorteo.simularEtapa(
                        "Octavos de Final",
                        equipos
                );

        ArrayList<Equipo> cuartos =
                Sorteo.simularEtapa(
                        "Cuartos de Final",
                        octavos
                );

        ArrayList<Equipo> semifinal =
                Sorteo.simularEtapa(
                        "Semifinal",
                        cuartos
                );

        ArrayList<Equipo> finalistas =
                Sorteo.simularEtapa(
                        "Final",
                        semifinal
                );

        System.out.println(
                "================================="
        );

        System.out.println(
                "CAMPEÓN: "
                + finalistas.get(0).getNombre()
        );

        System.out.println(
                "================================="
        );
    }

    public static void simularUnaEtapa() {

        System.out.println("\n1. Octavos");
        System.out.println("2. Cuartos");
        System.out.println("3. Semifinal");
        System.out.println("4. Final");

        System.out.print(
                "Seleccione una etapa: "
        );

        int opcion =
                Integer.parseInt(sc.nextLine());

        int cantidad = 0;
        String nombreEtapa = "";

        switch (opcion) {

            case 1:
                cantidad = 16;
                nombreEtapa = "Octavos";
                break;

            case 2:
                cantidad = 8;
                nombreEtapa = "Cuartos";
                break;

            case 3:
                cantidad = 4;
                nombreEtapa = "Semifinal";
                break;

            case 4:
                cantidad = 2;
                nombreEtapa = "Final";
                break;

            default:
                System.out.println(
                        "Opción inválida."
                );
                return;
        }

        ArrayList<Equipo> equipos =
                obtenerEquipos(cantidad);

        if (equipos.size() != cantidad) {

            System.out.println(
                    "Cantidad incorrecta de equipos."
            );

            return;
        }

        Sorteo.simularEtapa(
                nombreEtapa,
                equipos
        );
    }

    public static void main(String[] args) {

        int opcion;

        do {

            System.out.println(
                    "\n========== MENÚ =========="
            );

            System.out.println(
                    "1. Simular torneo completo"
            );

            System.out.println(
                    "2. Simular solo una etapa"
            );

            System.out.println(
                    "3. Salir"
            );

            System.out.print(
                    "Seleccione una opción: "
            );

            opcion =
                    Integer.parseInt(sc.nextLine());

            switch (opcion) {

                case 1:
                    torneoCompleto();
                    break;

                case 2:
                    simularUnaEtapa();
                    break;

                case 3:
                    System.out.println(
                            "Programa finalizado."
                    );
                    break;

                default:
                    System.out.println(
                            "Opción inválida."
                    );
            }

        } while (opcion != 3);
    }
}
