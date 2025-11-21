package com.chikere.verseguide.controller;

import com.chikere.verseguide.service.VerseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class VerseController {

    private final VerseService verseService;

    @GetMapping("/verse")
    public String getVerse(@RequestParam String query) {
        return verseService.generateResponse("unknown", query);
    }
}
