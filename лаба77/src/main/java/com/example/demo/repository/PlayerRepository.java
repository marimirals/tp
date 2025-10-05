package com.example.demo.repository;

import com.example.demo.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Integer> {
}

// в JpaRepository уже все есть нужное
/*
save()          // сохранение
findById()      // поиск по ID
findAll()       // получение всех записей
delete()        // удаление
count()         // подсчет количества
existsById()
 */