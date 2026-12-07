package com.miszunXD.gitmicro.repository;

import com.miszunXD.gitmicro.model.GitRepo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GitRepoRepository extends JpaRepository<GitRepo, Long> {

    Optional<GitRepo> findByFullNameIgnoreCase(String fullName);

    boolean existsByFullNameIgnoreCase(String fullName);
}
