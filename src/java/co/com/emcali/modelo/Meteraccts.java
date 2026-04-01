/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.modelo;

import java.io.Serializable;
import java.math.BigInteger;
import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sqladmin
 */
@Entity
@Table(name = "METERACCTS")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Meteraccts.findAll", query = "SELECT m FROM Meteraccts m")
    , @NamedQuery(name = "Meteraccts.findBySerialnumber", query = "SELECT m FROM Meteraccts m WHERE m.meteracctsPK.serialnumber = :serialnumber")
    , @NamedQuery(name = "Meteraccts.findBySerialport", query = "SELECT m FROM Meteraccts m WHERE m.meteracctsPK.serialport = :serialport")
    , @NamedQuery(name = "Meteraccts.findByUtilacctid", query = "SELECT m FROM Meteraccts m WHERE m.utilacctid = :utilacctid")
    , @NamedQuery(name = "Meteraccts.findByMetercustomeracctnum", query = "SELECT m FROM Meteraccts m WHERE m.metercustomeracctnum = :metercustomeracctnum")
    , @NamedQuery(name = "Meteraccts.findByMeterrateclass", query = "SELECT m FROM Meteraccts m WHERE m.meterrateclass = :meterrateclass")
    , @NamedQuery(name = "Meteraccts.findByMetertype", query = "SELECT m FROM Meteraccts m WHERE m.metertype = :metertype")
    , @NamedQuery(name = "Meteraccts.findByMeternumber", query = "SELECT m FROM Meteraccts m WHERE m.meternumber = :meternumber")
    , @NamedQuery(name = "Meteraccts.findByMeterrouteid", query = "SELECT m FROM Meteraccts m WHERE m.meterrouteid = :meterrouteid")
    , @NamedQuery(name = "Meteraccts.findByMetercyclenumber", query = "SELECT m FROM Meteraccts m WHERE m.metercyclenumber = :metercyclenumber")
    , @NamedQuery(name = "Meteraccts.findByMeterinitialread", query = "SELECT m FROM Meteraccts m WHERE m.meterinitialread = :meterinitialread")
    , @NamedQuery(name = "Meteraccts.findByMeteroffsetread", query = "SELECT m FROM Meteraccts m WHERE m.meteroffsetread = :meteroffsetread")
    , @NamedQuery(name = "Meteraccts.findByMeteroffset", query = "SELECT m FROM Meteraccts m WHERE m.meteroffset = :meteroffset")
    , @NamedQuery(name = "Meteraccts.findByMeteroffsetrecalc", query = "SELECT m FROM Meteraccts m WHERE m.meteroffsetrecalc = :meteroffsetrecalc")
    , @NamedQuery(name = "Meteraccts.findByMeterclass", query = "SELECT m FROM Meteraccts m WHERE m.meterclass = :meterclass")
    , @NamedQuery(name = "Meteraccts.findByMeterinitstate", query = "SELECT m FROM Meteraccts m WHERE m.meterinitstate = :meterinitstate")
    , @NamedQuery(name = "Meteraccts.findByMeterinitretry", query = "SELECT m FROM Meteraccts m WHERE m.meterinitretry = :meterinitretry")
    , @NamedQuery(name = "Meteraccts.findByMeteruser1", query = "SELECT m FROM Meteraccts m WHERE m.meteruser1 = :meteruser1")
    , @NamedQuery(name = "Meteraccts.findByMeteruser2", query = "SELECT m FROM Meteraccts m WHERE m.meteruser2 = :meteruser2")
    , @NamedQuery(name = "Meteraccts.findByCt", query = "SELECT m FROM Meteraccts m WHERE m.ct = :ct")
    , @NamedQuery(name = "Meteraccts.findByVt", query = "SELECT m FROM Meteraccts m WHERE m.vt = :vt")})
