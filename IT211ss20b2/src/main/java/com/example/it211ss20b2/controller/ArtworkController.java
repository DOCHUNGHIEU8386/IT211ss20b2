package com.example.it211ss20b2.controller;

import com.example.it211ss20b2.dto.ArtworkDTO;
import com.example.it211ss20b2.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public List<ArtworkDTO> getAll() {

        return artworkService.getAllArtworks();
    }
}