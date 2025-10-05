package com.example.demo.controllers;

import com.example.demo.entity.Player;
import com.example.demo.service.PlayerService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api/v2/player")
public class PlayerController {

    private final PlayerService service;
    private final MessageSource messageSource;

    @Autowired
    public PlayerController(PlayerService service, MessageSource messageSource) {
        this.service = service;
        this.messageSource = messageSource;
    }

    @GetMapping(value = "/{id}", produces = "application/json; charset=UTF-8")
    public ResponseEntity<?> get(@PathVariable Integer id,
                                 @RequestHeader(name = "Accept-Language", required = false) String acceptLanguage) {
        Locale locale = resolveLocale(acceptLanguage);
        return service.getById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity
                        .status(404)
                        .body(Map.of("error", messageSource.getMessage("player.notfound", null, locale))));
    }

    @PostMapping
    public ResponseEntity<String> create(
            @RequestBody Player player,
            @RequestHeader(name = "Accept-Language", required = false) String acceptLanguage) {

        Locale locale = resolveLocale(acceptLanguage);
        service.save(player);
        String message = messageSource.getMessage("player.created", null, locale);
        return ResponseEntity.status(201).body(message);
    }

    @DeleteMapping(value = "/{id}", produces = "text/plain; charset=UTF-8")
    public ResponseEntity<String> delete(
            @PathVariable Integer id,
            @RequestHeader(name = "Accept-Language", required = false) Locale locale) {
        service.delete(id);
        String message = messageSource.getMessage("player.deleted", null, locale);
        return ResponseEntity.ok(message);
    }
    @PreAuthorize("hasRole('USER')")
    @PutMapping(value = "/{id}/score", produces = "text/plain; charset=UTF-8")
    public ResponseEntity<String> updateScore(
            @PathVariable Integer id,
            @RequestParam @Min(0) int score,
            @RequestHeader(name = "Accept-Language", required = false) Locale locale) {

        service.updateScore(id, score);
        String message = messageSource.getMessage("player.score.updated", null, locale);
        return ResponseEntity.ok(message);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex, HttpServletRequest request) {
        String acceptLanguage = request.getHeader("Accept-Language");
        Locale locale = resolveLocale(acceptLanguage);
        String message = messageSource.getMessage("player.invalid.score", null, locale);
        return ResponseEntity.badRequest().body(message);
    }

    @GetMapping(produces = "application/json; charset=UTF-8")
    public ResponseEntity<List<Player>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }
    private Locale resolveLocale(String acceptLanguage) {
        if (acceptLanguage == null || acceptLanguage.isBlank()) return Locale.ENGLISH;
        return Locale.forLanguageTag(acceptLanguage.split(",")[0].trim());
    }

}
