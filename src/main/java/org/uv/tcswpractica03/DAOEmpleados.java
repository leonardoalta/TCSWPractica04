/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica03;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

/**
 *
 * @author leo
 */
public class DAOEmpleados implements IDAOGeneral<Empleados,Long>{

    @Override
    public boolean guardar(Empleados pojo) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        session.save(pojo);
        
        t.commit();
        return true;
    }

    @Override
    public Empleados eliminar(Long id) {
        Empleados usuario;
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            usuario=session.get(Empleados.class, id);
            if(usuario!= null)
                session.delete(usuario);
            t.commit();
        }
        
        return usuario;
    }

    @Override
    public Empleados modificar(Empleados pojo, Long id) {
        Empleados usuario;
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            usuario= session.get(Empleados.class, id);
            usuario.setNombre(pojo.getNombre());
            usuario.setDireccion(pojo.getDireccion());
            usuario.setTelefono(pojo.getTelefono());
            session.saveOrUpdate(usuario);
            session.getTransaction().commit();
        }
       return usuario;
    }

    @Override
    public Empleados findByID(Long id) {
        Empleados usuario;
        try (Session session = HibernateUtils.getSession()) {
            usuario = session.get(Empleados.class, id);
        }
        return usuario;            
    }

    @Override
    public List<Empleados> findAll() {
        List<Empleados> empleados;
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            empleados = ((List<Empleados>)session.createQuery("from Empleados").list());
            t.commit();
        }
        
      return empleados;
    }
   
    public List<Empleados> listarEmpleadosPorDepartamento(Long idDepartamento) {
        try (Session session = HibernateUtils.getSession()) {
            Transaction t = session.beginTransaction();
            Query<Empleados> q = session.createQuery(
                "select e from Empleados e where e.departamentos.clave = :id", Empleados.class);
            q.setParameter("id", idDepartamento);
            List<Empleados> lista = q.getResultList();
            t.commit();
            return lista;
        }
    }
}
