package jmna.loaapi.feign.client.armories.engravings;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Effect {
    @JsonProperty("Icon")
    private String icon;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Description")
    private String description;
}
