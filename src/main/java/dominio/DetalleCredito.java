package dominio;

import java.util.Date;

public class DetalleCredito {
    private int detalleId;
    private int detalleCreditoId;
    private int detalleNumCuota;
    private double detalleValorMensual;
    private float detalleInteres;
    private float detalleCapital;
    private double detalleDeudaTotal;
    private Date detalleFechaRegistro;

    public DetalleCredito() {}

    // Constructor para eliminar
    public DetalleCredito(int detalleId) {
        this.detalleId = detalleId;
    }

    // Constructor para insertar
    public DetalleCredito(int detalleCreditoId, int detalleNumCuota, double detalleValorMensual,
                          float detalleInteres, float detalleCapital,
                          double detalleDeudaTotal, Date detalleFechaRegistro) {
        this.detalleCreditoId = detalleCreditoId;
        this.detalleNumCuota = detalleNumCuota;
        this.detalleValorMensual = detalleValorMensual;
        this.detalleInteres = detalleInteres;
        this.detalleCapital = detalleCapital;
        this.detalleDeudaTotal = detalleDeudaTotal;
        this.detalleFechaRegistro = detalleFechaRegistro;
    }

    // Constructor para actualizar
    public DetalleCredito(int detalleId, int detalleCreditoId, int detalleNumCuota, double detalleValorMensual,
                          float detalleInteres, float detalleCapital,
                          double detalleDeudaTotal, Date detalleFechaRegistro) {
        this.detalleId = detalleId;
        this.detalleCreditoId = detalleCreditoId;
        this.detalleNumCuota = detalleNumCuota;
        this.detalleValorMensual = detalleValorMensual;
        this.detalleInteres = detalleInteres;
        this.detalleCapital = detalleCapital;
        this.detalleDeudaTotal = detalleDeudaTotal;
        this.detalleFechaRegistro = detalleFechaRegistro;
    }

    public int getDetalleId() { return detalleId; }
    public void setDetalleId(int detalleId) { this.detalleId = detalleId; }

    public int getDetalleCreditoId() { return detalleCreditoId; }
    public void setDetalleCreditoId(int detalleCreditoId) { this.detalleCreditoId = detalleCreditoId; }

    public int getDetalleNumCuota() { return detalleNumCuota; }
    public void setDetalleNumCuota(int detalleNumCuota) { this.detalleNumCuota = detalleNumCuota; }

    public double getDetalleValorMensual() { return detalleValorMensual; }
    public void setDetalleValorMensual(double detalleValorMensual) { this.detalleValorMensual = detalleValorMensual; }

    public float getDetalleInteres() { return detalleInteres; }
    public void setDetalleInteres(float detalleInteres) { this.detalleInteres = detalleInteres; }

    public float getDetalleCapital() { return detalleCapital; }
    public void setDetalleCapital(float detalleCapital) { this.detalleCapital = detalleCapital; }

    public double getDetalleDeudaTotal() { return detalleDeudaTotal; }
    public void setDetalleDeudaTotal(double detalleDeudaTotal) { this.detalleDeudaTotal = detalleDeudaTotal; }

    public Date getDetalleFechaRegistro() { return detalleFechaRegistro; }
    public void setDetalleFechaRegistro(Date detalleFechaRegistro) { this.detalleFechaRegistro = detalleFechaRegistro; }
}