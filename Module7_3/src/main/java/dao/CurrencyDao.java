package dao;

import entity.ConverterModel;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public void persist(ConverterModel currency) {
        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }

    public ConverterModel find(String abbreviation) {
        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        ConverterModel currency = em.find(ConverterModel.class, abbreviation);
        return currency;
    }

    public List<ConverterModel> findAll() {
        EntityManager em = datasource.MariaDbJpaConnection.getInstance();
        List<ConverterModel> currencies = em.createQuery("select c from ConverterModel c", ConverterModel.class).getResultList();
        return currencies;
    }

}