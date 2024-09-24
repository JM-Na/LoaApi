package jmna.loaapi.feign.client.armories;

import com.fasterxml.jackson.annotation.JsonProperty;
import jmna.loaapi.feign.client.armories.skill.Rune;
import jmna.loaapi.feign.client.armories.skill.Tripods;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class ArmoriesCombatSkills {
    @JsonProperty("Name")
    private String name;

    @JsonProperty("Icon")
    private String icon;

    @JsonProperty("Level")
    private Integer level;

    @JsonProperty("Type")
    private String type;

    @JsonProperty("SkillType")
    private Integer skillType;

    @JsonProperty("Tripods")
    private List<Tripods> tripods;

    @JsonProperty("Rune")
    private Rune rune;

    @JsonProperty("Tooltip")
    private String tooltip;
}
