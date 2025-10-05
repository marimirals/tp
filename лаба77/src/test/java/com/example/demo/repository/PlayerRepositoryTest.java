package com.example.demo.repository;

import com.example.demo.entity.Player;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PlayerRepositoryTest {

    @Autowired
    private PlayerRepository playerRepository;

    @Test
    void testSaveAndFindById() {
        Player player = new Player();
        player.setUsername("TestUser");
        player.setEmail("test@example.com");
        player.setScore(10);

        Player saved = playerRepository.save(player);
        Optional<Player> found = playerRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getUsername()).isEqualTo("TestUser");
        assertThat(found.get().getScore()).isEqualTo(10);
    }

    @Test
    void testFindAll() {
        Player player1 = new Player();
        player1.setUsername("User1");
        player1.setEmail("user1@example.com");
        player1.setScore(5);

        Player player2 = new Player();
        player2.setUsername("User2");
        player2.setEmail("user2@example.com");
        player2.setScore(8);

        playerRepository.save(player1);
        playerRepository.save(player2);

        List<Player> allPlayers = playerRepository.findAll();

        assertThat(allPlayers).hasSize(2)
                .extracting(Player::getUsername)
                .containsExactlyInAnyOrder("User1", "User2");
    }

    @Test
    void testDeleteById() {
        Player player = new Player();
        player.setUsername("ToDelete");
        player.setEmail("d@examplemail.com");
        player.setScore(10);

        Player deletePlayer = playerRepository.save(player);
        playerRepository.deleteById(deletePlayer.getId());

        Optional<Player> deleted = playerRepository.findById(deletePlayer.getId());
        assertThat(deleted).isNotPresent();
    }

    @Test
    void testUpdateScore() {
        Player player = new Player();
        player.setUsername("Updater");
        player.setEmail("update@example.com");
        player.setScore(3);

        Player updatePlayer = playerRepository.save(player);
        updatePlayer.setScore(20);
        playerRepository.save(updatePlayer);

        Optional<Player> updated = playerRepository.findById(updatePlayer.getId());
        assertThat(updated).isPresent();
        assertThat(updated.get().getScore()).isEqualTo(20);
    }
}
