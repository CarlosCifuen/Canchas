public class ReservaController {
    private SistemaReservas sistema;

    public ReservaController(SistemaReservas sistema) {
        this.sistema = sistema;
    }

    // validaciones de reglas
    private boolean validarreglas(Solicitud s, StringBuilder mensaje) {
        Evento e = s.getevento();

        if (e.gethorainicio() < sistema.gethorarioinicio() || e.gethorafin() > sistema.gethorariofin() || e.gethorafin() <= e.gethorainicio()) {
            mensaje.append("horario invalido");
            return false;
        }
        if (!s.isdepositopagado() || s.isdepositopagado() && sistema.getdepositominimo() > 0 && s.isdepositopagado() == false) {
            // ya validamos arriba isdepositopagado; línea redundante dejada simple
        }
        if (!s.isdepositopagado()) {
            mensaje.append("falta deposito");
            return false;
        }
        if (e.getparticipantes() <= 0) {
            mensaje.append("participantes invalidos");
            return false;
        }
        return true;
    }

    public boolean recibirsolicitud(Solicitud s, String tipocancha) {
        sistema.registrarsolicitud(s);

        StringBuilder msg = new StringBuilder();
        if (!validarreglas(s, msg)) {
            s.setestado("RECHAZADA");
            return false;
        }

        Evento e = s.getevento();
        // si el usuario puso un número de cancha preferida (>0), intentar primero esa
        Cancha canchaAsignada = null;
        if (s.getcanchapreferida() > 0) {
            for (Cancha c : sistema.getcanchas()) {
                if (c.getnumero() == s.getcanchapreferida() &&
                    c.getcapacidad() >= e.getparticipantes() &&
                    !c.haychoque(e.getfecha(), e.gethorainicio(), e.gethorafin())) {
                        canchaAsignada = c;
                        break;
                }
            }
        }
        // si no se pudo, buscar por tipo/capacidad
        if (canchaAsignada == null) {
            canchaAsignada = sistema.buscarcanchadisponible(
                e.getfecha(), e.gethorainicio(), e.gethorafin(),
                tipocancha, e.getparticipantes()
            );
        }

        if (canchaAsignada == null) {
            s.setestado("EN_ESPERA");
            sistema.encolar(s);
            return false;
        }

        // calcular costos (horas * costohora); suponemos horas enteras
        int horas = e.gethorafin() - e.gethorainicio();
        int costoTotal = horas * canchaAsignada.getcostohora();
        int deposito = Math.min(costoTotal, sistema.getdepositominimo()); // simple

        Reserva r = new Reserva(
            generaridreserva(), e, canchaAsignada, costoTotal, deposito, "ACTIVA"
        );
        // ligar a cancha
        canchaAsignada.agregarreserva(r);
        sistema.registrarreserva(r);

        s.setestado("ASIGNADA");
        return true;
    }

    public boolean cancelarreserva(int idreserva) {
        boolean ok = sistema.cancelarreserva(idreserva);
        if (ok) reasignardesdeespera(); // intentar reasignar
        return ok;
    }

    public void reasignardesdeespera() {
        Solicitud s;
        while ((s = sistema.desencolar()) != null) {
            String tipo = s.getevento().gettipoevento(); 
            boolean asignada = recibirsolicitud(s, tipo);
            if (!asignada) break; 
        }
    }

    private static int contadorReserva = 1;
    private int generaridreserva() { return contadorReserva++; }
}
