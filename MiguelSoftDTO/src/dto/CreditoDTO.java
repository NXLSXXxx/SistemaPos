package dto;

import java.sql.Date;

public class CreditoDTO {

    private int idCredito;
    private int idVenta;
    private double saldo;
    private Date fechaInicio;
    private Date fechaVencimiento;
    private String estado;

    public CreditoDTO() {}

    public CreditoDTO(int idCredito, int idVenta, double saldo, Date fechaInicio, Date fechaVencimiento, String estado) {
        this.idCredito = idCredito;
        this.idVenta = idVenta;
        this.saldo = saldo;
        this.fechaInicio = fechaInicio;
        this.fechaVencimiento = fechaVencimiento;
        this.estado = estado;
    }

    public int getIdCredito() { return idCredito; }
    public void setIdCredito(int idCredito) { this.idCredito = idCredito; }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }

    public Date getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(Date fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}