package andreasaderi.dao;

import andreasaderi.entities.Evento;
import andreasaderi.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EventoDAO {
    private final EntityManager entityManager;

    public EventoDAO(EntityManager em) {
        this.entityManager = em;
    }

    public void save(Evento evento) {
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(evento);
        transaction.commit();
    }

    public Evento getById(long id) {
        Evento evento = entityManager.find(Evento.class, id);
        if (evento == null) {
            throw new NotFoundException(id);
        }
        return evento;
    }

    public void findAndDelete(long id) {
        Evento evento = this.getById(id);
        EntityTransaction transaction = entityManager.getTransaction();
        transaction.begin();
        this.entityManager.remove(evento);
        transaction.commit();
        System.out.println("L'evento con id " + id + " è stato rimosso dal DB.");
    }
}
