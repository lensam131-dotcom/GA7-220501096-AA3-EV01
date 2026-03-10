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

public class ORMInsertar {

    public static void main(String[] args) {

        // crear conexion hibernate
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Usuario.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try{

            // iniciar transaccion
            session.beginTransaction();

            // crear usuario
            Usuario u = new Usuario("samuel","samuel@gmail.com","123","admin");

            // guardar
            session.save(u);

            // confirmar
            session.getTransaction().commit();

            System.out.println("usuario guardado");

        }finally{
            factory.close();
        }
    }
}