package jmna.loaapi.feign.client.armories.skill;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Tripods {
    @JsonProperty("Tier")
    private Integer tier;

    @JsonProperty("Slot")
    private Integer slot;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Icon")
    private String icon;

    @JsonProperty("Level")
    private Integer level;

    @JsonProperty("IsSelected")
    private Boolean isSelected;

    @JsonProperty("Tooltip")
    private String tooltip;
}
