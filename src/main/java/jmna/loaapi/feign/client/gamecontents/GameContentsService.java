package jmna.loaapi.feign.client.gamecontents;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameContentsService {

    private final GameContentsClient gameContentsClient;

    public GameContentsService(GameContentsClient gameContentsClient) {
        this.gameContentsClient = gameContentsClient;
    }

    public List<ChallengeAbyssDungeon> getChallengeAbyssDungeon() {
        return gameContentsClient.getChallengeAbyssDungeon();
    }

    public ChallengeGuardianRaid getChallengeGuardianRaid() {
        return gameContentsClient.getChallengeGuardianRaid();
    }

    public List<GameContentsCalendar> getGameContentsCalendar() {
        return gameContentsClient.getGameContentsCalendar();
    }
}
