// Cancha.java
public class Cancha {
    // atributos
    private int numero;
    private String tipo;        
    private int capacidad;
    private int costohora;

    private Reserva[] reservas;
    private int nreservas;

    // constructor
    public Cancha(int numero, String tipo, int capacidad, int costohora, int maxReservas) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.costohora = costohora;
        this.reservas = new Reserva[maxReservas];
        this.nreservas = 0;
    }

    // getters / setters 
    public int getnumero() { return numero; }
    public void setnumero(int numero) { this.numero = numero; }

    public String gettipo() { return tipo; }
    public void settipo(String tipo) { this.tipo = tipo; }

    public int getcapacidad() { return capacidad; }
    public void setcapacidad(int capacidad) { this.capacidad = capacidad; }

    public int getcostohora() { return costohora; }
    public void setcostohora(int costo) { this.costohora = costo; }

    public boolean haychoque(String fecha, int horai, int horaf) {
        for (int i = 0; i < nreservas; i++) {
            Reserva r = reservas[i];
            if (r.getevento().getfecha().equals(fecha)) {
                int a = r.getevento().gethorainicio();
                int b = r.getevento().gethorafin();
                if (horai < b && horaf > a) return true;
            }
        }
        return false;
    }

    public boolean agregarreserva(Reserva r) {
        if (nreservas >= reservas.length) return false;
        reservas[nreservas++] = r;
        return true;
    }

    public Reserva[] obtenerreservas() {
        Reserva[] out = new Reserva[nreservas];
        for (int i = 0; i < nreservas; i++) out[i] = reservas[i];
        return out;
    }
}
