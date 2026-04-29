package org.example.javaweb_kt2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javaweb_kt2.model.Artwork;
import org.example.javaweb_kt2.service.IArtworkService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/artworks")
public class ArtworkController {

    private final IArtworkService artworkService;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String keyword,
            Model model
    ) {
        Page<Artwork> artworkPage;

        if (keyword == null || keyword.trim().isEmpty()) {
            artworkPage = artworkService.findAll(PageRequest.of(page, 5));
        } else {
            artworkPage = artworkService.search(keyword.trim(), PageRequest.of(page, 5));
        }

        model.addAttribute("artworkPage", artworkPage);
        model.addAttribute("keyword", keyword);

        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("artwork", new Artwork());
        return "add";
    }

    @PostMapping("/add")
    public String addArtwork(
            @Valid @ModelAttribute("artwork") Artwork artwork,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "add";
        }

        artworkService.save(artwork);
        return "redirect:/artworks";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Artwork artwork = artworkService.findById(id);

        if (artwork == null) {
            return "redirect:/artworks";
        }

        model.addAttribute("artwork", artwork);
        return "edit";
    }

    @PostMapping("/edit/{id}")
    public String updateArtwork(
            @PathVariable Long id,
            @Valid @ModelAttribute("artwork") Artwork artwork,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            artwork.setId(id);
            return "edit";
        }

        artwork.setId(id);
        artworkService.save(artwork);
        return "redirect:/artworks";
    }

    @GetMapping("/delete/{id}")
    public String deleteArtwork(@PathVariable Long id) {
        artworkService.deleteById(id);
        return "redirect:/artworks";
    }
}