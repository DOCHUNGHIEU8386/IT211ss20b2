package com.example.it211ss20b2.repository;

import com.example.it211ss20b2.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository
        extends JpaRepository<Artwork, Long> {
}