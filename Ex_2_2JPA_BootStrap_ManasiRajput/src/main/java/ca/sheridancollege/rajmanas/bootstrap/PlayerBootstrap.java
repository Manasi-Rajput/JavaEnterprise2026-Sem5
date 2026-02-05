package ca.sheridancollege.rajmanas.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import ca.sheridancollege.rajmanas.PlayerRepository.PlayerRepository;
import ca.sheridancollege.rajmanas.beans.Player;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class PlayerBootstrap implements CommandLineRunner {

     PlayerRepository playerRepo;

    @Override
    public void run(String... args) {

        playerRepo.save(new Player(null, "BronzeOne", 5, 10, 3, 50));
        playerRepo.save(new Player(null, "BronzeTwo", 8, 12, 4, 75));
        playerRepo.save(new Player(null, "BronzeThree", 9, 15, 5, 90));

        playerRepo.save(new Player(null, "SilverOne", 20, 10, 8, 150));
        playerRepo.save(new Player(null, "SilverTwo", 25, 12, 9, 220));
        playerRepo.save(new Player(null, "SilverThree", 30, 15, 10, 280));

        playerRepo.save(new Player(null, "GoldOne", 50, 20, 15, 350));
        playerRepo.save(new Player(null, "GoldTwo", 60, 25, 18, 450));
        playerRepo.save(new Player(null, "GoldThree", 70, 30, 20, 550));

        playerRepo.save(new Player(null, "PlatOne", 90, 40, 25, 650));
        playerRepo.save(new Player(null, "PlatTwo", 100, 45, 30, 800));
        playerRepo.save(new Player(null, "PlatThree", 110, 50, 35, 950));

        playerRepo.save(new Player(null, "DiamondOne", 150, 60, 40, 1200));
        playerRepo.save(new Player(null, "DiamondTwo", 180, 70, 45, 1500));
        playerRepo.save(new Player(null, "DiamondThree", 200, 80, 50, 1800));
    }
}
