package jmna.loaapi.feign.client.armories.cards;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Item {
    @JsonProperty("Name")
    private String name;

    @JsonProperty("Description")
    private String description;
}
