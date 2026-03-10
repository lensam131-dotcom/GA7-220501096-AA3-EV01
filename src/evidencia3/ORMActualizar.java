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

public class ORMActualizar {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Usuario.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try{

            session.beginTransaction();

            int id=1;

            Usuario u=session.get(Usuario.class,id);

            if(u!=null){

                // cambiar datos
                u.setNombreUsuario("nuevo nombre");
                u.setCorreo("nuevo@gmail.com");
                u.setRol("user");

                System.out.println("usuario actualizado");

            }

            session.getTransaction().commit();

        }finally{
            factory.close();
        }
    }
}
