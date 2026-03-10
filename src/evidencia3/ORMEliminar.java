/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evidencia3;

/**
 *
 * @author 57320
 */
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ORMEliminar {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Usuario.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try{

            session.beginTransaction();

            int id=1;

            // buscar usuario
            Usuario u=session.get(Usuario.class,id);

            if(u!=null){

                // eliminar
                session.delete(u);

                System.out.println("usuario eliminado");

            }else{
                System.out.println("no existe");
            }

            session.getTransaction().commit();

        }finally{
            factory.close();
        }
    }
}