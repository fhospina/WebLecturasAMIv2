/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.modelo;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Embeddable;

/**
 *
 * @author sqladmin
 */
@Embeddable
public class MeteracctsPK implements Serializable {

    @Basic(optional = false)
    @Column(name = "SERIALNUMBER")
    private long serialnumber;
    @Basic(optional = false)
    @Column(name = "SERIALPORT")
    private short serialport;

    public MeteracctsPK() {
    }

    public MeteracctsPK(long serialnumber, short serialport) {
        this.serialnumber = serialnumber;
        this.serialport = serialport;
    }

    public long getSerialnumber() {
        return serialnumber;
    }

    public void setSerialnumber(long serialnumber) {
        this.serialnumber = serialnumber;
    }

    public short getSerialport() {
        return serialport;
    }

    public void setSerialport(short serialport) {
        this.serialport = serialport;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (int) serialnumber;
        hash += (int) serialport;
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MeteracctsPK)) {
            return false;
        }
        MeteracctsPK other = (MeteracctsPK) object;
        if (this.serialnumber != other.serialnumber) {
            return false;
        }
        if (this.serialport != other.serialport) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "modelo.MeteracctsPK[ serialnumber=" + serialnumber + ", serialport=" + serialport + " ]";
    }
    
}
