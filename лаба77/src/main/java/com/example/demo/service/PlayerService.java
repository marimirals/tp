package com.example.demo.service;

import com.example.demo.entity.Player;
import com.example.demo.repository.PlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {

    private final PlayerRepository repo;

    public PlayerService(PlayerRepository repo) {
        this.repo = repo;
    }

    public List<Player> getAll() {
        return repo.findAll();
    }

    public void save(Player player) {
        if (player.getScore() < 0) {
            throw new IllegalArgumentException("Очки игрока не могут быть отрицательными");
        }

        System.out.println("Сохранение игрока: " + player);
        repo.save(player);
    }


    public void updateScore(Integer playerId, int newScore) {
        if (newScore < 0) {
            throw new IllegalArgumentException("Введенные очки не могут быть отрицательными");
        }

        Player player = repo.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Игрок не найден"));

        player.setScore(newScore);
        repo.save(player);
    }


    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public Optional<Player> getById(Integer id) {
        return repo.findById(id);
    }
}