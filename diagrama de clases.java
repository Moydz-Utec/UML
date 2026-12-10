import java.util.Date;
import java.util.List;

class Estudiante {
    private String idEstudiante;
    private String nombreCompleto;
    private String correoInstitucional;
    private String telefono;

    public boolean iniciarSesion() { return true; }
    public ReporteObjeto crearReporte() { return null; }
    public List<ReporteObjeto> buscarObjetos(String filtro) { return null; }
    public Reclamacion solicitarReclamo(String idObjeto) { return null; }
}

class ReporteObjeto {
    private String idObjeto;
    private String nombreObjeto;
    private String categoria;
    private String descripcion;
    private String lugar;
    private Date fechaReporte;
    private String tipoReporte;
    private String estado;

    public void actualizarEstado(String nuevoEstado) {}
    public void adjuntarFoto(String urlFoto) {}
    public boolean verificarPlazoCustodia() { return true; }
}

class Reclamacion {
    private String idReclamacion;
    private Date fechaSolicitud;
    private String detallePrueba;
    private String estadoReclamo;

    public void aprobarReclamo() {}
    public void rechazarReclamo(String motivo) {}
}

class Encargado {
    private String idEncargado;
    private String nombre;
    private String oficinaUbicacion;

    public boolean validarPropiedad(Reclamacion reclamo) { return true; }
    public Entrega registrarEntrega(ReporteObjeto objeto) { return null; }
}

class Entrega {
    private String idEntrega;
    private Date fechaEntrega;
    private String observaciones;

    public String generarComprobante() { return ""; }
}