package org.uv.tcswpractica03;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {
    private static final SessionFactory sessionFactory;
    
    static{
        try{
            //Create the Session
            sessionFactory = new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex){
            //log the exception
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }
    
    public static SessionFactory getSessionFactory(){
        return sessionFactory;
    }
    public static Session getSession(){
        return sessionFactory.openSession();
    }
    
    public static void shutdown(){
        //close caches
        getSessionFactory().close();
    
    }
    
}