
package com.spacetravel.dao;

import com.spacetravel.entity.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ClientDaoService {
    private final Session session;

    public ClientDaoService(Session session) {
        this.session = session;
    }

    public void save(Client client) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.persist(client);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException("Failed to save client", e);
        }
    }

    public Client findById(Long id) {
        return session.get(Client.class, id);
    }

    public List<Client> findAll() {
        return session.createQuery("from Client", Client.class).list();
    }

    public void delete(Client client) {
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.remove(client);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException("Failed to delete client", e);
        }
    }
}
