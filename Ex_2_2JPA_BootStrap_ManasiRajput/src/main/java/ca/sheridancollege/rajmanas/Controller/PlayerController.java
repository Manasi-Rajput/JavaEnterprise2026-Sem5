package ca.sheridancollege.rajmanas.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import ca.sheridancollege.rajmanas.PlayerRepository.PlayerRepository;
import ca.sheridancollege.rajmanas.beans.Player;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class PlayerController {

    private PlayerRepository playerRepo;

    @GetMapping("/")
    public String goHome() {
        return "redirect:/viewPlayers";
    }

    @GetMapping("/addPlayer")
    public String addPlayerForm(Model model) {
        model.addAttribute("player", new Player());
        return "addPlayer.html";
    }

    @PostMapping("/addPlayer")
    public String addPlayer(@ModelAttribute Player player) {
        playerRepo.save(player);
        return "redirect:/viewPlayers";
    }

    @GetMapping("/viewPlayers")
    public String viewPlayers(Model model) {
        model.addAttribute("players", playerRepo.findAll());
        return "viewPlayers.html";
    }
}

