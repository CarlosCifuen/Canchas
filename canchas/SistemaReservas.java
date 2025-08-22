
public class SistemaReservas {
    // reglas simples
    private int horarioinicio = 6;
    private int horariofin = 22;
    private int depositominimo = 30; 

    // arreglos
    private Cancha[] canchas;
    private int ncanchas;

    private Solicitud[] solicitudes;
    private int nsolicitudes;

    private Reserva[] reservas;
    private int nreservas;

    // cola de espera 
    private Solicitud[] listaespera;
    private int head = 0, tail = 0, capacidadEspera;

    public SistemaReservas(int maxCanchas, int maxSolicitudes, int maxReservas, int maxEspera) {
        this.canchas = new Cancha[maxCanchas];
        this.solicitudes = new Solicitud[maxSolicitudes];
        this.reservas = new Reserva[maxReservas];
        this.listaespera = new Solicitud[maxEspera];
        this.capacidadEspera = maxEspera;
        this.ncanchas = 0;
        this.nsolicitudes = 0;
        this.nreservas = 0;
    }

    // acceso a reglas 
    public int gethorarioinicio() { return horarioinicio; }
    public int gethorariofin() { return horariofin; }
    public int getdepositominimo() { return depositominimo; }
    public void setdepositominimo(int d) { this.depositominimo = d; }

    // canchas
    public boolean agregarcancha(Cancha c) {
        if (ncanchas >= canchas.length) return false;
        canchas[ncanchas++] = c;
        return true;
    }

    public Cancha buscarcanchadisponible(String fecha, int horai, int horaf, String tipoPreferido, int minCapacidad) {
        for (int i = 0; i < ncanchas; i++) {
            Cancha c = canchas[i];
            boolean tipoOk = (tipoPreferido == null || tipoPreferido.isEmpty()) || c.gettipo().equalsIgnoreCase(tipoPreferido);
            boolean capOk = c.getcapacidad() >= minCapacidad;
            if (tipoOk && capOk && !c.haychoque(fecha, horai, horaf)) {
                return c;
            }
        }
        return null;
    }

    // solicitudes
    public boolean registrarsolicitud(Solicitud s) {
        if (nsolicitudes >= solicitudes.length) return false;
        solicitudes[nsolicitudes++] = s;
        return true;
    }

    // reservas
    public boolean registrarreserva(Reserva r) {
        if (nreservas >= reservas.length) return false;
        reservas[nreservas++] = r;
        return true;
    }

    public boolean cancelarreserva(int idreserva) {
        for (int i = 0; i < nreservas; i++) {
            if (reservas[i].getid() == idreserva && reservas[i].getestado().equals("ACTIVA")) {
                reservas[i].setestado("CANCELADA");
                return true;
            }
        }
        return false;
    }

    public Reserva[] listarreservasporcancha(int numero) {
        // contar
        int count = 0;
        for (int i = 0; i < nreservas; i++) {
            if (reservas[i].getcancha().getnumero() == numero) count++;
        }
        Reserva[] out = new Reserva[count];
        int j = 0;
        for (int i = 0; i < nreservas; i++) {
            if (reservas[i].getcancha().getnumero() == numero) out[j++] = reservas[i];
        }
        return out;
    }

    // cola de espera
    public boolean encolar(Solicitud s) {
        int next = (tail + 1) % capacidadEspera;
        if (next == head) return false; // llena
        listaespera[tail] = s;
        tail = next;
        return true;
    }

    public Solicitud desencolar() {
        if (head == tail) return null; // vacía
        Solicitud s = listaespera[head];
        head = (head + 1) % capacidadEspera;
        return s;
    }

    // getters 
    public Cancha[] getcanchas() {
        Cancha[] out = new Cancha[ncanchas];
        for (int i = 0; i < ncanchas; i++) out[i] = canchas[i];
        return out;
    }

    public Solicitud[] getsolicitudes() {
        Solicitud[] out = new Solicitud[nsolicitudes];
        for (int i = 0; i < nsolicitudes; i++) out[i] = solicitudes[i];
        return out;
    }

    public Reserva[] getreservas() {
        Reserva[] out = new Reserva[nreservas];
        for (int i = 0; i < nreservas; i++) out[i] = reservas[i];
        return out;
    }
}
