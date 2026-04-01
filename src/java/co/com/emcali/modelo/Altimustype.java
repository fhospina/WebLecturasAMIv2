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
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sqladmin
 */
@Entity
@Table(name = "ALTIMUSTYPE")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Altimustype.findAll", query = "SELECT a FROM Altimustype a")
    , @NamedQuery(name = "Altimustype.findByAltimustypeid", query = "SELECT a FROM Altimustype a WHERE a.altimustypeid = :altimustypeid")
    , @NamedQuery(name = "Altimustype.findByAltimustypename", query = "SELECT a FROM Altimustype a WHERE a.altimustypename = :altimustypename")
    , @NamedQuery(name = "Altimustype.findByAltimustypepswdtext", query = "SELECT a FROM Altimustype a WHERE a.altimustypepswdtext = :altimustypepswdtext")
    , @NamedQuery(name = "Altimustype.findByAltimustypeencrypt", query = "SELECT a FROM Altimustype a WHERE a.altimustypeencrypt = :altimustypeencrypt")
    , @NamedQuery(name = "Altimustype.findByAltimustypelongname", query = "SELECT a FROM Altimustype a WHERE a.altimustypelongname = :altimustypelongname")})
public class Altimustype implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ALTIMUSTYPEID")
    private Short altimustypeid;
    @Size(max = 18)
    @Column(name = "ALTIMUSTYPENAME")
    private String altimustypename;
    @Size(max = 3)
    @Column(name = "ALTIMUSTYPEPSWDTEXT")
    private String altimustypepswdtext;
    @Lob
    @Column(name = "ALTIMUSTYPEPSWDHEX")
    private byte[] altimustypepswdhex;
    @Column(name = "ALTIMUSTYPEENCRYPT")
    private Short altimustypeencrypt;
    @Size(max = 62)
    @Column(name = "ALTIMUSTYPELONGNAME")
    private String altimustypelongname;

    public Altimustype() {
    }

    public Altimustype(Short altimustypeid) {
        this.altimustypeid = altimustypeid;
    }

    public Short getAltimustypeid() {
        return altimustypeid;
    }

    public void setAltimustypeid(Short altimustypeid) {
        this.altimustypeid = altimustypeid;
    }

    public String getAltimustypename() {
        return altimustypename;
    }

    public void setAltimustypename(String altimustypename) {
        this.altimustypename = altimustypename;
    }

    public String getAltimustypepswdtext() {
        return altimustypepswdtext;
    }

    public void setAltimustypepswdtext(String altimustypepswdtext) {
        this.altimustypepswdtext = altimustypepswdtext;
    }

    public byte[] getAltimustypepswdhex() {
        return altimustypepswdhex;
    }

    public void setAltimustypepswdhex(byte[] altimustypepswdhex) {
        this.altimustypepswdhex = altimustypepswdhex;
    }

    public Short getAltimustypeencrypt() {
        return altimustypeencrypt;
    }

    public void setAltimustypeencrypt(Short altimustypeencrypt) {
        this.altimustypeencrypt = altimustypeencrypt;
    }

    public String getAltimustypelongname() {
        return altimustypelongname;
    }

    public void setAltimustypelongname(String altimustypelongname) {
        this.altimustypelongname = altimustypelongname;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (altimustypeid != null ? altimustypeid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Altimustype)) {
            return false;
        }
        Altimustype other = (Altimustype) object;
        if ((this.altimustypeid == null && other.altimustypeid != null) || (this.altimustypeid != null && !this.altimustypeid.equals(other.altimustypeid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.emcali.control.Altimustype[ altimustypeid=" + altimustypeid + " ]";
    }
    
}
