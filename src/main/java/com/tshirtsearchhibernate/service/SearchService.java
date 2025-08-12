package com.tshirtsearchhibernate.service;

import com.tshirtsearchhibernate.dao.SearchHistoryDAO;
import com.tshirtsearchhibernate.dao.TShirtDAO;
import com.tshirtsearchhibernate.model.TShirt;

import java.util.*;
import java.util.stream.Collectors;

public class SearchService {
    private final TShirtDAO dao = new TShirtDAO();
    private final SearchHistoryDAO historyDAO = new SearchHistoryDAO();

    public List<TShirt> search(String color, String size, String gender,
                               Double minPrice, Double maxPrice,
                               String outputPreference, boolean relevance) {

        List<TShirt> results = dao.search(color, size, gender, minPrice, maxPrice);

        if (results.isEmpty()) return Collections.emptyList();

        // If relevance requested, sort by last access stored in SearchHistory (simulated LRU)
        if (relevance) {
            // get latest history and create a map tshirtId -> rank (higher = more recent)
            List<com.tshirtsearchhibernate.model.SearchHistory> h = historyDAO.all();
            Map<Long, Integer> rank = new HashMap<>();
            int r = h.size();
            for (com.tshirtsearchhibernate.model.SearchHistory sh : h) {
                rank.put(sh.getTshirtId(), r--);
            }
            // sort by whether in rank (desc), then price/rating as tie-breaker
            results.sort(Comparator.comparingInt((TShirt t) -> rank.getOrDefault(t.getId(), 0)).reversed()
                    .thenComparing(getComparator(outputPreference)));
        } else {
            results.sort(getComparator(outputPreference));
        }

        // after showing results, update history for shown items (simulate LRU update)
        for (TShirt t : results) {
            historyDAO.upsert(t.getId());
        }
        return results;
    }

    private Comparator<TShirt> getComparator(String pref) {
        if (pref == null) pref = "price";
        switch (pref.toLowerCase()) {
            case "price": return Comparator.comparingDouble(TShirt::getPrice);
            case "rating": return Comparator.comparingDouble(TShirt::getRating).reversed();
            case "price_rating": return Comparator.comparingDouble(TShirt::getPrice)
                    .thenComparing(Comparator.comparingDouble(TShirt::getRating).reversed());
            default: return Comparator.comparingDouble(TShirt::getPrice);
        }
    }
}