package jmna.loaapi.feign.client.gamecontents;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ChallengeGuardianRaid {
    @JsonProperty("Raids")
    private List<Raid> raids;
    @JsonProperty("RewardTimes")
    private List<RewardItem> rewardItems;
}
