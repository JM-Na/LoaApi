package jmna.loaapi.feign.client.gamecontents;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class GameContentsServiceTest {

    @Autowired
    private GameContentsService gameContentsService;

    @Test
    void getChallengeAbyssDungeon() {
        List<ChallengeAbyssDungeon> challengeAbyssDungeon = gameContentsService.getChallengeAbyssDungeon();

        System.out.println("challengeAbyssDungeon = " + challengeAbyssDungeon);

        Assertions.assertThat(challengeAbyssDungeon).isNotNull();
    }

    @Test
    void getChallengeGuardianRaid() {
        ChallengeGuardianRaid challengeGuardianRaid = gameContentsService.getChallengeGuardianRaid();

        System.out.println("challengeGuardianRaid = " + challengeGuardianRaid);

        Assertions.assertThat(challengeGuardianRaid).isNotNull();
    }

    @Test
    void getGameContentCalendar() {
        List<GameContentsCalendar> gameContentsCalendar = gameContentsService.getGameContentsCalendar();

        System.out.println("gameContentsCalendar = " + gameContentsCalendar);

        Assertions.assertThat(gameContentsCalendar).isNotNull();
    }

}