/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.control;

import co.com.emcali.modelo.Meteraccts;
import dto.Resultado;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureQuery;

/**
 *
 * @author sqladmin
 */
public abstract class AbstractFacade<T> {

    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    protected abstract EntityManager getEntityManager();

    public void create(T entity) {
        getEntityManager().persist(entity);
    }

    public void edit(T entity) {
        getEntityManager().merge(entity);
    }

    public void remove(T entity) {
        getEntityManager().remove(getEntityManager().merge(entity));
    }

    public T find(Object id) {
        return getEntityManager().find(entityClass, id);
    }

    public List<T> findAll() {
        javax.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        return getEntityManager().createQuery(cq).getResultList();
    }

    public List<T> findRange(int[] range) {
        javax.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        cq.select(cq.from(entityClass));
        javax.persistence.Query q = getEntityManager().createQuery(cq);
        q.setMaxResults(range[1] - range[0] + 1);
        q.setFirstResult(range[0]);
        return q.getResultList();
    }

    public int count() {
        javax.persistence.criteria.CriteriaQuery cq = getEntityManager().getCriteriaBuilder().createQuery();
        javax.persistence.criteria.Root<T> rt = cq.from(entityClass);
        cq.select(getEntityManager().getCriteriaBuilder().count(rt));
        javax.persistence.Query q = getEntityManager().createQuery(cq);
        return ((Long) q.getSingleResult()).intValue();
    }

