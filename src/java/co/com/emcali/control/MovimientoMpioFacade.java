/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.control;

import co.com.emcali.modelo.MovimientoMpio;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author sqladmin
 */
@Stateless
public class MovimientoMpioFacade extends AbstractFacade<MovimientoMpio> {

    @PersistenceContext(unitName = "WebLecturasNSCOPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public MovimientoMpioFacade() {
        super(MovimientoMpio.class);
    }
    
}
