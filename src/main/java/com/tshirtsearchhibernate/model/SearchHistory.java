package com.tshirtsearchhibernate.model;

import javax.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "search_history")
public class SearchHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tshirt_id", unique = true)
    private Long tshirtId;

    @Column(name = "last_access")
    private Instant lastAccess;

    public SearchHistory() {}

    public SearchHistory(Long tshirtId, Instant lastAccess) {
        this.tshirtId = tshirtId;
        this.lastAccess = lastAccess;
    }

    public Long getId() { return id; }
    public Long getTshirtId() { return tshirtId; }
    public Instant getLastAccess() { return lastAccess; }

    public void setTshirtId(Long tshirtId) { this.tshirtId = tshirtId; }
    public void setLastAccess(Instant lastAccess) { this.lastAccess = lastAccess; }
}