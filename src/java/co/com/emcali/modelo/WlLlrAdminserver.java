/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.modelo;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sqladmin
 */
@Entity
@Table(name = "WL_LLR_ADMINSERVER")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "WlLlrAdminserver.findAll", query = "SELECT w FROM WlLlrAdminserver w")
    , @NamedQuery(name = "WlLlrAdminserver.findByXidstr", query = "SELECT w FROM WlLlrAdminserver w WHERE w.xidstr = :xidstr")
    , @NamedQuery(name = "WlLlrAdminserver.findByPoolnamestr", query = "SELECT w FROM WlLlrAdminserver w WHERE w.poolnamestr = :poolnamestr")
    , @NamedQuery(name = "WlLlrAdminserver.findByRecordstr", query = "SELECT w FROM WlLlrAdminserver w WHERE w.recordstr = :recordstr")})
public class WlLlrAdminserver implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "XIDSTR")
    private String xidstr;
    @Column(name = "POOLNAMESTR")
    private String poolnamestr;
    @Column(name = "RECORDSTR")
    private String recordstr;

    public WlLlrAdminserver() {
    }

    public WlLlrAdminserver(String xidstr) {
        this.xidstr = xidstr;
    }

    public String getXidstr() {
        return xidstr;
    }

    public void setXidstr(String xidstr) {
        this.xidstr = xidstr;
    }

    public String getPoolnamestr() {
        return poolnamestr;
    }

    public void setPoolnamestr(String poolnamestr) {
        this.poolnamestr = poolnamestr;
    }

    public String getRecordstr() {
        return recordstr;
    }

    public void setRecordstr(String recordstr) {
        this.recordstr = recordstr;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (xidstr != null ? xidstr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof WlLlrAdminserver)) {
            return false;
        }
        WlLlrAdminserver other = (WlLlrAdminserver) object;
        if ((this.xidstr == null && other.xidstr != null) || (this.xidstr != null && !this.xidstr.equals(other.xidstr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "modelo.WlLlrAdminserver[ xidstr=" + xidstr + " ]";
    }
    
}
