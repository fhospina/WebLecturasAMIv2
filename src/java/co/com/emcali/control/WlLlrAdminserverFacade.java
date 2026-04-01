/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.control;

import co.com.emcali.modelo.WlLlrAdminserver;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author sqladmin
 */
@Stateless
public class WlLlrAdminserverFacade extends AbstractFacade<WlLlrAdminserver> {

    @PersistenceContext(unitName = "WebLecturasPAMIPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public WlLlrAdminserverFacade() {
        super(WlLlrAdminserver.class);
    }
    
}