    public Object buscarACLARA(String serial) {
        //List listUsers = null;
        Object cont = null;
        try {
            //getEntityManager().flush();
            //String queryName = "SELECT mac.metercustomeracctnum FROM meteraccts mac WHERE mac.metercustomeracctnum = ?";
            String queryName = "SELECT mac.metercustomeracctnum FROM meteraccts mac WHERE mac.meternumber = ?";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, serial);
            List detalles = query.getResultList();
            if (detalles.size() > 0) {
                cont = detalles.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cont;
    }

    public Object buscarPAMI(String medidor, String serial) {
        //List listUsers = null;
        Object cont = null;
        try {
            //getEntityManager().flush();
            String queryName = "SELECT SERIAL FROM AMI_EMCALI.AMY_MEDIDORES P WHERE (P.SERIAL = ? OR P.SERIAL = ?)";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, medidor);
            query.setParameter(2, serial);
            List<Meteraccts> detalles = query.getResultList();
            if (detalles.size() > 0) {
                cont = detalles.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return cont;
    }

    public Resultado buscarLecturaPAMI(Resultado resultado, String fechaFin, int tipoLectura) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        //Resultado resultado = null;
        try {
            if (tipoLectura == 3) {
                tipoLectura = 13;
            } else {
                tipoLectura = 15;
            }
            //getEntityManager().flush();
            String queryName = "SELECT NUMERO_PRODUCTO, SERIAL, DIRECCION, TO_CHAR(FECHA_LECTURA,'DD-MM-YYYY') FECHA_LECTURA, LECTURA FROM "
                    + "(SELECT * FROM AMI_EMCALI.AMY_LECTURAS L, AMI_EMCALI.AMY_MEDIDORES M, AMI_EMCALI.COMERCIAL_PRODUCTOS P "
                    + " WHERE M.ID_MEDIDORES = L.FK_AMY_MEDIDORES "
                    + " AND M.FK_COMERCIAL_PRODUCTOS = P.ID_PRODUCTOS "
                    + " AND (SERIAL = ? OR SERIAL = ?)"
                    + " AND L.FECHA_LECTURA >= TO_DATE(?,'YYYY-MM-DD') - 3"
                    + " AND L.FECHA_LECTURA <= TO_DATE(?,'YYYY-MM-DD') "
                    + " AND FK_CANALES = ? "
                    // + " AND M.FK_ESTADO_MEDIDORES <> '4' "
                    + " ORDER BY L.FECHA_LECTURA DESC)  WHERE ROWNUM = 1";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, resultado.getMedidor());
            query.setParameter(2, resultado.getSerial());
            query.setParameter(3, fechaFin);
            query.setParameter(4, fechaFin);
            query.setParameter(5, tipoLectura);
            List resul = query.getResultList();
            //resultado = new Resultado();
            if (resul.size() > 0) {
                Object[] obj = (Object[]) resul.get(0);
                resultado.setLecturaMedidor(String.format("%.2f", Double.parseDouble(obj[4].toString())).replace(",", "").replace(".", ""));
                Calendar calR = Calendar.getInstance();
                Date fechaR = sdfLect.parse(obj[3].toString());
                calR.setTime(fechaR); // Configuramos la fecha que se recibe
                resultado.setFechaLectura(calR);
            } else {
                resultado.setEstado(2);
                resultado.setLecturaMedidor("-1");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

    public Resultado buscarLecturaACLARA(Resultado resultado, String fechaFin, int tipoLectura) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        //Resultado resultado = null;
        String tipoLecturaEq = "";
        try {
            if (tipoLectura == 3) {
                tipoLecturaEq = "111,113";
            } else {
                tipoLecturaEq = "112,126";
            }
            //getEntityManager().flush();
            String queryName = "select * from "
                    + "("
                    + "SELECT  MAC.METERCUSTOMERACCTNUM CONTRATO "
                    + ", MAC.METERNUMBER MEDIDOR "
                    + ", mac.serialnumber serial "
                    + ", TRUNC(MAS.METERMITDATA1/CONV.METERCONVDIVISOR) LECTURA "
                    + ", TO_CHAR(MAS.METERMITCURRDATETIME ,'DD-MM-YYYY') FECHA_LECTURA "
                    + "FROM METERACCTS MAC "
                    + ", METERACCTSMIT MAS "
                    + ", METERCONV CONV "
                    + "WHERE MAC.SERIALNUMBER = MAS.SERIALNUMBER "
                    + "AND MAC.SERIALPORT = MAS.SERIALPORT "
                    + "AND MAC.METERTYPE = CONV.METERTYPE "
                    // + "and mac.metercustomeracctnum = ? "
                    + "and mac.METERNUMBER = ? "
                    + "AND TRUNC(MAS.METERMITCURRDATETIME) BETWEEN TO_DATE(?,'YYYY-MM-DD') - 2  AND TO_DATE(?,'YYYY-MM-DD') "
                    + "AND MAS.METERMITDATA1ID in (" + tipoLecturaEq + ")\n"
                    + "AND MAS.METERMITQUALITYCODE = 3 "
                    + "ORDER BY  METERMITCURRDATETIME DESC "
                    + ") a "
                    + "where rownum >= 1";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, resultado.getSerial());
            query.setParameter(2, fechaFin);
            query.setParameter(3, fechaFin);
            //query.setParameter(4, tipoLectura);
            List resul = query.getResultList();
            //resultado = new Resultado();
            if (resul.size() > 0) {
                Object[] obj = (Object[]) resul.get(0);
                resultado.setLecturaMedidor(String.format("%.2f", Double.parseDouble(obj[3].toString())).replace(",", "").replace(".", ""));
                Calendar calR = Calendar.getInstance();
                Date fechaR = sdfLect.parse(obj[4].toString());
                calR.setTime(fechaR); // Configuramos la fecha que se recibe
                resultado.setFechaLectura(calR);
                resultado.setEstado(0);

            } else {
                queryName = "select * from "
                        + "("
                        + "SELECT  MAC.METERCUSTOMERACCTNUM CONTRATO "
                        + ", MAC.METERNUMBER MEDIDOR "
                        + ", mac.serialnumber serial "
                        + ", TRUNC(MAS.METERMITDATA2/CONV.METERCONVDIVISOR) LECTURA "
                        + ", TO_CHAR(MAS.METERMITCURRDATETIME ,'DD-MM-YYYY') FECHA_LECTURA "
                        + "FROM METERACCTS MAC "
                        + ", METERACCTSMIT MAS "
                        + ", METERCONV CONV "
                        + "WHERE MAC.SERIALNUMBER = MAS.SERIALNUMBER "
                        + "AND MAC.SERIALPORT = MAS.SERIALPORT "
                        + "AND MAC.METERTYPE = CONV.METERTYPE "
                        // + "and mac.metercustomeracctnum = ? "
                        + "and mac.METERNUMBER = ? "
                        + "AND TRUNC(MAS.METERMITCURRDATETIME) BETWEEN TO_DATE(?,'YYYY-MM-DD') - 2  AND TO_DATE(?,'YYYY-MM-DD') "
                        + "AND MAS.METERMITDATA2ID in (" + tipoLecturaEq + ")\n"
                        + "AND MAS.METERMITQUALITYCODE = 3 "
                        + "ORDER BY  METERMITCURRDATETIME DESC "
                        + ") a "
                        + "where rownum >= 1";
                query = getEntityManager().createNativeQuery(queryName);
                query.setParameter(1, resultado.getSerial());
                query.setParameter(2, fechaFin);
                query.setParameter(3, fechaFin);
                //query.setParameter(4, tipoLectura);
                resul = query.getResultList();
                //resultado = new Resultado();
                if (resul.size() > 0) {
                    Object[] obj = (Object[]) resul.get(0);
                    resultado.setLecturaMedidor(String.format("%.2f", Double.parseDouble(obj[3].toString())).replace(",", "").replace(".", ""));
                    Calendar calR = Calendar.getInstance();
                    Date fechaR = sdfLect.parse(obj[4].toString());
                    calR.setTime(fechaR); // Configuramos la fecha que se recibe
                    resultado.setFechaLectura(calR);
                    resultado.setEstado(0);

                } else {
                    resultado.setLecturaMedidor("-1");
                    resultado.setEstado(2);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

    public Object[] buscarOrdenNSCO(String docu) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        Object[] resultado = null;
        try {
            //getEntityManager().flush();
            String queryName = "SELECT * FROM SMART.SM_INTERFACE\n"
                    + "WHERE SWITCH_ID = 'AMILECT'\n"
                    + "AND EXTERNAL_ID = ?";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, docu);
            List resul = query.getResultList();
            if (resul.size() > 0) {
                resultado = (Object[]) resul.get(0);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

    public Object[] buscarFechaLecturaNSCO(String docu) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        Object[] resultado = null;
        try {
            //getEntityManager().flush();
            String queryName = "select p.* from smart.lectelme, smart.perifact p\n"
                    + "where leempefa = pefacodi\n"
                    + "and  leemcons = ?";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, docu);
            List resul = query.getResultList();
            if (resul.size() > 0) {
                resultado = (Object[]) resul.get(0);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

    public Resultado actualizarLecturaOrdenNSCO(Resultado resultado, String causal, String answer) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        //int result = 0;
        try {
            String q = "SMART.OS_UptReadingSerMed";
            //getEntityManager().getTransaction().begin();
            StoredProcedureQuery query = getEntityManager().createStoredProcedureQuery(q);

            Object p4 = new Object();
            Object p5 = new Object();
            query.registerStoredProcedureParameter(1, Number.class, ParameterMode.IN);
            query.registerStoredProcedureParameter(2, String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter(3, String.class, ParameterMode.IN);
            query.registerStoredProcedureParameter(4, Number.class, ParameterMode.OUT);
            query.registerStoredProcedureParameter(5, String.class, ParameterMode.OUT);
            query.setParameter(1, new Long(resultado.getSmInterfaceId()));
            query.setParameter(2, causal);
            query.setParameter(3, answer);
            query.setParameter(4, p4);
            query.setParameter(5, p5);

            boolean execute = query.execute();
            //System.out.println("UPDREADING 3 " + query.getOutputParameterValue(4));
            if (!query.getOutputParameterValue(4).toString().equals("0")) {
                resultado.setEstadoUpdate(1);
                //SystgetEntityManager().out.println("UPDREADING 4 " + query.getOutputParameterValue(4) + " : " +  query.getOutputParameterValue(5)); 
                if (query.getOutputParameterValue(5) != null) {
                    resultado.setMensajeUpdate(query.getOutputParameterValue(5).toString());
                    //SystgetEntityManager().out.println("UPDREADING 31 " + query.getOutputParameterValue(5).toString());
                    //result.setSbMensajeError(query.getOutputParameterValue(5).toString());
                }
            }

        } catch (Exception e) {
            resultado.setMensajeUpdate(e.getMessage());
            e.printStackTrace();
        } finally {
            //getEntityManager().getTransaction().commit();
        }
        return resultado;
    }

    public int actualizarLecturaDirectaNSCO(String externalId, double lecturas, String fecha) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        int j = 0;
        try {
            String queryName = "UPDATE smart.lectelme SET leemleto = ?, leemfele = to_date(?,'DD/MM/YYYY') WHERE leemcons = ?";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, lecturas);
            query.setParameter(2, fecha);
            query.setParameter(3, Long.parseLong(externalId));
            //getEntityManager().getTransaction().begin();
            j = query.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //getEntityManager().getTransaction().commit();
        }
        return j;
    }

    public int actualizarEstadoOrdenNSCO(long smInterfaceId) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        int j = 0;
        try {
            String queryName = "UPDATE smart.sm_interface SET STATUS_ID = 19 WHERE SM_INTERFACE_ID = ?";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, smInterfaceId);
            //query.setParameter(2, pass);
            //getEntityManager().getTransaction().begin();
            j = query.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //getEntityManager().getTransaction().commit();
        }
        return j;
    }

    public int actualizarEstadoODSNSCO(long smInterfaceId) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        int j = 0;
        try {
            String queryName = "UPDATE SMART.EMC_AMINT_ODS SET estado_ods = 'T' WHERE ODS_ID = ?";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, smInterfaceId);
            //query.setParameter(2, pass);
            j = query.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // getEntityManager().getTransaction().commit();
        }
        return j;
    }

    public List buscarLecturasCiclo(int anno, int mes, int ciclo) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        List resultado = null;
        try {
            //getEntityManager().flush();
            String queryName = "select sesususc, sesunuse, pefacicl, external_id, pefames, pefaano, status_id, answer_id, sm_interface_id, leemtcon\n"
                    + "from smart.lectelme l, smart.perifact p, smart.servsusc s, smart.sm_interface i\n"
                    + "where leempefa = pefacodi\n"
                    + "and leemsesu = sesunuse\n"
                    + "and pefaano = ?\n"
                    + "and pefames = ?\n"
                    + "and sesufere >= sysdate\n"
                    + "and leemcons = external_id\n"
                    + "and switch_id = 'AMILECT'\n"
                    + "and pefacicl = ?\n"
                    + "and leemleto is null";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, anno);
            query.setParameter(2, mes);
            query.setParameter(3, ciclo);
            resultado = query.getResultList();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

    public List buscarLecturasContrato(int anno, int mes, int producto) {
        //List listUsers = null;
        SimpleDateFormat sdfLect = new SimpleDateFormat("dd-MM-yyyy");
        List resultado = null;
        try {
            //getEntityManager().flush();
            String queryName = "select sesususc, sesunuse, pefacicl, external_id, pefames, pefaano, status_id, answer_id, sm_interface_id, leemtcon\n"
                    + "from smart.lectelme l, smart.perifact p, smart.servsusc s, smart.sm_interface i\n"
                    + "where leempefa = pefacodi\n"
                    + "and leemsesu = sesunuse\n"
                    + "and pefaano = ?\n"
                    + "and pefames = ?\n"
                    + "and sesufere >= sysdate\n"
                    + "and leemcons = external_id\n"
                    + "and switch_id = 'AMILECT'\n"
                    + "and sesunuse = ?\n"
                    + "and leemleto is null";
            javax.persistence.Query query = getEntityManager().createNativeQuery(queryName);
            query.setParameter(1, anno);
            query.setParameter(2, mes);
            query.setParameter(3, producto);
            resultado = query.getResultList();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return resultado;
    }

}
