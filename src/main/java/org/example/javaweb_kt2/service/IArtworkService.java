package org.example.javaweb_kt2.service;

import org.example.javaweb_kt2.model.Artwork;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IArtworkService {

    Page<Artwork> findAll(Pageable pageable);

    Page<Artwork> search(String keyword, Pageable pageable);

    Artwork findById(Long id);

    void save(Artwork artwork);

    void deleteById(Long id);
}
