package com.tshirtsearchhibernate.dao;

import com.tshirtsearchhibernate.model.SearchHistory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.Instant;
import java.util.List;

public class SearchHistoryDAO {

    public void upsert(Long tshirtId) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();
        var q = s.createQuery("from SearchHistory where tshirtId = :tid", SearchHistory.class);
        q.setParameter("tid", tshirtId);
        List<SearchHistory> res = q.list();
        if (res.isEmpty()) {
            SearchHistory sh = new SearchHistory(tshirtId, Instant.now());
            s.save(sh);
        } else {
            SearchHistory sh = res.get(0);
            sh.setLastAccess(Instant.now());
            s.update(sh);
        }
        tx.commit();
        s.close();
    }

    public List<SearchHistory> all() {
        var s = HibernateUtil.getSessionFactory().openSession();
        var list = s.createQuery("from SearchHistory order by lastAccess desc", SearchHistory.class).list();
        s.close();
        return list;
    }
}