package org.example.javaweb_kt2.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt2.model.Artwork;
import org.example.javaweb_kt2.repository.IArtworkRepository;
import org.example.javaweb_kt2.service.IArtworkService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements IArtworkService {

    private final IArtworkRepository artworkRepository;

    @Override
    public Page<Artwork> findAll(Pageable pageable) {
        return artworkRepository.findAll(pageable);
    }

    @Override
    public Page<Artwork> search(String keyword, Pageable pageable) {
        return artworkRepository
                .findByTitleContainingIgnoreCaseOrArtistContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                );
    }

    @Override
    public Artwork findById(Long id) {
        return artworkRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Artwork artwork) {
        artworkRepository.save(artwork);
    }

    @Override
    public void deleteById(Long id) {
        artworkRepository.deleteById(id);
    }
}