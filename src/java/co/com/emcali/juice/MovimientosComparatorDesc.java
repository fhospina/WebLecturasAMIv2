/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package co.com.emcali.juice;

import java.util.Comparator;

/**
 *
 * @author fhospina
 */
public class MovimientosComparatorDesc implements Comparator {
    
    @Override
    public int compare(Object o1, Object o2) {

        Movimientos dato1 = (Movimientos)o1;
        Movimientos dato2 = (Movimientos)o2;
        return (dato2.getFecha().compareTo(dato1.getFecha()));

    } 
    
    
}
