/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.juice;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sqladmin
 */
public class ContratoJuice {
    private String contrato;
    private String cuentaJuice;
    private String serial;
    Movimientos movimiento = null;
    List<Movimientos> movimientos = new ArrayList<>();

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getCuentaJuice() {
        return cuentaJuice;
    }

    public void setCuentaJuice(String cuentaJuice) {
        this.cuentaJuice = cuentaJuice;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public Movimientos getMovimiento() {
        return movimiento;
    }

    public void setMovimiento(Movimientos movimiento) {
        this.movimiento = movimiento;
    }

    public List<Movimientos> getMovimientos() {
        return movimientos;
    }

    public void setMovimientos(List<Movimientos> movimientos) {
        this.movimientos = movimientos;
    }
    
    
}
