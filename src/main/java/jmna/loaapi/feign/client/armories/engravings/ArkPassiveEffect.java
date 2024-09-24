package jmna.loaapi.feign.client.armories.engravings;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ArkPassiveEffect {
    @JsonProperty("AbilityStoneLevel")
    private Integer abilityStoneLevel;

    @JsonProperty("Grade")
    private String grade;

    @JsonProperty("Level")
    private Integer level;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Description")
    private String description;
}
