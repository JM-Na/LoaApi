package jmna.loaapi.controller;

import jmna.loaapi.feign.client.gamecontents.ChallengeAbyssDungeon;
import jmna.loaapi.feign.client.gamecontents.ChallengeGuardianRaid;
import jmna.loaapi.feign.client.gamecontents.GameContentService;
import jmna.loaapi.feign.client.gamecontents.GameContentsCalendar;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/gamecontents")
@RequiredArgsConstructor
public class GameContentController {

    private final GameContentService gameContentService;

    @GetMapping("/challenge-abyss-dungeons")
    public List<ChallengeAbyssDungeon> getChallengeAbyssDungeon() {
        return gameContentService.getChallengeAbyssDungeon();
    }

    @GetMapping("/challenge-guardian-raids")
    public ChallengeGuardianRaid getChallengeGuardianRaid(){
        return gameContentService.getChallengeGuardianRaid();
    }

    @GetMapping("/calendar")
    public List<GameContentsCalendar> getGameContentsCalendar() {
        return gameContentService.getGameContentsCalendar();
    }

}
