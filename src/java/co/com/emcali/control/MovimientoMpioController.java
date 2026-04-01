package co.com.emcali.control;

import co.com.emcali.control.util.JsfUtil;
import co.com.emcali.modelo.MovimientoMpio;
import dto.Resultado;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.inject.Named;
import javax.enterprise.context.SessionScoped;
import co.com.emcali.juice.ContratoJuice;
import co.com.emcali.juice.Movimientos;
import co.com.emcali.juice.NetClientGet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.file.UploadedFile;

@Named("movimientoMpioController")
@SessionScoped
public class MovimientoMpioController implements Serializable {

    @EJB
    private co.com.emcali.control.MovimientoMpioFacade ejbNSCOFacade;
    @EJB
    private co.com.emcali.control.WlLlrAdminserverFacade ejbPAMIFacade;
    @EJB
    private co.com.emcali.control.MeteracctsFacade ejbACLARAFacade;
    private List<MovimientoMpio> items = null;
    private MovimientoMpio selected;
    private UploadedFile file;
    private String mensajeCarga;
    private List<Resultado> resultados = new ArrayList<>();
    private int noExiste = 0;
    private int noLectura = 0;
    private int yaProcesado = 0;
    private int procesado = 0;
    private int noIntegracion = 0;
    private int exitosa = 0;
    private String prmUser = "";
    private String prmPass = "";
    private int anno;
    private int mes;
    private int ciclo;
    private int contratoBusqueda;
    private boolean termino = false;
    private boolean terminoCiclo = false;
    private List lecturasPendientes = new ArrayList<>();
    private int cantidadPendiente = 0;

    public MovimientoMpioController() {
    }

    public MovimientoMpio getSelected() {
        return selected;
    }

    public void setSelected(MovimientoMpio selected) {
        this.selected = selected;
    }

    protected void setEmbeddableKeys() {
    }

    protected void initializeEmbeddableKey() {
    }

    public String getPrmUser() {
        return prmUser;
    }

    public void setPrmUser(String prmUser) {
        this.prmUser = prmUser;
    }

    public String getPrmPass() {
        return prmPass;
    }

    public int getAnno() {
        return anno;
    }

