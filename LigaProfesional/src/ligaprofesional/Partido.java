package ligaprofesional;

public class Partido {

    private Equipo equipo1;
    private Equipo equipo2;

    public Partido(Equipo equipo1, Equipo equipo2) {
        this.equipo1 = equipo1;
        this.equipo2 = equipo2;
    }

    public Equipo getGanador() {

        if (Math.random() < 0.5) {
            return equipo1;
        } else {
            return equipo2;
        }
    }

    public void mostrarPartido() {

        System.out.println(
                equipo1.getNombre()
                + " VS "
                + equipo2.getNombre()
        );
    }
}
