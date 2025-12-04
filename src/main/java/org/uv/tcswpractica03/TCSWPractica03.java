/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.uv.tcswpractica03;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author leo
 */
public class TCSWPractica03 {

    public static void main(String[] args) {
        DAOEmpleados l = new DAOEmpleados();
        
        Empleados emp= new Empleados();
         emp= l.findByID(Long.parseLong("5"));
        System.out.println(emp.getClave());
        System.out.println(emp.getNombre());
       
        
    }
}
