/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import co.com.emcali.juice.ContratoJuice;
import co.com.emcali.juice.Movimientos;
import co.com.emcali.juice.NetClientGet;
import co.com.emcali.modelo.MovimientoMpio;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 *
 * @author sqladmin
 */
@Stateless
@Path("prepago")
public class MovimientoMpioFacadeREST extends AbstractFacade<MovimientoMpio> {

    @PersistenceContext(unitName = "WebLecturasNSCOPU")
    private EntityManager em;

    public MovimientoMpioFacadeREST() {
        super(MovimientoMpio.class);
    }

    @POST
    @Override
    @Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public void create(MovimientoMpio entity) {
        super.create(entity);
    }

    @PUT
    @Path("{id}")
    @Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public void edit(@PathParam("id") BigDecimal id, MovimientoMpio entity) {
        super.edit(entity);
    }

    @DELETE
    @Path("{id}")
    public void remove(@PathParam("id") BigDecimal id) {
        super.remove(super.find(id));
    }

    @GET
    @Path("{id}")
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public MovimientoMpio find(@PathParam("id") BigDecimal id) {
        return super.find(id);
    }

    @GET
    @Override
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public List<MovimientoMpio> findAll() {
        return super.findAll();
    }

    @GET
    @Path("{from}/{to}")
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public List<MovimientoMpio> findRange(@PathParam("from") Integer from, @PathParam("to") Integer to) {
        return super.findRange(new int[]{from, to});
    }

    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public String countREST() {
        return String.valueOf(super.count());
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
    
    @GET
    @Path("consultarContrato/{contrato}")
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public String consultarContrato(@PathParam("contrato") String contrato) {
                String respuesta = "";
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
            //FileInputStream file = new FileInputStream(new File("G:\\AMI Generados 19.xlsx"));
            System.out.println(new Date());
            ContratoJuice contratoJuice = NetClientGet.movimientosJuice(contrato);
            if (contratoJuice != null && contratoJuice.getCuentaJuice() != null) {
                List<Movimientos> movimientoJuice = contratoJuice.getMovimientos();
                if (movimientoJuice != null){
                    int dias = movimientoJuice.size()+1;
                    double acum = 0;
                    for (Movimientos movimiento : movimientoJuice) {
                        acum = acum + movimiento.getConsumo();
                    }
                    System.out.println(acum + " - " + movimientoJuice);
                    double promedio = acum / movimientoJuice.size();
                    //suscriptor.setFecha_saldo(suscriptor.getMovimientos().get(dias-2).getFecha_lectura());
                    //suscriptor.setSaldo(suscriptor.getMovimientos().get(dias-2).getLectura_dia());
                    //if (suscriptor.getPlan().equals("6501")){
                    //    respuesta =  "0;" + suscriptor.getFecha_saldo().substring(0,10).replace("/", ";") + ";" + suscriptor.getSaldo() + ";" + promedio + ";" +suscriptor.getEstado();
                   // }else{
                   //     respuesta =  "1;" + suscriptor.getFecha_saldo().substring(0,10).replace("/", ";").replace("-", ";") + ";" + suscriptor.getSaldo() + ";" +suscriptor.getEstado();
                   // }
                }else{
                    respuesta =  "3;No hay movimientos para este contrato";
                }
            }else{
                respuesta =  "3;Usted no cuenta con el producto de Energía AMI";
                //JsfUtil.addErrorMessage("Usted no cuenta con el producto de Energía AMI.");
                //return null;
            }
            System.out.println("Paso curl"); 
        } catch (Exception e) {
            e.printStackTrace();
        }
        return respuesta;

    }

}
