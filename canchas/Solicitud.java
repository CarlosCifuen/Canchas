public class Solicitud {
    // atributos
    private int id;
    private Evento evento;
    private int canchapreferida;    
    private String fechasolicitud;  
    private boolean depositopagado;
    private String estado;          

    public Solicitud(int id, Evento evento, int canchapreferida, String fechasolicitud,
                     boolean depositopagado, String estado) {
        this.id = id;
        this.evento = evento;
        this.canchapreferida = canchapreferida;
        this.fechasolicitud = fechasolicitud;
        this.depositopagado = depositopagado;
        this.estado = estado;
    }

    // getters / setters
    public int getid() { return id; }
    public void setid(int id) { this.id = id; }

    public Evento getevento() { return evento; }
    public void setevento(Evento e) { this.evento = e; }

    public int getcanchapreferida() { return canchapreferida; }
    public void setcanchapreferida(int c) { this.canchapreferida = c; }

    public String getfechasolicitud() { return fechasolicitud; }
    public void setfechasolicitud(String f) { this.fechasolicitud = f; }

    public boolean isdepositopagado() { return depositopagado; }
    public void setdepositopagado(boolean p) { this.depositopagado = p; }

    public String getestado() { return estado; }
    public void setestado(String e) { this.estado = e; }
}
