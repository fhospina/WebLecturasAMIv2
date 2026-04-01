/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.modelo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author sqladmin
 */
@Entity
@Table(name = "MOVIMIENTO_MPIO")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "MovimientoMpio.findAll", query = "SELECT m FROM MovimientoMpio m")
    , @NamedQuery(name = "MovimientoMpio.findById", query = "SELECT m FROM MovimientoMpio m WHERE m.id = :id")
    , @NamedQuery(name = "MovimientoMpio.findByMovTipo", query = "SELECT m FROM MovimientoMpio m WHERE m.movTipo = :movTipo")
    , @NamedQuery(name = "MovimientoMpio.findByMovBanco", query = "SELECT m FROM MovimientoMpio m WHERE m.movBanco = :movBanco")
    , @NamedQuery(name = "MovimientoMpio.findByMovCaja", query = "SELECT m FROM MovimientoMpio m WHERE m.movCaja = :movCaja")
    , @NamedQuery(name = "MovimientoMpio.findByMovRef", query = "SELECT m FROM MovimientoMpio m WHERE m.movRef = :movRef")
    , @NamedQuery(name = "MovimientoMpio.findByMovValor", query = "SELECT m FROM MovimientoMpio m WHERE m.movValor = :movValor")
    , @NamedQuery(name = "MovimientoMpio.findByMovRespuesta", query = "SELECT m FROM MovimientoMpio m WHERE m.movRespuesta = :movRespuesta")
    , @NamedQuery(name = "MovimientoMpio.findByMovEnviado", query = "SELECT m FROM MovimientoMpio m WHERE m.movEnviado = :movEnviado")
    , @NamedQuery(name = "MovimientoMpio.findByMovAprobacion", query = "SELECT m FROM MovimientoMpio m WHERE m.movAprobacion = :movAprobacion")})
public class MovimientoMpio implements Serializable {

    private static final long serialVersionUID = 1L;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "ID")
    private BigDecimal id;
    @Column(name = "MOV_TIPO")
    private BigInteger movTipo;
    @Column(name = "MOV_BANCO")
    private BigInteger movBanco;
    @Column(name = "MOV_CAJA")
    private BigInteger movCaja;
    @Column(name = "MOV_REF")
    private BigInteger movRef;
    @Column(name = "MOV_VALOR")
    private BigInteger movValor;
    @Size(max = 100)
    @Column(name = "MOV_RESPUESTA")
    private String movRespuesta;
    @Column(name = "MOV_ENVIADO")
    @Temporal(TemporalType.TIMESTAMP)
    private Date movEnviado;
    @Column(name = "MOV_APROBACION")
    private BigInteger movAprobacion;

    public MovimientoMpio() {
    }

    public MovimientoMpio(BigDecimal id) {
        this.id = id;
    }

    public BigDecimal getId() {
        return id;
    }

    public void setId(BigDecimal id) {
        this.id = id;
    }

    public BigInteger getMovTipo() {
        return movTipo;
    }

    public void setMovTipo(BigInteger movTipo) {
        this.movTipo = movTipo;
    }

    public BigInteger getMovBanco() {
        return movBanco;
    }

    public void setMovBanco(BigInteger movBanco) {
        this.movBanco = movBanco;
    }

    public BigInteger getMovCaja() {
        return movCaja;
    }

    public void setMovCaja(BigInteger movCaja) {
        this.movCaja = movCaja;
    }

    public BigInteger getMovRef() {
        return movRef;
    }

    public void setMovRef(BigInteger movRef) {
        this.movRef = movRef;
    }

    public BigInteger getMovValor() {
        return movValor;
    }

    public void setMovValor(BigInteger movValor) {
        this.movValor = movValor;
    }

    public String getMovRespuesta() {
        return movRespuesta;
    }

    public void setMovRespuesta(String movRespuesta) {
        this.movRespuesta = movRespuesta;
    }

    public Date getMovEnviado() {
        return movEnviado;
    }

    public void setMovEnviado(Date movEnviado) {
        this.movEnviado = movEnviado;
    }

    public BigInteger getMovAprobacion() {
        return movAprobacion;
    }

    public void setMovAprobacion(BigInteger movAprobacion) {
        this.movAprobacion = movAprobacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof MovimientoMpio)) {
            return false;
        }
        MovimientoMpio other = (MovimientoMpio) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "co.com.emcali.modelo.MovimientoMpio[ id=" + id + " ]";
    }
    
}
