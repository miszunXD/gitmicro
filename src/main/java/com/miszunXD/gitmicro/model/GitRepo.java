package com.miszunXD.gitmicro.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(name = "repos")
@Getter
@Setter
@NoArgsConstructor
public class GitRepo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", nullable = false, unique = true)
    private String fullName;

    @Column(name = "description", length = 1000)
    private String description;

    @Column(name = "clone_url", nullable = false)
    private String cloneUrl;

    @Column(name = "stars", nullable = false)
    private int stars;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    public void update(String description, String cloneUrl, int stars) {
        this.description = description;
        this.cloneUrl = cloneUrl;
        this.stars = stars;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GitRepo other)) return false;
        return id != null && id.equals(other.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
