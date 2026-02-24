package org.example;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class main {
    public static void main(String[] args) {

        Session session = HibernateUtil.get().openSession();

        Transaction transaction = null;
        try{

            System.out.println("SELECT u.nombre, u.email, p.total, p.fecha FROM Usuario u JOIN Pedido p ON u.id = p.usuario_id ");

            transaction = session.beginTransaction();

            List<Object[]> pedidos = session.createQuery("SELECT u.nombre, u.email, p.total, p.fecha FROM Usuario u JOIN u.pedidos p"
                            , Object[].class).getResultList();

            for (Object[] objects : pedidos){
                System.out.println("Nombre["+objects[0]+"] Email["+objects[1]+"] Total["+objects[2]+"] Fecha["+objects[3]+"]");
            }

            transaction.commit();

        }catch (Exception e){
            if (transaction != null){
                transaction.rollback();
            }
            System.out.println("NUlo");
        }
    }

}
