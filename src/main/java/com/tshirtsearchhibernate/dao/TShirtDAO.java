package com.tshirtsearchhibernate.dao;

import com.tshirtsearchhibernate.model.TShirt;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class TShirtDAO {

    public void saveAll(List<TShirt> list) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        for (TShirt t : list) {
            s.save(t);
        }
        tx.commit();
        s.close();
    }

    public List<TShirt> findAll() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        List<TShirt> list = s.createQuery("from TShirt", TShirt.class).list();
        s.close();
        return list;
    }

    public List<TShirt> search(String color, String size, String gender, Double minPrice, Double maxPrice) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        String hql = "from TShirt where available = true";
        if (color != null) hql += " and lower(color) = :color";
        if (size != null) hql += " and lower(size) = :size";
        if (gender != null) hql += " and lower(gender) = :gender";
        if (minPrice != null) hql += " and price >= :minPrice";
        if (maxPrice != null) hql += " and price <= :maxPrice";
        Query<TShirt> query = s.createQuery(hql, TShirt.class);
        if (color != null) query.setParameter("color", color.toLowerCase());
        if (size != null) query.setParameter("size", size.toLowerCase());
        if (gender != null) query.setParameter("gender", gender.toLowerCase());
        if (minPrice != null) query.setParameter("minPrice", minPrice);
        if (maxPrice != null) query.setParameter("maxPrice", maxPrice);
        List<TShirt> list = query.list();
        s.close();
        return list;
    }

    public TShirt findById(Long id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        TShirt t = s.get(TShirt.class, id);
        s.close();
        return t;
    }
}