package jmna.loaapi.feign.client.armories.colosseums;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TeamDeathmatch {

    @JsonProperty("PlayCount")
    private Integer PlayCount;

    @JsonProperty("VictoryCount")
    private Integer VictoryCount;

    @JsonProperty("LoseCount")
    private Integer LoseCount;

    @JsonProperty("TieCount")
    private Integer TieCount;

    @JsonProperty("KillCount")
    private Integer KillCount;

    @JsonProperty("AceCount")
    private Integer AceCount;

    @JsonProperty("DeathCount")
    private Integer DeathCount;
}
