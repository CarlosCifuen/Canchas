public class Evento {
    // atributos
    private int id;
    private String responsable;
    private String nombre;
    private String tipoevento;
    private String fecha;     
    private int horainicio;  
    private int horafin;  
    private int participantes;

    public Evento(int id, String responsable, String nombre, String tipoevento,
                  String fecha, int horainicio, int horafin, int participantes) {
        this.id = id;
        this.responsable = responsable;
        this.nombre = nombre;
        this.tipoevento = tipoevento;
        this.fecha = fecha;
        this.horainicio = horainicio;
        this.horafin = horafin;
        this.participantes = participantes;
    }

    // getters / setters
    public int getid() { return id; }
    public void setid(int id) { this.id = id; }

    public String getresponsable() { return responsable; }
    public void setresponsable(String responsable) { this.responsable = responsable; }

    public String getnombre() { return nombre; }
    public void setnombre(String nombre) { this.nombre = nombre; }

    public String gettipoevento() { return tipoevento; }
    public void settipoevento(String tipoevento) { this.tipoevento = tipoevento; }

    public String getfecha() { return fecha; }
    public void setfecha(String fecha) { this.fecha = fecha; }

    public int gethorainicio() { return horainicio; }
    public void sethorainicio(int h) { this.horainicio = h; }

    public int gethorafin() { return horafin; }
    public void sethorafin(int h) { this.horafin = h; }

    public int getparticipantes() { return participantes; }
    public void setparticipantes(int p) { this.participantes = p; }
}
