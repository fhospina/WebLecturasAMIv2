/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package co.com.emcali.juice;

/**
 *
 */
public class Movimientos {
    private String inicio_periodo;
    private double lectura_inicio;
    private String fecha_lectura;
    private double lectura_dia;
    private double saldo_mes_anterior;
    private double recargas_acum;
    private double recargas;
    private double consumo_acum;
    private double consumo;
    private double saldo;
    private int dia_ciclo;
    private int total_dias_ciclo;
    private String fecha;

    public String getInicio_periodo() {
        return inicio_periodo;
    }

    public void setInicio_periodo(String inicio_periodo) {
        this.inicio_periodo = inicio_periodo;
    }

    public double getLectura_inicio() {
        return lectura_inicio;
    }

    public void setLectura_inicio(double lectura_inicio) {
        this.lectura_inicio = lectura_inicio;
    }

    public String getFecha_lectura() {
        return fecha_lectura;
    }

    public void setFecha_lectura(String fecha_lectura) {
        this.fecha_lectura = fecha_lectura;
    }

    public double getLectura_dia() {
        return lectura_dia;
    }

    public void setLectura_dia(double lectura_dia) {
        this.lectura_dia = lectura_dia;
    }

    public double getSaldo_mes_anterior() {
        return saldo_mes_anterior;
    }

    public void setSaldo_mes_anterior(double saldo_mes_anterior) {
        this.saldo_mes_anterior = saldo_mes_anterior;
    }

    public double getRecargas_acum() {
        return recargas_acum;
    }

    public void setRecargas_acum(double recargas_acum) {
        this.recargas_acum = recargas_acum;
    }

    public double getRecargas() {
        return recargas;
    }

    public void setRecargas(double recargas) {
        this.recargas = recargas;
    }

    public double getConsumo_acum() {
        return consumo_acum;
    }

    public void setConsumo_acum(double consumo_acum) {
        this.consumo_acum = consumo_acum;
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getDia_ciclo() {
        return dia_ciclo;
    }

    public void setDia_ciclo(int dia_ciclo) {
        this.dia_ciclo = dia_ciclo;
    }

    public int getTotal_dias_ciclo() {
        return total_dias_ciclo;
    }

    public void setTotal_dias_ciclo(int total_dias_ciclo) {
        this.total_dias_ciclo = total_dias_ciclo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

        
}
