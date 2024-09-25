package jmna.loaapi.feign.client.armories.arkpassives;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Effect {
    @JsonProperty("Name")
    private String name;
    @JsonProperty("Description")
    private String description;
    @JsonProperty("Icon")
    private String icon;
    @JsonProperty("Tooltip")
    private String tooltip;
}