public class Meteraccts implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected MeteracctsPK meteracctsPK;
    @Column(name = "UTILACCTID")
    private Integer utilacctid;
    @Column(name = "METERCUSTOMERACCTNUM")
    private String metercustomeracctnum;
    @Column(name = "METERRATECLASS")
    private String meterrateclass;
    @Column(name = "METERTYPE")
    private String metertype;
    @Column(name = "METERNUMBER")
    private String meternumber;
    @Column(name = "METERROUTEID")
    private String meterrouteid;
    @Column(name = "METERCYCLENUMBER")
    private Short metercyclenumber;
    @Column(name = "METERINITIALREAD")
    private BigInteger meterinitialread;
    @Column(name = "METEROFFSETREAD")
    private BigInteger meteroffsetread;
    @Column(name = "METEROFFSET")
    private BigInteger meteroffset;
    @Column(name = "METEROFFSETRECALC")
    private Short meteroffsetrecalc;
    @Column(name = "METERCLASS")
    private Short meterclass;
    @Column(name = "METERINITSTATE")
    private Short meterinitstate;
    @Column(name = "METERINITRETRY")
    private Short meterinitretry;
    @Column(name = "METERUSER1")
    private String meteruser1;
    @Column(name = "METERUSER2")
    private String meteruser2;
    @Column(name = "CT")
    private BigInteger ct;
    @Column(name = "VT")
    private BigInteger vt;

    public Meteraccts() {
    }

    public Meteraccts(MeteracctsPK meteracctsPK) {
        this.meteracctsPK = meteracctsPK;
    }

    public Meteraccts(long serialnumber, short serialport) {
        this.meteracctsPK = new MeteracctsPK(serialnumber, serialport);
    }

    public MeteracctsPK getMeteracctsPK() {
        return meteracctsPK;
    }

    public void setMeteracctsPK(MeteracctsPK meteracctsPK) {
        this.meteracctsPK = meteracctsPK;
    }

    public Integer getUtilacctid() {
        return utilacctid;
    }

    public void setUtilacctid(Integer utilacctid) {
        this.utilacctid = utilacctid;
    }

    public String getMetercustomeracctnum() {
        return metercustomeracctnum;
    }

    public void setMetercustomeracctnum(String metercustomeracctnum) {
        this.metercustomeracctnum = metercustomeracctnum;
    }

    public String getMeterrateclass() {
        return meterrateclass;
    }

    public void setMeterrateclass(String meterrateclass) {
        this.meterrateclass = meterrateclass;
    }

    public String getMetertype() {
        return metertype;
    }

    public void setMetertype(String metertype) {
        this.metertype = metertype;
    }

    public String getMeternumber() {
        return meternumber;
    }

    public void setMeternumber(String meternumber) {
        this.meternumber = meternumber;
    }

    public String getMeterrouteid() {
        return meterrouteid;
    }

    public void setMeterrouteid(String meterrouteid) {
        this.meterrouteid = meterrouteid;
    }

    public Short getMetercyclenumber() {
        return metercyclenumber;
    }

    public void setMetercyclenumber(Short metercyclenumber) {
        this.metercyclenumber = metercyclenumber;
    }

    public BigInteger getMeterinitialread() {
        return meterinitialread;
    }

    public void setMeterinitialread(BigInteger meterinitialread) {
        this.meterinitialread = meterinitialread;
    }

    public BigInteger getMeteroffsetread() {
        return meteroffsetread;
    }

    public void setMeteroffsetread(BigInteger meteroffsetread) {
        this.meteroffsetread = meteroffsetread;
    }

    public BigInteger getMeteroffset() {
        return meteroffset;
    }

    public void setMeteroffset(BigInteger meteroffset) {
        this.meteroffset = meteroffset;
    }

    public Short getMeteroffsetrecalc() {
        return meteroffsetrecalc;
    }

    public void setMeteroffsetrecalc(Short meteroffsetrecalc) {
        this.meteroffsetrecalc = meteroffsetrecalc;
    }

    public Short getMeterclass() {
        return meterclass;
    }

    public void setMeterclass(Short meterclass) {
        this.meterclass = meterclass;
    }

    public Short getMeterinitstate() {
        return meterinitstate;
    }

    public void setMeterinitstate(Short meterinitstate) {
        this.meterinitstate = meterinitstate;
    }

    public Short getMeterinitretry() {
        return meterinitretry;
    }

    public void setMeterinitretry(Short meterinitretry) {
        this.meterinitretry = meterinitretry;
    }

    public String getMeteruser1() {
        return meteruser1;
    }

    public void setMeteruser1(String meteruser1) {
        this.meteruser1 = meteruser1;
    }

    public String getMeteruser2() {
        return meteruser2;
    }

    public void setMeteruser2(String meteruser2) {
        this.meteruser2 = meteruser2;
    }

    public BigInteger getCt() {
        return ct;
    }

    public void setCt(BigInteger ct) {
        this.ct = ct;
    }

    public BigInteger getVt() {
        return vt;
    }

    public void setVt(BigInteger vt) {
        this.vt = vt;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (meteracctsPK != null ? meteracctsPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Meteraccts)) {
            return false;
        }
        Meteraccts other = (Meteraccts) object;
        if ((this.meteracctsPK == null && other.meteracctsPK != null) || (this.meteracctsPK != null && !this.meteracctsPK.equals(other.meteracctsPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "modelo.Meteraccts[ meteracctsPK=" + meteracctsPK + " ]";
    }
    
}
