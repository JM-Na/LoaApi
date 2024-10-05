package jmna.loaapi.feign.client.gamecontents;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "GameContentsClient", url = "${smilegate.url}" + "/gamecontents")
public interface GameContentsClient {

    @GetMapping("/challenge-abyss-dungeons")
    List<ChallengeAbyssDungeon> getChallengeAbyssDungeon();

    @GetMapping("/challenge-guardian-raids")
    ChallengeGuardianRaid getChallengeGuardianRaid();

    @GetMapping("/calendar")
    List<GameContentsCalendar> getGameContentsCalendar();
}
