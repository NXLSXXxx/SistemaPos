package dto;

import java.sql.Date;

public class PagoCreditoDTO {

    private int idPago;
    private int idCredito;
    private Date fecha;
    private double monto;

    public PagoCreditoDTO() {}

    public PagoCreditoDTO(int idPago, int idCredito, Date fecha, double monto) {
        this.idPago = idPago;
        this.idCredito = idCredito;
        this.fecha = fecha;
        this.monto = monto;
    }

    public int getIdPago() { return idPago; }
    public void setIdPago(int idPago) { this.idPago = idPago; }

    public int getIdCredito() { return idCredito; }
    public void setIdCredito(int idCredito) { this.idCredito = idCredito; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public double getMonto() { return monto; }
    public void setMonto(double monto) { this.monto = monto; }
}