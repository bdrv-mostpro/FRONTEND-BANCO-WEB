package dominio;

import java.util.Date;

public class Credito {
    private int credId;
    private int credCliente;
    private double credValor;
    private float credTasa;
    private int credTiempo;
    private Date credFecha;

    public Credito() {}

    // Constructor para eliminar
    public Credito(int credId) {
        this.credId = credId;
    }

    // Constructor para insertar
    public Credito(int credCliente, double credValor, float credTasa, int credTiempo, Date credFecha) {
        this.credCliente = credCliente;
        this.credValor = credValor;
        this.credTasa = credTasa;
        this.credTiempo = credTiempo;
        this.credFecha = credFecha;
    }

    // Constructor para actualizar
    public Credito(int credId, int credCliente, double credValor, float credTasa, int credTiempo, Date credFecha) {
        this.credId = credId;
        this.credCliente = credCliente;
        this.credValor = credValor;
        this.credTasa = credTasa;
        this.credTiempo = credTiempo;
        this.credFecha = credFecha;
    }

    public int getCredId() { return credId; }
    public void setCredId(int credId) { this.credId = credId; }

    public int getCredCliente() { return credCliente; }
    public void setCredCliente(int credCliente) { this.credCliente = credCliente; }

    public double getCredValor() { return credValor; }
    public void setCredValor(double credValor) { this.credValor = credValor; }

    public float getCredTasa() { return credTasa; }
    public void setCredTasa(float credTasa) { this.credTasa = credTasa; }

    public int getCredTiempo() { return credTiempo; }
    public void setCredTiempo(int credTiempo) { this.credTiempo = credTiempo; }

    public Date getCredFecha() { return credFecha; }
    public void setCredFecha(Date credFecha) { this.credFecha = credFecha; }
}