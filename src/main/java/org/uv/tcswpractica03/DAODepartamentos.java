/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica03;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author leo
 */
public class DAODepartamentos implements IDAOGeneral<Departamentos,Long> {

    @Override
    public boolean guardar(Departamentos pojo) {
         Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        session.save(pojo);
        
        t.commit();
        return true;
    }
    

    @Override
    public Departamentos eliminar(Long id) {
     Departamentos usuario;
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            usuario=session.get(Departamentos.class, id);
            if(usuario!= null)
                session.delete(usuario);
            t.commit();
        }
        
        return usuario;
    }

    @Override
    public Departamentos modificar(Departamentos pojo, Long id) {
        Departamentos departamentos;
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            departamentos= session.get(Departamentos.class, id);
            departamentos.setNombre(pojo.getNombre());
            departamentos.setEmpleados(pojo.getEmpleados());
            session.saveOrUpdate(departamentos);
            session.getTransaction().commit();
        }
       return departamentos;
    }

    @Override
    public Departamentos findByID(Long id) {
      Departamentos usuario;
        try (Session session = HibernateUtils.getSession()) {
            usuario = session.get(Departamentos.class, id);
        }
        return usuario; 
    }

    @Override
    public List<Departamentos> findAll() {
           List<Departamentos> empleados;
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            empleados = ((List<Departamentos>)session.createQuery("from Departamentos").list());
            t.commit();
        }
        
      return empleados;
    }

     
    
}
