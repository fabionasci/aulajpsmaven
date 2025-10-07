package com.curso.java.completo;

import com.curso.java.completo.dominio.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        /* INSERT  */
        //        Pessoa p1 = new Pessoa(null, "Joao", "joao@gmail.com");
        //        Pessoa p2 = new Pessoa(null, "Maria", "maria@gmail.com");
        //        Pessoa p3 = new Pessoa(null, "Joaquim", "joaca@gmail.com");

        //        em.getTransaction().begin();
        //        em.persist(p1);
        //        em.persist(p2);
        //        em.persist(p3);
        //        em.getTransaction().commit();
        //        System.out.println("Pronto!");

        /* SELECT */
        Pessoa pessoa = em.find(Pessoa.class, 1L);
        System.out.println(pessoa);

        /* DELETE */
        Pessoa pessoa2 = em.find(Pessoa.class, 2L);

        em.getTransaction().begin();
        em.remove(pessoa2);
        em.getTransaction().commit();
        System.out.println("Deleted!");

        em.close();
        emf.close();
    }
}