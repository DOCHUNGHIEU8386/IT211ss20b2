package com.example.it211ss20b2.service;

import com.example.it211ss20b2.dto.ArtworkDTO;
import com.example.it211ss20b2.entity.Account;
import com.example.it211ss20b2.entity.Artwork;
import com.example.it211ss20b2.repository.AccountRepository;
import com.example.it211ss20b2.repository.ArtworkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final AccountRepository accountRepository;

    public List<ArtworkDTO> getAllArtworks() {

        String username =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        Account account = accountRepository
                .findByUsername(username)
                .orElseThrow();

        boolean isAdmin = account.getRoles()
                .stream()
                .anyMatch(r ->
                        r.getRoleName()
                                .equals("ROLE_ADMIN"));

        List<Artwork> artworks =
                artworkRepository.findAll();

        if(isAdmin){

            return artworks.stream()
                    .map(this::convertDTO)
                    .toList();
        }

        return artworks.stream()
                .filter(artwork ->
                        artwork.isPublished()
                                ||
                                artwork.getOwner()
                                        .getId()
                                        .equals(account.getId())
                )
                .map(this::convertDTO)
                .toList();
    }

    private ArtworkDTO convertDTO(
            Artwork artwork){

        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .published(artwork.isPublished())
                .owner(
                        artwork.getOwner()
                                .getUsername()
                )
                .build();
    }
}