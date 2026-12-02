package dao;

import entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public void persist(Currency currency) {
        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }

    public Currency find(String abbreviation) {
        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        Currency currency = em.find(Currency.class, abbreviation);
        return currency;
    }

    public List<Currency> findAll() {
        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        List<Currency> currencies = em.createQuery("select c from Currency c", Currency.class).getResultList();
        return currencies;
    }

}