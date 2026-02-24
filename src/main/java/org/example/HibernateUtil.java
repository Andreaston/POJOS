package org.example;

import org.example.Entidades.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.File;

public class HibernateUtil {

    private static final SessionFactory SESSION_FACTORY;

    static {
        try {
            /*
            String hibernatePropsFilePath = "./src/hibernate.cfg.xml"; // Ruta al fichero

            File hibernatePropsFile = new File(hibernatePropsFilePath);

            Configuration config = new Configuration().configure(hibernatePropsFile);

            //Registrar las entidades de las clases
            //config.addAnnotatedClass(org.example.Entidades.Personaje.class);

            SESSION_FACTORY = config.buildSessionFactory();

            //SESSION_FACTORY = new Configuration().configure(hibernatePropsFile).buildSessionFactory();

             */

           String rutal = "./src/hibernate.cfg.xml";
           File archivo = new File(rutal);
           Configuration configuration = new Configuration().configure(archivo);

            //TODO METER POJOS
            configuration.addAnnotatedClass(Producto.class);
            configuration.addAnnotatedClass(Categoria.class);
            configuration.addAnnotatedClass(Perfil.class);
            configuration.addAnnotatedClass(Pedido.class);
            configuration.addAnnotatedClass(Pedido_producto.class);
            configuration.addAnnotatedClass(Usuario.class);

           SESSION_FACTORY = configuration.buildSessionFactory();



        }catch(Throwable ex) {
            System.err.println("Error al crear la configuración de hibernate" + ex.getMessage());
            throw new ExceptionInInitializerError();
        }
    }

    public static SessionFactory get() {
        return SESSION_FACTORY;
    }


}
