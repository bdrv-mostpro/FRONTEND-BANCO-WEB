package dominio;

import java.util.Date;

public class Cuenta {
    private int ctaId;
    private int ctaCliente;
    private String ctaTipo;
    private String ctaNumero;
    private Date ctaRegistro;

    public Cuenta() {}

    // Constructor para eliminar
    public Cuenta(int ctaId) {
        this.ctaId = ctaId;
    }

    // Constructor para insertar
    public Cuenta(int ctaCliente, String ctaTipo, String ctaNumero, Date ctaRegistro) {
        this.ctaCliente = ctaCliente;
        this.ctaTipo = ctaTipo;
        this.ctaNumero = ctaNumero;
        this.ctaRegistro = ctaRegistro;
    }

    // Constructor para actualizar
    public Cuenta(int ctaId, int ctaCliente, String ctaTipo, String ctaNumero, Date ctaRegistro) {
        this.ctaId = ctaId;
        this.ctaCliente = ctaCliente;
        this.ctaTipo = ctaTipo;
        this.ctaNumero = ctaNumero;
        this.ctaRegistro = ctaRegistro;
    }

    public int getCtaId() { return ctaId; }
    public void setCtaId(int ctaId) { this.ctaId = ctaId; }

    public int getCtaCliente() { return ctaCliente; }
    public void setCtaCliente(int ctaCliente) { this.ctaCliente = ctaCliente; }

    public String getCtaTipo() { return ctaTipo; }
    public void setCtaTipo(String ctaTipo) { this.ctaTipo = ctaTipo; }

    public String getCtaNumero() { return ctaNumero; }
    public void setCtaNumero(String ctaNumero) { this.ctaNumero = ctaNumero; }

    public Date getCtaRegistro() { return ctaRegistro; }
    public void setCtaRegistro(Date ctaRegistro) { this.ctaRegistro = ctaRegistro; }
}