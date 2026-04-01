/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dto;

import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author sqladmin
 */
public class Resultado {
    private String lecturaMedidor;
    private Calendar fechaLectura; 
    private int estado = 0;
    private String contrato;
    private String producto;
    private int estadoUpdate = 0;
    private String mensajeUpdate = "";
    private String externalId = "";
    private String smInterfaceId = "";
    private String hs = "";
    private String clase = "";
    private String serial = "";
    private String medidor = "";
    
    public String getLecturaMedidor() {
        return lecturaMedidor;
    }

    public void setLecturaMedidor(String lecturaMedidor) {
        this.lecturaMedidor = lecturaMedidor;
    }

    public Calendar getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(Calendar fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public String getContrato() {
        return contrato;
    }

    public void setContrato(String contrato) {
        this.contrato = contrato;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getEstadoUpdate() {
        return estadoUpdate;
    }

    public void setEstadoUpdate(int estadoUpdate) {
        this.estadoUpdate = estadoUpdate;
    }

    public String getMensajeUpdate() {
        return mensajeUpdate;
    }

    public void setMensajeUpdate(String mensajeUpdate) {
        this.mensajeUpdate = mensajeUpdate;
    }

    public String getExternalId() {
        return externalId;
    }

    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public String getSmInterfaceId() {
        return smInterfaceId;
    }

    public void setSmInterfaceId(String smInterfaceId) {
        this.smInterfaceId = smInterfaceId;
    }

    public String getHs() {
        return hs;
    }

    public void setHs(String hs) {
        this.hs = hs;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }
    
}
