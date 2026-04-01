package co.com.emcali.juice;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.Authenticator;
import java.net.PasswordAuthentication;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSession;
import javax.security.cert.X509Certificate;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONArray;
import org.json.JSONObject;

/*https://login:password@172.18.30.174/juiceqa/vending.juice?mode=authtest&return=json
https://login:password@172.18.30.174/juiceqa/vending.juice?mode=balance&serialnumber=123456789&return=json
https://login:password@172.18.30.174/juiceqa/vending.juice?mode=estimate&serialnumber=123456789&amount=500&return=json
https://login:password@172.18.30.174/juiceqa/vending.juice?mode=vend&serialnumber=123456789&amount=500&return=json
https://login:password@172.18.30.174/juiceqa/vending.juice?mode=balance&serialnumber=123456789&return=json*/
public class NetClientGet {


    public static void main(String[] args) {
        //06271
        balance("15/01/2018", "31/12/2022");
        //venta();
        //consumo();
    }

    public static void venta() {
        HttpURLConnection connection = null;
        boolean exist = false;
        int transaccionJuice = -1;
        System.setProperty("javax.net.ssl.trustStore", "H:\\netbeans7\\Juice\\key");
        System.setProperty("javax.net.ssl.trustStorePassword", "asdfgh");
        final String login = "usrintjuice";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "UsuarioJuice");
        final String password = "Emc4l12017";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "ClaveJuice");
        //final String ambiente = "juiceprd.emcali.com.co/juiceprd/";//PropertiesLoader.loadProperty(
        final String ambiente = "juiceprd.emcali.com.co/juiceprd/";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME,
        String transaccion = "288318011";
        String producto = "13297873";
        String accountNumber = "";
        String accountJuice = "";
        String amount = "-577";

        try {
            String urlCheckTransaccion = "https://"
                    + login
                    + ":"
                    + password
                    + "@"
                    + ambiente
                    + "vending2.php?mode=vendcheck&uuid=" + transaccion
                    + "&return=json";
            // log.info("REC 8 " + urlVentaCuenta);
            URL serverAddress = new URL(urlCheckTransaccion);
            Authenticator.setDefault(new Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(login, password
                            .toCharArray());
                }
            });
            connection = (HttpURLConnection) serverAddress
                    .openConnection();
            connection.setRequestMethod("GET");
            connection.setDoOutput(true);
            connection.setReadTimeout(10000);
            connection.setRequestProperty("Accept", "application/json");
            if (connection.getResponseCode() != 200) {
                System.out.println(connection.getResponseCode());
            }
            connection.connect();
            BufferedReader rd = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()));
            String xml = "";
            String line;
            while ((line = rd.readLine()) != null) {
                xml = line + '\n';
            }
            xml = "{ \"data\" : [" + xml.replace(":", " : ");
            xml = xml + "]}";
            System.out.println("fecha: " + new Date());
            System.out.println("Consulta Check: " + urlCheckTransaccion);
            System.out.println("Resultado Check: " + xml);
            JSONObject obj = new JSONObject(xml);
            JSONArray dataCheck = obj.getJSONArray("data");
            final int n = dataCheck.length();
            for (int i = 0; i < n; ++i) {
                String estado = "";
                int codigoError = -1;
                String mensaje = "";
                final JSONObject data = dataCheck.getJSONObject(i);
                estado = data.getString("status");
                codigoError = data.getInt("error");
                //log.info("REC 12 " + codigoError);
                System.out.println(data.getString("status"));
                System.out.println(data.getInt("error"));
                if (codigoError > 0) {
                    mensaje = data.getString("message");
                    //ErrorObject error = new ErrorObject();
                    //error.setErrorString(codigoError + " : " + mensaje);
                    System.out.println(data.getString("message"));
                    //log.info("RECARGA JUICE | " + transaccion + " | "
                    //            + estado + " | " + codigoError + " | "
                    //           + mensaje);
                    //errores[0] = error;
                } else {
                    transaccionJuice = data.getInt("transaction");
                    if (transaccionJuice > 0) {
                        exist = true;
                        //  log.info("RECARGA JUICE DUPLICADA | " + transaccion + " | "
                        //               + transaccionJuice);
                    }
                }

            }
            if (!exist) {
                String urlBuscaContrato = "https://"
                        + login
                        + ":"
                        + password
                        + "@"
                        + ambiente
                        + "vending2.php?mode=search&searchfor="
                        + producto + "&return=json";
                serverAddress = new URL(urlBuscaContrato);
                Authenticator.setDefault(new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(login,
                                password.toCharArray());
                    }
                });
                connection = (HttpURLConnection) serverAddress.openConnection();
                connection.setRequestMethod("GET");
                connection.setDoOutput(true);
                connection.setReadTimeout(10000);
                connection.setRequestProperty("Accept", "application/json");
                if (connection.getResponseCode() != 200) {
                    System.out.println(connection.getResponseCode());
                }
                connection.connect();
                rd = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                xml = "";
                while ((line = rd.readLine()) != null) {
                    xml = line + '\n';
                }
                xml = "{ \"data\" : [" + xml.replace(":", " : ");
                xml = xml + "]}";
                System.out.println("fecha: " + new Date());
                System.out.println("Consulta Bsuqueda: " + urlBuscaContrato);
                System.out.println("Resultado Bsuqueda: " + xml);
                obj = new JSONObject(xml);
                JSONArray dataBusqueda = obj.getJSONArray("data");
                final int n1 = dataBusqueda.length();
                for (int i = 0; i < n1; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataBusqueda.getJSONObject(i);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    System.out.println(data.getString("status"));
                    System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        //ErrorObject error = new ErrorObject();
                        //error.setErrorString(codigoError + " : " + mensaje);
                        System.out.println(data.getString("message"));
                        //log.info("RECARGA JUICE | " + transaccion + " | "
                        //            + estado + " | " + codigoError + " | "
                        //           + mensaje);
                        //errores[0] = error;
                    } else {
                        JSONArray arrayAccount = data.getJSONArray("s");
                        final int m = arrayAccount.length();
                        for (int j = 0; j < m; ++j) {
                            final JSONObject Account = arrayAccount.getJSONObject(j);
                            accountJuice = Account.getString("account");
                            System.out.println(accountJuice);
                        }
                    }
                }

                if (!accountJuice.equals("")) {
                    String urlVentaCuenta = "https://"
                            + login
                            + ":"
                            + password
                            + "@"
                            + ambiente
                            + "vending2.php?mode=vend&submode=cc&"
                            + "uuid=" + transaccion
                            + "&account=" + accountJuice
                            + "&amount=" + amount
                            + "&return=json";
                    serverAddress = new URL(urlVentaCuenta);
                    System.out.println("venta: " + urlVentaCuenta);
                    Authenticator.setDefault(new Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(login,
                                    password.toCharArray());
                        }
                    });
                    connection = (HttpURLConnection) serverAddress
                            .openConnection();
                    connection.setRequestMethod("GET");
                    connection.setDoOutput(true);
                    connection.setReadTimeout(30000);
                    connection.setRequestProperty("Accept",
                            "application/json");
                    if (connection.getResponseCode() != 200) {
                        System.out
                                .println(connection.getResponseCode());
                    }
                    connection.connect();
                    rd = new BufferedReader(new InputStreamReader(
                            connection.getInputStream()));
                    xml = "";
                    while ((line = rd.readLine()) != null) {
                        xml = line + '\n';
                    }
                    xml = "{ \"data\" : [" + xml.replace(":", " : ");
                    xml = xml + "]}";
                    System.out.println("fecha: " + new Date());
                    System.out.println("Consulta Venta: " + urlVentaCuenta);
                    System.out.println("Resultado Venta: " + xml);
                    obj = new JSONObject(xml);
                    JSONArray dataVenta = obj.getJSONArray("data");
                    final int n2 = dataVenta.length();
                    for (int i = 0; i < n2; ++i) {
                        String estado = "";
                        int codigoError = -1;
                        String mensaje = "";
                        final JSONObject data = dataVenta.getJSONObject(i);
                        estado = data.getString("status");
                        codigoError = data.getInt("error");
                        //log.info("REC 12 " + codigoError);
                        System.out.println(data.getString("status"));
                        System.out.println(data.getInt("error"));
                        if (codigoError > 0) {
                            mensaje = data.getString("message");
                            // ErrorObject error = new ErrorObject();
                            //  error.setErrorString(codigoError + " : "
                            //             + mensaje);
                            System.out.println(data
                                    .getString("message"));
                            // log.info("RECARGA JUICE | " + transaccion
                            //             + " | " + estado + " | "
                            //             + codigoError + " | " + mensaje);
                            //   errores[0] = error;
                        } else {
                            transaccionJuice = data.getInt("transaction");
                            //             log.info("RECARGA JUICE | " + transaccion
                            //                       + " | " + transaccionJuice);
                            System.out.println(urlVentaCuenta);
                            System.out.println(data.getInt("transaction"));
                        }

                    }
                }
            } else {
                System.out.println(transaccionJuice);
            }
            // System.out.println(sb.toString());
        } catch (SSLHandshakeException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            // } catch (ProtocolExceptio e) {
            // e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // close the connection
            connection.disconnect();
        }
    }

    public static void consumo() {
        HttpURLConnection connection = null;
        boolean exist = false;
        int transaccionJuice = -1;
        System.setProperty("javax.net.ssl.trustStore", "H:\\netbeans7\\Juice\\key");
        System.setProperty("javax.net.ssl.trustStorePassword", "asdfgh");
        final String login = "usrintjuice";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "UsuarioJuice");
        final String password = "Emc4l12017";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "ClaveJuice");
        final String ambiente = "juiceprd.emcali.com.co/juiceprd/";//PropertiesLoader.loadProperty(
        //final String ambiente = "juiceprd.emcali.com.co/juiceqa/";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME,
        String transaccion = "288318011";
        String producto = "13297873";
        String accountNumber = "";
        String accountJuice = "";
        String amount = "-577";
        URL serverAddress = null;
        String xml = "";
        String line;
        JSONObject obj = null;
        BufferedReader rd = null;
        try {
            File f = new File("H:\\netbeans7\\juice\\Cargue_3_Freddy_Ospina.xlsx");
            InputStream inp = new FileInputStream(f);
            XSSFWorkbook wb = new XSSFWorkbook(inp);
            XSSFSheet sheet = wb.getSheet("Hoja1");
            XSSFRow filaFechas = sheet.getRow(1);
            XSSFCell cell = filaFechas.getCell(0);
            String fecha = cell.getStringCellValue();
            int fila = 1;
            String sig = "0";
            try {
                sig = sheet.getRow(fila).getCell(0).getStringCellValue();
            } catch (Exception f1) {
                sig = "0";
            }
            /*HashMap<Integer, PptoPunto> pptoPuntoMap = new HashMap<Integer, PptoPunto>();
                for (PptoPunto pptoPunto : ppto.getPptoPuntoList()) {
                    pptoPuntoMap.put(pptoPunto.getPuntCodigo().getPuntCodigo(), pptoPunto);
                }*/
            while (sheet.getRow(fila) != null && !sig.equals("0")) {
                //for (int i = 4; i < ppto.getPptoPuntoList().size()*2; i+=2) {
                XSSFRow filaDatos = sheet.getRow(fila);
                XSSFCell cellAccount = filaDatos.getCell(0);
                accountJuice = cellAccount.getStringCellValue();
                //System.out.println(cellAccount.getStringCellValue());
                XSSFCell cellUsage = filaDatos.getCell(7);
                amount = String.valueOf(cellUsage.getNumericCellValue() * -1);
                //System.out.println(cellUsage.getNumericCellValue()*-1);
                XSSFCell cellTransaccion = filaDatos.getCell(8);
                transaccion = String.valueOf(cellTransaccion.getNumericCellValue()).substring(0, 6);//.split(":")[1]+1;
                System.out.println(fila + " : " + transaccion + " : " + accountJuice + " : " + amount);
                fila++;
                String urlCheckTransaccion = "https://"
                        + login
                        + ":"
                        + password
                        + "@"
                        + ambiente
                        + "vending2.php?mode=vendcheck&uuid=" + transaccion
                        + "&return=json";
                // log.info("REC 8 " + urlVentaCuenta);
                serverAddress = new URL(urlCheckTransaccion);
                Authenticator.setDefault(new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(login, password
                                .toCharArray());
                    }
                });
                connection = (HttpURLConnection) serverAddress
                        .openConnection();
                connection.setRequestMethod("GET");
                connection.setDoOutput(true);
                connection.setReadTimeout(10000);
                connection.setRequestProperty("Accept", "application/json");
                if (connection.getResponseCode() != 200) {
                    System.out.println(connection.getResponseCode());
                }
                connection.connect();
                rd = new BufferedReader(
                        new InputStreamReader(connection.getInputStream()));
                xml = "";
                while ((line = rd.readLine()) != null) {
                    xml = line + '\n';
                }
                xml = "{ \"data\" : [" + xml.replace(":", " : ");
                xml = xml + "]}";
                //System.out.println("fecha: " + new Date());
                //System.out.println("Consulta Check: " + urlCheckTransaccion);
                //System.out.println("Resultado Check: " + xml);
                obj = new JSONObject(xml);
                JSONArray dataCheck = obj.getJSONArray("data");
                final int n = dataCheck.length();
                for (int i = 0; i < n; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataCheck.getJSONObject(i);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    //System.out.println(data.getString("status"));
                    //System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        //ErrorObject error = new ErrorObject();
                        //error.setErrorString(codigoError + " : " + mensaje);
                        //System.out.println(data.getString("message"));
                        //log.info("RECARGA JUICE | " + transaccion + " | "
                        //            + estado + " | " + codigoError + " | "
                        //           + mensaje);
                        //errores[0] = error;
                    } else {
                        transaccionJuice = data.getInt("transaction");
                        if (transaccionJuice > 0) {
                            exist = true;
                            System.out.println("RECARGA JUICE DUPLICADA | " + transaccion + " | " + transaccionJuice);
                        } else {
                            exist = false;
                        }
                    }

                }
                if (!exist) {
                    try {
                        if (!accountJuice.equals("") && Double.parseDouble(amount) != 0) {
                            String urlVentaCuenta = "https://"
                                    + login
                                    + ":"
                                    + password
                                    + "@"
                                    + ambiente
                                    + "vending2.php?mode=vend&submode=cc&"
                                    + "uuid=" + transaccion
                                    + "&account=" + accountJuice
                                    + "&amount=" + amount
                                    + "&return=json";
                            serverAddress = new URL(urlVentaCuenta);
                            //System.out.println("venta: " + urlVentaCuenta);
                            Authenticator.setDefault(new Authenticator() {
                                protected PasswordAuthentication getPasswordAuthentication() {
                                    return new PasswordAuthentication(login,
                                            password.toCharArray());
                                }
                            });
                            connection = (HttpURLConnection) serverAddress
                                    .openConnection();
                            connection.setRequestMethod("GET");
                            connection.setDoOutput(true);
                            connection.setReadTimeout(30000);
                            connection.setRequestProperty("Accept",
                                    "application/json");
                            if (connection.getResponseCode() != 200) {
                                System.out.println(connection.getResponseCode());
                            }
                            connection.connect();
                            rd = new BufferedReader(new InputStreamReader(
                                    connection.getInputStream()));
                            xml = "";
                            while ((line = rd.readLine()) != null) {
                                xml = line + '\n';
                            }
                            xml = "{ \"data\" : [" + xml.replace(":", " : ");
                            xml = xml + "]}";
                            //System.out.println("fecha: " + new Date());
                            //System.out.println("Consulta Venta: " + urlVentaCuenta);
                            //System.out.println("Resultado Venta: " + xml);
                            obj = new JSONObject(xml);
                            JSONArray dataVenta = obj.getJSONArray("data");
                            final int n2 = dataVenta.length();
                            for (int i = 0; i < n2; ++i) {
                                String estado = "";
                                int codigoError = -1;
                                String mensaje = "";
                                final JSONObject data = dataVenta.getJSONObject(i);
                                estado = data.getString("status");
                                codigoError = data.getInt("error");
                                //log.info("REC 12 " + codigoError);
                                //System.out.println(data.getString("status"));
                                //System.out.println(data.getInt("error"));
                                if (codigoError > 0) {
                                    mensaje = data.getString("message");
                                    // ErrorObject error = new ErrorObject();
                                    //  error.setErrorString(codigoError + " : "
                                    //             + mensaje);
                                    //System.out.println(data.getString("message"));
                                    // log.info("RECARGA JUICE | " + transaccion
                                    //             + " | " + estado + " | "
                                    //             + codigoError + " | " + mensaje);
                                    //   errores[0] = error;
                                } else {
                                    transaccionJuice = data.getInt("transaction");
                                    //             log.info("RECARGA JUICE | " + transaccion
                                    //                       + " | " + transaccionJuice);
                                    //System.out.println(urlVentaCuenta);
                                    //System.out.println(data.getInt("transaction"));
                                    System.out.println(fila + " : " + transaccion + " : " + accountJuice + " : " + amount + " : " + transaccionJuice);
                                }

                            }
                        }
                    } catch (Exception e) {
                        System.out.println(fila + " E: " + transaccion + " : " + accountJuice + " : " + amount);
                    }
                }
            }

            // System.out.println(sb.toString());
        } catch (SSLHandshakeException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            // } catch (ProtocolExceptio e) {
            // e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
            /*} finally {
            // close the connection
            connection.disconnect();*/
        }
    }

    public static void balance(String fechaIni, String fechaFin) {
        HttpURLConnection connection = null;
        boolean exist = false;
        int transaccionJuice = -1;
        System.setProperty("javax.net.ssl.trustStore", "H:\\netbeans7\\Juice\\key");
        System.setProperty("javax.net.ssl.trustStorePassword", "asdfgh");
        final String login = "usrintjuice";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "UsuarioJuice");
        final String password = "Emc4l12017";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "ClaveJuice");
        final String ambiente = "juiceprd.emcali.com.co/juiceprd/";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME,
        String transaccion = "232107387";
        String producto = "13297873";
        String accountNumber = "";
        String accountJuice = "";
        String amount = "45.553";
        HashMap<String, Movimientos> movimientos = new HashMap<>();
        List<Movimientos> listMovimientosResult = new ArrayList<Movimientos>();
        double balancewh = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfc = new SimpleDateFormat("yyyy-MM-dd");
        try {
            URL serverAddress = null;
            String xml = "";
            String line;
            JSONObject obj = null;
            JSONArray dataCheck = null;
            if (!exist) {
                String urlBuscaContrato = "https://"
                        + login
                        + ":"
                        + password
                        + "@"
                        + ambiente
                        + "vending2.php?mode=search&searchfor="
                        + producto + "&return=json";
                serverAddress = new URL(urlBuscaContrato);
                Authenticator.setDefault(new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(login,
                                password.toCharArray());
                    }
                });
                connection = (HttpURLConnection) serverAddress.openConnection();
                connection.setRequestMethod("GET");
                connection.setDoOutput(true);
                connection.setReadTimeout(10000);
                connection.setRequestProperty("Accept", "application/json");
                if (connection.getResponseCode() != 200) {
                    System.out.println(connection.getResponseCode());
                }
                connection.connect();
                BufferedReader rd = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                xml = "";
                while ((line = rd.readLine()) != null) {
                    xml = line + '\n';
                }
                xml = "{ \"data\" : [" + xml.replace(":", " : ");
                xml = xml + "]}";
                System.out.println("fecha: " + new Date());
                System.out.println("Consulta Bsuqueda: " + urlBuscaContrato);
                System.out.println("Resultado Bsuqueda: " + xml);
                obj = new JSONObject(xml);
                JSONArray dataBusqueda = obj.getJSONArray("data");
                final int n1 = dataBusqueda.length();
                for (int i = 0; i < n1; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataBusqueda.getJSONObject(i);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    System.out.println(data.getString("status"));
                    System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        //ErrorObject error = new ErrorObject();
                        //error.setErrorString(codigoError + " : " + mensaje);
                        System.out.println(data.getString("message"));
                        //log.info("RECARGA JUICE | " + transaccion + " | "
                        //            + estado + " | " + codigoError + " | "
                        //           + mensaje);
                        //errores[0] = error;
                    } else {
                        JSONArray arrayAccount = data.getJSONArray("s");
                        final int m = arrayAccount.length();
                        for (int j = 0; j < m; ++j) {
                            final JSONObject Account = arrayAccount.getJSONObject(j);
                            // System.out.println(Account);
                            String contrato = Account.getString("contract");
                            if (contrato.equals(producto)) {
                                accountJuice = Account.getString("account");
                            }
                            System.out.println(accountJuice);
                        }
                    }
                }
                if (!accountJuice.equals("")) {
                    String urlVentaCuenta = "https://"
                            + login
                            + ":"
                            + password
                            + "@"
                            + ambiente
                            + "vending2.php?mode=balance"
                            + "&submode=detail"
                            //           + "&serialnumber=" + transaccion 
                            + "&account=" + accountJuice
                            + "&return=json";
                    urlVentaCuenta = "https://"
                            + login
                            + ":"
                            + password
                            + "@"
                            + ambiente
                            + "reports.php?mode=run&item=105&itemid=mr00088&fromdate=2022-09-01&todate=2022-10-24";
                    serverAddress = new URL(urlVentaCuenta);
                    Authenticator.setDefault(new Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(login,
                                    password.toCharArray());
                        }
                    });
                    connection = (HttpURLConnection) serverAddress
                            .openConnection();
                    connection.setRequestMethod("GET");
                    connection.setDoOutput(true);
                    connection.setReadTimeout(10000);
                    connection.setRequestProperty("Accept",
                            "application/json");
                    if (connection.getResponseCode() != 200) {
                        System.out
                                .println(connection.getResponseCode());
                    }
                    connection.connect();
                    rd = new BufferedReader(new InputStreamReader(
                            connection.getInputStream()));
                    xml = "";
                    while ((line = rd.readLine()) != null) {
                        xml = line + '\n';
                    }
                    xml = "{ \"data\" : [" + xml.replace(":", " : ");
                    xml = xml + "]}";
                    System.out.println("fecha: " + new Date());
                    System.out.println("Consulta Venta: " + urlVentaCuenta);
                    System.out.println("Resultado Venta: " + xml);
                    obj = new JSONObject(xml);
                    JSONArray dataVenta = obj.getJSONArray("data");
                    final int n2 = dataVenta.length();
                    //for (int i = 0; i < n2; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataVenta.getJSONObject(0);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    System.out.println(data.getString("status"));
                    System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        // ErrorObject error = new ErrorObject();
                        //  error.setErrorString(codigoError + " : "
                        //             + mensaje);
                        System.out.println(data
                                .getString("message"));
                        // log.info("RECARGA JUICE | " + transaccion
                        //             + " | " + estado + " | "
                        //             + codigoError + " | " + mensaje);
                        //   errores[0] = error;
                    } else {
                        balancewh = Double.parseDouble(data.get("balancewh").toString());
                        String meterstate = data.get("meterstate").toString();
                        System.out.println(balancewh + " - " + meterstate);
                        JSONArray transacciones = (JSONArray) data.get("transactions");
                        JSONArray consumos = (JSONArray) data.get("usage");
                        for (int i = 0; i < consumos.length(); i++) {
                            String usagediff = consumos.getJSONObject(i).get("usagediff").toString();
                            String created = consumos.getJSONObject(i).get("created").toString().substring(0, 10);
                            String reading = consumos.getJSONObject(i).get("reading").toString();
                            String sumforwardactive = consumos.getJSONObject(i).get("sumforwardactive").toString();
                            //System.out.println(fechaIni + " - " + created + " - " + fechaFin);
                            Movimientos mov = null;
                            mov = movimientos.get(created);
                            if (mov == null) {
                                mov = new Movimientos();
                                mov.setFecha(created);
                                mov.setLectura_dia(Double.parseDouble(sumforwardactive) / 1000);
                                mov.setConsumo(Double.parseDouble(usagediff) / 1000);
                            } else {
                                mov.setConsumo(mov.getConsumo() + Double.parseDouble(usagediff) / 1000);
                            }
                            movimientos.put(mov.getFecha(), mov);
                            //System.out.println(reading + " - " + created + " - " + usagediff + " - " + sumforwardactive);

                        }
                        List<Movimientos> listMovimientos = new ArrayList<>(movimientos.values());
                        Collections.sort(listMovimientos, new MovimientosComparatorDesc());
                        for (int i = 0; i < transacciones.length(); i++) {
                            String amountB = transacciones.getJSONObject(i).get("amount").toString();
                            String created = transacciones.getJSONObject(i).get("created").toString().substring(0, 10);
                            String transaction = transacciones.getJSONObject(i).get("transaction").toString();
                            String type = transacciones.getJSONObject(i).get("type").toString();
                            //System.out.println(amountB + " - " + created + " - " + transaction + " - " + type);
                            Movimientos mov = null;
                            mov = movimientos.get(created);
                            if (mov == null) {
                                mov = new Movimientos();
                                mov.setFecha(created);
                                mov.setRecargas(Double.parseDouble(amountB));
                            } else {
                                mov.setRecargas(mov.getRecargas() + Double.parseDouble(amountB));
                            }
                            movimientos.put(mov.getFecha(), mov);
                        }
                    }
                    List<Movimientos> listMovimientos = new ArrayList<>(movimientos.values());
                    Collections.sort(listMovimientos, new MovimientosComparatorDesc());
                    for (Movimientos movimiento : listMovimientos) {
                        movimiento.setSaldo(balancewh);
                        balancewh = balancewh - movimiento.getRecargas() + movimiento.getConsumo();
                        //System.out.println(movimiento.getFecha() + " | " + movimiento.getConsumo() + " | " + movimiento.getRecargas());
                    }
                    Collections.sort(listMovimientos, new MovimientosComparator());
                    for (Movimientos movimiento : listMovimientos) {
                        System.out.println(movimiento.getFecha() + " | " + movimiento.getConsumo() + " | " + movimiento.getRecargas() + " | " + movimiento.getSaldo());
                        try {
                            Date fini = sdf.parse(fechaIni);
                            Date ffin = sdf.parse(fechaFin);
                            Date fcrea = null;
                            for (Movimientos listMovimiento : listMovimientos) {
                                fcrea = sdfc.parse(listMovimiento.getFecha());
                                int dini = fcrea.compareTo(fini);
                                int dfin = fcrea.compareTo(ffin);
                                System.out.println("trnsa: " + fechaIni + " - " + fechaFin + " - " + listMovimiento.getFecha());
                                if (dini >= 0 && dfin <= 0) {
                                    listMovimientosResult.add(listMovimiento);
                                }
                            }
                        } catch (ParseException p) {
                        }
                    }

                    System.out.println("juice.NetClientGet.balance()");

                    //}
                }
            } else {
                System.out.println(transaccionJuice);
            }
            // System.out.println(sb.toString());
        } catch (SSLHandshakeException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            // } catch (ProtocolExceptio e) {
            // e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // close the connection
            connection.disconnect();
        }
    }

    public static ContratoJuice ultimaLecturaJuice(String meterNumber) {
        HttpURLConnection connection = null;
        boolean exist = false;
        int transaccionJuice = -1;
        System.setProperty("javax.net.ssl.trustStore", "H:\\netbeans7\\Juice\\key");
        System.setProperty("javax.net.ssl.trustStorePassword", "asdfgh");
        final String login = "usrintjuice";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "UsuarioJuice");
        final String password = "Emc4l12017";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "ClaveJuice");
        final String ambiente = "juiceprd.emcali.com.co/juiceprd/";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME,
       // String transaccion = "232107387";
        //String producto = "13297873";
        String accountNumber = "";
        String accountJuice = "";
        String amount = "45.553";
        HashMap<String, Movimientos> movimientos = new HashMap<>();
        List<Movimientos> listMovimientos = new ArrayList<Movimientos>();
        double balancewh = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfc = new SimpleDateFormat("yyyy-MM-dd");
        Movimientos mov = null;
        ContratoJuice contratoJuice = null;
        try {
            URL serverAddress = null;
            String xml = "";
            String line;
            JSONObject obj = null;
            JSONArray dataCheck = null;
            if (!exist) {
                String urlBuscaContrato = "https://"
                        + login
                        + ":"
                        + password
                        + "@"
                        + ambiente
                        + "vending2.php?mode=search&searchfor="
                        + meterNumber + "&return=json";
                serverAddress = new URL(urlBuscaContrato);
                Authenticator.setDefault(new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(login,
                                password.toCharArray());
                    }
                });
                connection = (HttpURLConnection) serverAddress.openConnection();
                connection.setRequestMethod("GET");
                connection.setDoOutput(true);
                connection.setReadTimeout(10000);
                connection.setRequestProperty("Accept", "application/json");
                if (connection.getResponseCode() != 200) {
                    System.out.println(connection.getResponseCode());
                }
                connection.connect();
                BufferedReader rd = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                xml = "";
                while ((line = rd.readLine()) != null) {
                    xml = line + '\n';
                }
                xml = "{ \"data\" : [" + xml.replace(":", " : ");
                xml = xml + "]}";
                //System.out.println("fecha: " + new Date());
                //System.out.println("Consulta Bsuqueda: " + urlBuscaContrato);
                //System.out.println("Resultado Bsuqueda: " + xml);
                obj = new JSONObject(xml);
                JSONArray dataBusqueda = obj.getJSONArray("data");
                final int n1 = dataBusqueda.length();
                for (int i = 0; i < n1; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataBusqueda.getJSONObject(i);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    //System.out.println(data.getString("status"));
                    //System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        //ErrorObject error = new ErrorObject();
                        //error.setErrorString(codigoError + " : " + mensaje);
                        //System.out.println(data.getString("message"));
                        //log.info("RECARGA JUICE | " + transaccion + " | "
                        //            + estado + " | " + codigoError + " | "
                        //           + mensaje);
                        //errores[0] = error;
                    } else {
                        JSONArray arrayAccount = data.getJSONArray("s");
                        final int m = arrayAccount.length();
                        for (int j = 0; j < m; ++j) {
                            final JSONObject Account = arrayAccount.getJSONObject(j);
                            // System.out.println(Account);
                            //String contrato = Account.getString("contract");
                            //if (contrato.equals(producto)) {
                            String serialnumber = Account.getString("serialnumber");
                            if (serialnumber.equals(meterNumber)) {
                                accountJuice = Account.getString("account");
                            }
                            //System.out.println(accountJuice);
                        }
                    }
                }
                if (!accountJuice.equals("")) {
                    String urlVentaCuenta = "https://"
                            + login
                            + ":"
                            + password
                            + "@"
                            + ambiente
                            + "vending2.php?mode=balance"
                            + "&submode=detail"
                            //           + "&serialnumber=" + transaccion 
                            + "&account=" + accountJuice
                            + "&return=json";
                    serverAddress = new URL(urlVentaCuenta);
                    Authenticator.setDefault(new Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(login,
                                    password.toCharArray());
                        }
                    });
                    connection = (HttpURLConnection) serverAddress
                            .openConnection();
                    connection.setRequestMethod("GET");
                    connection.setDoOutput(true);
                    connection.setReadTimeout(10000);
                    connection.setRequestProperty("Accept",
                            "application/json");
                    if (connection.getResponseCode() != 200) {
                        System.out
                                .println(connection.getResponseCode());
                    }
                    connection.connect();
                    rd = new BufferedReader(new InputStreamReader(
                            connection.getInputStream()));
                    xml = "";
                    while ((line = rd.readLine()) != null) {
                        xml = line + '\n';
                    }
                    xml = "{ \"data\" : [" + xml.replace(":", " : ");
                    xml = xml + "]}";
                    //System.out.println("fecha: " + new Date());
                    //System.out.println("Consulta Venta: " + urlVentaCuenta);
                    //System.out.println("Resultado Venta: " + xml);
                    obj = new JSONObject(xml);
                    JSONArray dataVenta = obj.getJSONArray("data");
                    final int n2 = dataVenta.length();
                    //for (int i = 0; i < n2; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataVenta.getJSONObject(0);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    //System.out.println(data.getString("status"));
                    //System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        // ErrorObject error = new ErrorObject();
                        //  error.setErrorString(codigoError + " : "
                        //             + mensaje);
                       // System.out.println(data
                       //         .getString("message"));
                        // log.info("RECARGA JUICE | " + transaccion
                        //             + " | " + estado + " | "
                        //             + codigoError + " | " + mensaje);
                        //   errores[0] = error;
                    } else {
                        contratoJuice = new ContratoJuice();
                        contratoJuice.setCuentaJuice(accountJuice);
                        balancewh = Double.parseDouble(data.get("balancewh").toString());
                        String meterstate = data.get("meterstate").toString();
                        //System.out.println(balancewh + " - " + meterstate);
                        JSONArray transacciones = (JSONArray) data.get("transactions");
                        JSONArray consumos = (JSONArray) data.get("usage");
                        for (int i = 0; i < consumos.length(); i++) {
                            String usagediff = consumos.getJSONObject(i).get("usagediff").toString();
                            String created = consumos.getJSONObject(i).get("created").toString().substring(0, 10);
                            String reading = consumos.getJSONObject(i).get("reading").toString();
                            String sumforwardactive = consumos.getJSONObject(i).get("sumforwardactive").toString();
                            //System.out.println(fechaIni + " - " + created + " - " + fechaFin);
                           
                            mov = movimientos.get(created);
                            if (mov == null) {
                                mov = new Movimientos();
                                mov.setFecha(created);
                                mov.setLectura_dia(Double.parseDouble(sumforwardactive) / 1000);
                                mov.setConsumo(Double.parseDouble(usagediff) / 1000);
                            } else {
                                mov.setConsumo(mov.getConsumo() + Double.parseDouble(usagediff) / 1000);
                            }
                            contratoJuice.setMovimiento(mov);
                            //movimientos.put(mov.getFecha(), mov);
                            break;
                            //System.out.println(reading + " - " + created + " - " + usagediff + " - " + sumforwardactive);
                        }
                        listMovimientos = new ArrayList<>(movimientos.values());
                        
                        Collections.sort(listMovimientos, new MovimientosComparatorDesc());
                    }
                    //System.out.println("juice.NetClientGet.balance()");
                    //}
                }
            } else {
                //System.out.println(transaccionJuice);
            }
            // System.out.println(sb.toString());
        } catch (SSLHandshakeException e) {
            //e.printStackTrace();
        } catch (MalformedURLException e) {
            //e.printStackTrace();
            // } catch (ProtocolExceptio e) {
            // e.printStackTrace();
        } catch (Exception e) {
            //e.printStackTrace();
        } finally {
            // close the connection
            connection.disconnect();
        }
        
        return contratoJuice;
    }

    public static ContratoJuice movimientosJuice(String meterNumber) {
        HttpURLConnection connection = null;
        boolean exist = false;
        int transaccionJuice = -1;
        //System.setProperty("javax.net.ssl.trustStore", "E:\\glassfish-4.1\\glassfish-4.1.1\\glassfish\\domains\\domain1\\config\\key");
        System.setProperty("javax.net.ssl.trustStorePassword", "asdfgh");
        final String login = "usrintjuice";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "UsuarioJuice");
        final String password = "Emc4l12017";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME, "ClaveJuice");
        final String ambiente = "juiceprd.emcali.com.co/juiceprd/";//PropertiesLoader.loadProperty(
        //Constants.LEAF_APPLICATION_NAME,
       // String transaccion = "232107387";
        //String producto = "13297873";
        String accountNumber = "";
        String accountJuice = "";
        String amount = "45.553";
        HashMap<String, Movimientos> movimientos = new HashMap<>();
        List<Movimientos> listMovimientos = new ArrayList<Movimientos>();
        double balancewh = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfc = new SimpleDateFormat("yyyy-MM-dd");
        Movimientos mov = null;
        System.out.println(System.getProperty("javax.net.ssl.trustStore"));
        ContratoJuice contratoJuice = null;
        try {
            URL serverAddress = null;
            String xml = "";
            String line;
            JSONObject obj = null;
            JSONArray dataCheck = null;
            if (!exist) {
                String urlBuscaContrato = "https://"
                        + login
                        + ":"
                        + password
                        + "@"
                        + ambiente
                        + "vending2.php?mode=search&searchfor="
                        + meterNumber + "&return=json";
                serverAddress = new URL(urlBuscaContrato);
                Authenticator.setDefault(new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(login,
                                password.toCharArray());
                    }
                });
                connection = (HttpURLConnection) serverAddress.openConnection();
                connection.setRequestMethod("GET");
                connection.setDoOutput(true);
                connection.setReadTimeout(10000);
                connection.setRequestProperty("Accept", "application/json");
                if (connection.getResponseCode() != 200) {
                    System.out.println(connection.getResponseCode());
                }
                connection.connect();
                BufferedReader rd = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                xml = "";
                while ((line = rd.readLine()) != null) {
                    xml = line + '\n';
                }
                xml = "{ \"data\" : [" + xml.replace(":", " : ");
                xml = xml + "]}";
                //System.out.println("fecha: " + new Date());
                //System.out.println("Consulta Bsuqueda: " + urlBuscaContrato);
                //System.out.println("Resultado Bsuqueda: " + xml);
                obj = new JSONObject(xml);
                JSONArray dataBusqueda = obj.getJSONArray("data");
                final int n1 = dataBusqueda.length();
                for (int i = 0; i < n1; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataBusqueda.getJSONObject(i);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    //System.out.println(data.getString("status"));
                    //System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        //ErrorObject error = new ErrorObject();
                        //error.setErrorString(codigoError + " : " + mensaje);
                        //System.out.println(data.getString("message"));
                        //log.info("RECARGA JUICE | " + transaccion + " | "
                        //            + estado + " | " + codigoError + " | "
                        //           + mensaje);
                        //errores[0] = error;
                    } else {
                        JSONArray arrayAccount = data.getJSONArray("s");
                        final int m = arrayAccount.length();
                        for (int j = 0; j < m; ++j) {
                            final JSONObject Account = arrayAccount.getJSONObject(j);
                            // System.out.println(Account);
                            //String contrato = Account.getString("contract");
                            //if (contrato.equals(producto)) {
                            String serialnumber = Account.getString("serialnumber");
                            if (serialnumber.equals(meterNumber)) {
                                accountJuice = Account.getString("account");
                            }
                            //System.out.println(accountJuice);
                        }
                    }
                }
                if (!accountJuice.equals("")) {
                    String urlVentaCuenta = "https://"
                            + login
                            + ":"
                            + password
                            + "@"
                            + ambiente
                            + "vending2.php?mode=balance"
                            + "&submode=detail"
                            //           + "&serialnumber=" + transaccion 
                            + "&account=" + accountJuice
                            + "&return=json";
                    serverAddress = new URL(urlVentaCuenta);
                    Authenticator.setDefault(new Authenticator() {
                        protected PasswordAuthentication getPasswordAuthentication() {
                            return new PasswordAuthentication(login,
                                    password.toCharArray());
                        }
                    });
                    connection = (HttpURLConnection) serverAddress
                            .openConnection();
                    connection.setRequestMethod("GET");
                    connection.setDoOutput(true);
                    connection.setReadTimeout(10000);
                    connection.setRequestProperty("Accept",
                            "application/json");
                    if (connection.getResponseCode() != 200) {
                        System.out
                                .println(connection.getResponseCode());
                    }
                    connection.connect();
                    rd = new BufferedReader(new InputStreamReader(
                            connection.getInputStream()));
                    xml = "";
                    while ((line = rd.readLine()) != null) {
                        xml = line + '\n';
                    }
                    xml = "{ \"data\" : [" + xml.replace(":", " : ");
                    xml = xml + "]}";
                    //System.out.println("fecha: " + new Date());
                    //System.out.println("Consulta Venta: " + urlVentaCuenta);
                    //System.out.println("Resultado Venta: " + xml);
                    obj = new JSONObject(xml);
                    JSONArray dataVenta = obj.getJSONArray("data");
                    final int n2 = dataVenta.length();
                    //for (int i = 0; i < n2; ++i) {
                    String estado = "";
                    int codigoError = -1;
                    String mensaje = "";
                    final JSONObject data = dataVenta.getJSONObject(0);
                    estado = data.getString("status");
                    codigoError = data.getInt("error");
                    //log.info("REC 12 " + codigoError);
                    //System.out.println(data.getString("status"));
                    //System.out.println(data.getInt("error"));
                    if (codigoError > 0) {
                        mensaje = data.getString("message");
                        // ErrorObject error = new ErrorObject();
                        //  error.setErrorString(codigoError + " : "
                        //             + mensaje);
                       // System.out.println(data
                       //         .getString("message"));
                        // log.info("RECARGA JUICE | " + transaccion
                        //             + " | " + estado + " | "
                        //             + codigoError + " | " + mensaje);
                        //   errores[0] = error;
                    } else {
                        contratoJuice = new ContratoJuice();
                        contratoJuice.setCuentaJuice(accountJuice);
                        balancewh = Double.parseDouble(data.get("balancewh").toString());
                        String meterstate = data.get("meterstate").toString();
                        //System.out.println(balancewh + " - " + meterstate);
                        JSONArray transacciones = (JSONArray) data.get("transactions");
                        JSONArray consumos = (JSONArray) data.get("usage");
                        for (int i = 0; i < consumos.length(); i++) {
                            String usagediff = consumos.getJSONObject(i).get("usagediff").toString();
                            String created = consumos.getJSONObject(i).get("created").toString().substring(0, 10);
                            String reading = consumos.getJSONObject(i).get("reading").toString();
                            String sumforwardactive = consumos.getJSONObject(i).get("sumforwardactive").toString();
                            //System.out.println(fechaIni + " - " + created + " - " + fechaFin);
                           
                            mov = movimientos.get(created);
                            if (mov == null) {
                                mov = new Movimientos();
                                mov.setFecha(created);
                                mov.setLectura_dia(Double.parseDouble(sumforwardactive) / 1000);
                                mov.setConsumo(Double.parseDouble(usagediff) / 1000);
                            } else {
                                mov.setConsumo(mov.getConsumo() + Double.parseDouble(usagediff) / 1000);
                            }
                            //System.out.println(reading + " - " + created + " - " + usagediff + " - " + sumforwardactive);
                        }
                        listMovimientos = new ArrayList<>(movimientos.values());
                        
                        Collections.sort(listMovimientos, new MovimientosComparatorDesc());
                        contratoJuice.setMovimientos(listMovimientos);
                    }
                    //System.out.println("juice.NetClientGet.balance()");
                    //}
                }
            } else {
                //System.out.println(transaccionJuice);
            }
            // System.out.println(sb.toString());
        } catch (SSLHandshakeException e) {
            e.printStackTrace();
        } catch (MalformedURLException e) {
            //e.printStackTrace();
            // } catch (ProtocolExceptio e) {
            // e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // close the connection
            connection.disconnect();
        }
        
        return contratoJuice;
    }
    
}
