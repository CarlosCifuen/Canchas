public class Reserva {
    // atributos
    private int id;
    private Evento evento;
    private Cancha cancha;
    private int costototal;
    private int deposito;
    private String estado; 

    public Reserva(int id, Evento evento, Cancha cancha, int costototal, int deposito, String estado) {
        this.id = id;
        this.evento = evento;
        this.cancha = cancha;
        this.costototal = costototal;
        this.deposito = deposito;
        this.estado = estado;
    }

    // getters / setters
    public int getid() { return id; }
    public void setid(int id) { this.id = id; }

    public Evento getevento() { return evento; }
    public void setevento(Evento e) { this.evento = e; }

    public Cancha getcancha() { return cancha; }
    public void setcancha(Cancha c) { this.cancha = c; }

    public int getcostototal() { return costototal; }
    public void setcostototal(int c) { this.costototal = c; }

    public int getdeposito() { return deposito; }
    public void setdeposito(int d) { this.deposito = d; }

    public String getestado() { return estado; }
    public void setestado(String e) { this.estado = e; }
}
