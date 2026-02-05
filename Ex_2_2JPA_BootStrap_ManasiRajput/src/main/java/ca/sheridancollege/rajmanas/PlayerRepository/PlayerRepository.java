package ca.sheridancollege.rajmanas.PlayerRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.sheridancollege.rajmanas.beans.Player;

public interface PlayerRepository extends JpaRepository<Player, Integer> {

}