    public void setAnno(int anno) {
        this.anno = anno;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    public int getContratoBusqueda() {
        return contratoBusqueda;
    }

    public void setContratoBusqueda(int contratoBusqueda) {
        this.contratoBusqueda = contratoBusqueda;
    }


    public void setPrmPass(String prmPass) {
        this.prmPass = prmPass;
    }

    public boolean isTermino() {
        return termino;
    }

    public void setTermino(boolean termino) {
        this.termino = termino;
    }

    public boolean isTerminoCiclo() {
        return terminoCiclo;
    }

    public void setTerminoCiclo(boolean terminoCiclo) {
        this.terminoCiclo = terminoCiclo;
    }

    public List getLecturasPendientes() {
        return lecturasPendientes;
    }

    public void setLecturasPendientes(List lecturasPendientes) {
        this.lecturasPendientes = lecturasPendientes;
    }

    public int getCantidadPendiente() {
        return cantidadPendiente;
    }

    public void setCantidadPendiente(int cantidadPendiente) {
        this.cantidadPendiente = cantidadPendiente;
    }

    public List<Resultado> getResultados() {
        return resultados;
    }

    public void setResultados(List<Resultado> resultados) {
        this.resultados = resultados;
    }

    public int getNoExiste() {
        return noExiste;
    }

    public void setNoExiste(int noExiste) {
        this.noExiste = noExiste;
    }

    public int getNoLectura() {
        return noLectura;
    }

    public void setNoLectura(int noLectura) {
        this.noLectura = noLectura;
    }

    public int getYaProcesado() {
        return yaProcesado;
    }

    public void setYaProcesado(int yaProcesado) {
        this.yaProcesado = yaProcesado;
    }

    public int getProcesado() {
        return procesado;
    }

    public void setProcesado(int procesado) {
        this.procesado = procesado;
    }

    public int getNoIntegracion() {
        return noIntegracion;
    }

    public void setNoIntegracion(int noIntegracion) {
        this.noIntegracion = noIntegracion;
    }

    public int getExitosa() {
        return exitosa;
    }

    public void setExitosa(int exitosa) {
        this.exitosa = exitosa;
    }

    public UploadedFile getFile() {
        return file;
    }

    public void setFile(UploadedFile file) {
        this.file = file;
    }

    public String getMensajeCarga() {
        return mensajeCarga;
    }

    public void setMensajeCarga(String mensajeCarga) {
        this.mensajeCarga = mensajeCarga;
    }

    private MovimientoMpioFacade getNSCOFacade() {
        return ejbNSCOFacade;
    }

    public MovimientoMpio prepareCreate() {
        selected = new MovimientoMpio();
        initializeEmbeddableKey();
        return selected;
    }

    public void buscarLecturasCiclo() {
        terminoCiclo = false;
        lecturasPendientes = ejbNSCOFacade.buscarLecturasCiclo(anno, mes, ciclo);
        cantidadPendiente = lecturasPendientes.size();
    }

    public void buscarLecturasContrato() {
        terminoCiclo = false;
        lecturasPendientes = ejbNSCOFacade.buscarLecturasContrato(anno, mes, contratoBusqueda);
        cantidadPendiente = lecturasPendientes.size();
    }

    public void cargarLecturas(FileUploadEvent event) {
        System.out.println("co.com.emcali.control.MovimientoMpioController.cargarLecturas()");
        termino = false;
        file = event.getFile();
        exitosa = 0;
        procesado = 0;
        yaProcesado = 0;
        noExiste = 0;
        noIntegracion = 0;
        noLectura = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            if (file != null) {
                XSSFWorkbook workbook = new XSSFWorkbook(file.getInputStream());
                //HSSFWorkbook wb = new HSSFWorkbook(file.getInputstream());
                SimpleDateFormat sdfLectR = new SimpleDateFormat("YYYY/MM/dd");
                SimpleDateFormat sdfLectOr = new SimpleDateFormat("dd-MM-yyyy");

                //Create Workbook instance holding reference to .xlsx file
                //Get first/desired sheet from the workbook
                XSSFSheet sheet = workbook.getSheetAt(0);
                XSSFRow filaDatos = null;
                int i = 1;
                double sig = 0;
                try {
                    sig = sheet.getRow(i).getCell(0).getNumericCellValue();
                } catch (Exception f) {
                    sig = 0;
                }
                resultados.clear();
                while (sheet.getRow(i) != null && sig > 0) {
                    if (i == 40) {
                        int k = 0;
                    }
                    //for (int i = 4; i < ppto.getPptoPuntoList().size()*2; i+=2) {
                    filaDatos = sheet.getRow(i);
                    XSSFCell cellTipo = filaDatos.getCell(1);
                    double tipo = cellTipo.getNumericCellValue();
                    XSSFCell cellProducto = filaDatos.getCell(3);
                    double producto = cellProducto.getNumericCellValue();
                    XSSFCell cellContrato = filaDatos.getCell(4);
                    double contrato = cellContrato.getNumericCellValue();
                    //XSSFCell cellFechaLectura = filaDatos.getCell(6);
                    //Date fechaLectura = cellFechaLectura.getDateCellValue();
                    XSSFCell cellDocu = filaDatos.getCell(11);
                    double docu = cellDocu.getNumericCellValue();
                    Object[] orden = ejbNSCOFacade.buscarOrdenNSCO(String.valueOf((long) docu));
                    Resultado result = new Resultado();
                    result.setContrato(String.valueOf((long) contrato));
                    result.setProducto(String.valueOf((long) producto));
                    result.setExternalId(String.valueOf((long) docu));
                    if (orden != null) {
                        String[] dataOrden = orden[4].toString().split("\n");
                        String[] fechaOrden = dataOrden[8].split("=");
                        String[] readingOrden = dataOrden[6].split("=");
                        String[] medidor = dataOrden[2].split("=")[1].split("_");
                        String clase = medidor[0];
                        String serial = medidor[1];
                        result.setMedidor(dataOrden[2].split("=")[1]);
                        result.setClase(clase);
                        result.setSerial(serial);
                        String fechaLecturaOrden = fechaOrden[1].substring(0, 10);
                        String smInterfaceId = orden[0].toString();
                        String statusId = orden[2].toString();
                        String answerId = "";
                        if (orden[5] != null) {
                            answerId = orden[5].toString();
                        }
                        String readingId = readingOrden[1];
                        Date fechaLectOrden = sdfLectOr.parse(fechaLecturaOrden);
                        Object contAclara = ejbACLARAFacade.buscarACLARA(result.getSerial());
                        if (contAclara == null) {
                            Object prodAMI = ejbPAMIFacade.buscarPAMI(result.getMedidor(), result.getSerial());
                            if (prodAMI != null) {
                                result = ejbPAMIFacade.buscarLecturaPAMI(result, sdfLectR.format(fechaLectOrden), (int) tipo);
                                result.setHs("EMCALI");
                            } else {
                                result.setEstado(1);
                            }
                        } else {
                            result = ejbACLARAFacade.buscarLecturaACLARA(result, sdfLectR.format(fechaLectOrden), (int) tipo);
                            result.setHs("ACLARA");
                        }
                        StringBuilder mensaje = new StringBuilder();
                        String causal = "0";
                        switch (result.getEstado()) {
                            case 0:
                                mensaje.append("MNEMONICO=");
                                mensaje.append("REG_LECTURA");
                                mensaje.append(" ");
                                //mensaje.append(LectorCampoDATA.getSeparador());
                                mensaje.append("READING_ID=");
                                mensaje.append(readingId);
                                mensaje.append(" ");
                                //mensaje.append(LectorCampoDATA.getSeparador());
                                mensaje.append("READING_TAKEN=");
                                mensaje.append(result.getLecturaMedidor());
                                mensaje.append(" ");
                                //mensaje.append(LectorCampoDATA.getSeparador());
                                mensaje.append("READING_DATE=");
                                SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                                mensaje.append(format.format(result.getFechaLectura().getTime()));
                                causal = "1";
                                exitosa++;
                                break;
                            case 1:
                                mensaje.append("contrato o producto No existe en HS");
                                causal = "0";
                                result.setMensajeUpdate(mensaje.toString());
                                noExiste++;
                                break;
                            default:
                                mensaje.append("No se encontro lectura en ");
                                mensaje.append(result.getHs());
                                causal = "0";
                                result.setMensajeUpdate(mensaje.toString());
                                noLectura++;
                                break;
                        }
                        result.setSmInterfaceId(smInterfaceId);
                        result.setExternalId(readingId);
                        if ((statusId.equals("18")) || (statusId.equals("31")) || (statusId.equals("20") && answerId.equals("0"))) {
                            int r = ejbNSCOFacade.actualizarEstadoOrdenNSCO(new Long(smInterfaceId));
                        }
                        result = ejbNSCOFacade.actualizarLecturaOrdenNSCO(result, causal, mensaje.toString());

                        if (result.getEstadoUpdate() == 0 && statusId.equals("19")) {
                            int r = ejbNSCOFacade.actualizarEstadoODSNSCO(new Long(smInterfaceId));
                        }

                        if (result.getEstadoUpdate() == 0) {
                            procesado++;
                        } else {
                            yaProcesado++;
                        }
                        resultados.add(result);
                        //System.out.print(i + " | " + smInterfaceId + " | " + result.getContrato() + " | " + result.getProducto() + " | " + fechaLecturaOrden + " | " + result.getHs() + " | " + result.getMensajeUpdate() + "\n");
                    } else {
                        result.setMensajeUpdate("No hay orden en integracion");
                        resultados.add(result);
                        noIntegracion++;
                        //System.out.print(i + " | " + "" + " | " + result.getContrato() + " | " + result.getProducto() + " | " + "" + " | " + result.getHs() + " | " + result.getMensajeUpdate() + "\n");
                    }
                    i++;
                }
            }
            file = null;
            termino = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void cargarLecturasCiclo() {
        System.out.println("co.com.emcali.control.MovimientoMpioController.cargarLecturas()");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        exitosa = 0;
        procesado = 0;
        yaProcesado = 0;
        noExiste = 0;
        noIntegracion = 0;
        noLectura = 0;
        terminoCiclo = false;
        try {
            //HSSFWorkbook wb = new HSSFWorkbook(file.getInputstream());
            SimpleDateFormat sdfLectR = new SimpleDateFormat("YYYY/MM/dd");
            SimpleDateFormat sdfLectOr = new SimpleDateFormat("dd-MM-yyyy");

            //Create Workbook instance holding reference to .xlsx file
            //Get first/desired sheet from the workbook
            resultados.clear();
            int i = 0;
            while (i < lecturasPendientes.size()) {
                //for (int i = 4; i < ppto.getPptoPuntoList().size()*2; i+=2) {
                Object[] filaDatos = (Object[])lecturasPendientes.get(i);
                double tipo = Double.parseDouble(filaDatos[9].toString());
                double producto = Double.parseDouble(filaDatos[1].toString());
                double contrato = Double.parseDouble(filaDatos[0].toString());
                //String medidor = filaDatos[10].toString();
                //XSSFCell cellFechaLectura = filaDatos.getCell(6);
                //Date fechaLectura = cellFechaLectura.getDateCellValue();
                double docu = Double.parseDouble(filaDatos[3].toString());
                Object[] orden = ejbNSCOFacade.buscarOrdenNSCO(String.valueOf((long) docu));
                
                
                Resultado result = new Resultado();
                result.setContrato(String.valueOf((long) contrato));
                result.setProducto(String.valueOf((long) producto));
                result.setExternalId(String.valueOf((long) docu));
                if (orden != null) {
                    Object[] periodo = ejbNSCOFacade.buscarFechaLecturaNSCO(String.valueOf((long) docu));
                    String[] dataOrden = orden[4].toString().split("\n");
                    String[] fechaOrden = dataOrden[8].split("=");
                    String[] readingOrden = dataOrden[6].split("=");
                    String[] medidor = dataOrden[2].split("=")[1].split("_");
                    String clase = medidor[0];
                    String serial = medidor[1];
                    result.setMedidor(dataOrden[2].split("=")[1]);
                    result.setClase(clase);
                    result.setSerial(serial);
                    //String fechaLecturaOrden = fechaOrden[1].substring(0, 10);
                    String[] fechasS = String.valueOf(periodo[5]).substring(0, 10).split("-");
                    String fechaLecturaOrden = fechasS[2] + "-" + fechasS[1] + "-" + fechasS[0];
                    String smInterfaceId = orden[0].toString();
                    String statusId = orden[2].toString();
                    String answerId = "";
                    if (orden[5] != null) {
                        answerId = orden[5].toString();
                    }
                    String readingId = readingOrden[1];
                    Date fechaLectOrden = sdfLectOr.parse(fechaLecturaOrden);
                    Object contAclara = ejbACLARAFacade.buscarACLARA(result.getSerial());
                    if (contAclara == null) {
                        Object prodAMI = ejbPAMIFacade.buscarPAMI(result.getMedidor(),result.getSerial());
                        if (prodAMI != null) {
                            result = ejbPAMIFacade.buscarLecturaPAMI(result, sdfLectR.format(fechaLectOrden), (int) tipo);
                            result.setHs("EMCALI");
                        } else {
                            result.setEstado(1);
                        }
                    } else {
                        result = ejbACLARAFacade.buscarLecturaACLARA(result, sdfLectR.format(fechaLectOrden), (int) tipo);
                        result.setHs("ACLARA");
                    }
                    StringBuilder mensaje = new StringBuilder();
                    String causal = "0";
                    switch (result.getEstado()) {
                        case 0:
                            mensaje.append("MNEMONICO=");
                            mensaje.append("REG_LECTURA");
                            mensaje.append(" ");
                            //mensaje.append(LectorCampoDATA.getSeparador());
                            mensaje.append("READING_ID=");
                            mensaje.append(readingId);
                            mensaje.append(" ");
                            //mensaje.append(LectorCampoDATA.getSeparador());
                            mensaje.append("READING_TAKEN=");
                            mensaje.append(result.getLecturaMedidor());
                            mensaje.append(" ");
                            //mensaje.append(LectorCampoDATA.getSeparador());
                            mensaje.append("READING_DATE=");
                            SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                            mensaje.append(format.format(result.getFechaLectura().getTime()));
                            causal = "1";
                            exitosa++;
                            break;
                        case 1:
                            mensaje.append("contrato o producto No existe en HS");
                            causal = "0";
                            result.setMensajeUpdate(mensaje.toString());
                            noExiste++;
                            break;
                        default:
                            mensaje.append("No se encontro lectura en ");
                            mensaje.append(result.getHs());
                            causal = "0";
                            result.setMensajeUpdate(mensaje.toString());
                            noLectura++;
                            break;
                    }
                    result.setSmInterfaceId(smInterfaceId);
                    result.setExternalId(readingId);
                    if ((statusId.equals("18")) || (statusId.equals("31")) || (statusId.equals("20") && answerId.equals("0"))) {
                        int r = ejbNSCOFacade.actualizarEstadoOrdenNSCO(new Long(smInterfaceId));
                    }
                    result = ejbNSCOFacade.actualizarLecturaOrdenNSCO(result, causal, mensaje.toString());
                    if (((statusId.equals("31")) || (statusId.equals("20") && answerId.equals("0"))) && result.getEstado()==0) {
                        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
                        String lectura = result.getLecturaMedidor().substring(0,result.getLecturaMedidor().length()-2) + "." + result.getLecturaMedidor().substring(result.getLecturaMedidor().length()-2,result.getLecturaMedidor().length());
                        double lectura1 = Double.parseDouble(lectura);
                        int r = ejbNSCOFacade.actualizarLecturaDirectaNSCO(readingId, lectura1, format.format(result.getFechaLectura().getTime()) );
                    }
                    if (result.getEstadoUpdate() == 0 && statusId.equals("19")) {
                        int r = ejbNSCOFacade.actualizarEstadoODSNSCO(new Long(smInterfaceId));
                    }

                    if (result.getEstadoUpdate() == 0) {
                        procesado++;
                    } else {
                        yaProcesado++;
                    }
                    resultados.add(result);
                    //System.out.print(i + " | " + smInterfaceId + " | " + result.getContrato() + " | " + result.getProducto() + " | " + fechaLecturaOrden + " | " + result.getHs() + " | " + result.getMensajeUpdate() + "\n");
                } else {
                    result.setMensajeUpdate("No hay orden en integracion");
                    resultados.add(result);
                    noIntegracion++;
                    //System.out.print(i + " | " + "" + " | " + result.getContrato() + " | " + result.getProducto() + " | " + "" + " | " + result.getHs() + " | " + result.getMensajeUpdate() + "\n");
                }
                i++;
            }
            terminoCiclo = true;
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void cargarLecturas2() {
        System.out.println("co.com.emcali.control.MovimientoMpioController.cargarLecturas()");
    }

    public String login() {
        String ruta = "index.xhtml?faces-redirect=true";
        System.out.println("co.com.emcali.control.MovimientoMpioController.login() ENTTRO");
        if (prmUser.equals("lecturas") && prmPass.equals("123")){
            ruta = "menu.xhtml?faces-redirect=true";
        }else{
            System.out.println("co.com.emcali.control.MovimientoMpioController.login() ERROR");
            JsfUtil.addErrorMessage("Usuario y/o password incorrectos");
        }
        System.out.println("co.com.emcali.control.MovimientoMpioController.login() ENTTRO");
        return ruta;
    }
    
    public void irProcesar(){
        terminoCiclo = false;
        termino = false;
    }

    public void salir(){
        terminoCiclo = false;
        termino = false;
        resultados.clear();
        mes = 0;
        anno = 0;
        contratoBusqueda = 0;
        lecturasPendientes.clear();
    }

    public String getSaldoPrepago(String contrato) {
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
