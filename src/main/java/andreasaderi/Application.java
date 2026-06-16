package andreasaderi;

import andreasaderi.dao.EventoDAO;
import andreasaderi.entities.Evento;
import andreasaderi.exceptions.NotFoundException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

import static andreasaderi.entities.TipoEvento.PUBBLICO;

public class Application {

    public static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("u1w3l2pu");

    public static void main(String[] args) {

        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EventoDAO eventoDAO = new EventoDAO(entityManager);

        Evento evento1 = new Evento("Concertozzo", LocalDate.of(2026, 5, 28), PUBBLICO, 350);
        Evento evento2 = new Evento("StandUp", LocalDate.of(2026, 6, 12), PUBBLICO, 350, "Descrizione dell'evento");

        eventoDAO.save(evento1);
        eventoDAO.save(evento2);

        Evento fromDb = null;

        try {
            fromDb = eventoDAO.getById(10);
        } catch (NotFoundException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("Qui il record con id 1: " + eventoDAO.getById(1));
        System.out.println("Qui il record con id 10: " + fromDb);

        try {
            eventoDAO.findAndDelete(1);

        } catch (NotFoundException ex) {
            System.out.println(ex.getMessage());
        }

    }
}
