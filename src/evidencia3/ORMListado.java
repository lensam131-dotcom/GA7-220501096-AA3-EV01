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
import java.util.List;

public class ORMListado {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Usuario.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try{

            // inicia transaccion
            session.beginTransaction();

            // consulta simple
            List<Usuario> usuarios = session.createQuery("from Usuario").getResultList();

            for(Usuario u:usuarios){
                System.out.println(u);
            }

            session.getTransaction().commit();

        }finally{
            factory.close();
        }
    }
}
