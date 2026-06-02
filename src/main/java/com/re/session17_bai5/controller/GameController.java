package com.re.session17_bai5.controller;

import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameController {

    @GetMapping
    @Secured({"ROLE_PLAYER","ROLE_GAME_MODERATOR","ROLE_ADMIN"})
    public String listGames() {
        return "Danh sách game cho người dùng đã đăng nhập.";
    }

    @PostMapping("/{gameId}/play")
    @PreAuthorize("hasRole('PLAYER') and #username == authentication.name")
    public String playGame(@PathVariable String gameId, @RequestParam String username) {
        return "Người chơi " + username + " đang chơi game " + gameId;
    }

    @DeleteMapping("/{gameId}")
    @Secured("ROLE_GAME_MODERATOR")
    public String deleteGame(@PathVariable String gameId) {
        return "Game " + gameId + " đã bị xóa bởi Moderator.";
    }

    @PutMapping("/{gameId}/edit")
    @PreAuthorize("hasAnyRole('GAME_MODERATOR','ADMIN') and #gameId != null")
    public String editGame(@PathVariable String gameId) {
        return "Game " + gameId + " đã được chỉnh sửa.";
    }
}
