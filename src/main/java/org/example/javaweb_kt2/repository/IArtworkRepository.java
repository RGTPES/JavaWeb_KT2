package org.example.javaweb_kt2.repository;

import org.example.javaweb_kt2.model.Artwork;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IArtworkRepository extends JpaRepository<Artwork, Long> {

    Page<Artwork> findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(
            String title,
            String artist,
            Pageable pageable
    );
}
